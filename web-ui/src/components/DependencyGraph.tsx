/**
 * Main dependency graph component with interactive visualization.
 */
import React, { useState, useEffect, useCallback, useRef } from 'react';
import ReactFlow, {
  Background,
  Controls,
  MiniMap,
  ReactFlowProvider,
  Node,
  Edge,
  Connection,
  addEdge,
  useNodesState,
  useEdgesState,
  Panel,
} from 'reactflow';
import 'reactflow/dist/style.css';
import { ModuleNode } from './ModuleNode';
import { GraphControls } from './GraphControls';
import { apiClient } from '../services/api';
import { calculateLayout, inferDependencies, highlightViolationPath, type LayoutType } from '../utils/graphLayout';
import { exportGraphToPNG, exportGraphToSVG } from '../utils/graphExport';
import type {
  ModuleStatusResponse,
  ViolationResponse,
  GraphNode,
  GraphEdge,
} from '../types';

interface DependencyGraphProps {
  validationRunId: number;
  roadmapId: string;
  selectedViolation?: ViolationResponse | null;
}

const nodeTypes = {
  module: ModuleNode,
};

function DependencyGraphContent({
  validationRunId,
  roadmapId,
  selectedViolation,
}: DependencyGraphProps) {
  const [nodes, setNodes, onNodesChange] = useNodesState([]);
  const [edges, setEdges, onEdgesChange] = useEdgesState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [statusFilter, setStatusFilter] = useState<string>('ALL');
  const [layoutType, setLayoutType] = useState<LayoutType>('grid');
  const [selectedModule, setSelectedModule] = useState<string | null>(null);
  const [reactFlowInstance, setReactFlowInstance] = useState<any>(null);
  const [isEditMode, setIsEditMode] = useState(false);
  const [autoRefresh, setAutoRefresh] = useState(false);
  const refreshIntervalRef = useRef<number | null>(null);

  const [allNodes, setAllNodes] = useState<GraphNode[]>([]);
  const [allEdges, setAllEdges] = useState<GraphEdge[]>([]);

  useEffect(() => {
    fetchGraphData();
  }, [validationRunId, roadmapId]);

  const fetchGraphData = async () => {
    try {
      setLoading(true);
      setError(null);

      // Fetch roadmap details and module statuses in parallel
      const [roadmapDetails, moduleStatuses] = await Promise.all([
        apiClient.getRoadmapDetails(roadmapId),
        apiClient.getModuleStatuses(validationRunId),
      ]);

      // Create status map
      const statusMap = new Map<string, ModuleStatusResponse>();
      moduleStatuses.forEach((status) => {
        statusMap.set(status.moduleName, status);
      });

      // Create nodes
      const graphNodes: GraphNode[] = roadmapDetails.modules.map((module) => {
        const status = statusMap.get(module.name);
        return {
          id: module.name,
          type: 'module',
          position: { x: 0, y: 0 }, // Will be calculated by layout
          data: {
            label: module.name,
            moduleName: module.name,
            status: status?.status || 'NOT_STARTED',
            violationsCount: status?.violationsCount || 0,
            description: module.description || undefined,
          },
        };
      });

      // Infer dependencies first (needed for hierarchical layout)
      const graphEdges = inferDependencies(roadmapDetails.modules);

      // Calculate layout
      const positionedNodes = calculateLayout(graphNodes, graphEdges, layoutType);

      // Store all nodes and edges
      setAllNodes(positionedNodes);
      setAllEdges(graphEdges);
    } catch (err) {
      console.error('Error fetching graph data:', err);
      setError('Error al cargar el gráfico de dependencias');
    } finally {
      setLoading(false);
    }
  };

  const filterNodesByStatus = (
    nodesToFilter: GraphNode[],
    filter: string
  ): GraphNode[] => {
    if (filter === 'ALL') {
      return nodesToFilter;
    }

    return nodesToFilter.filter((node) => {
      const nodeStatus = node.data.status.toUpperCase();
      switch (filter) {
        case 'PASSED':
          return nodeStatus === 'PASSED' || nodeStatus === 'COMPLETE';
        case 'FAILED':
          return nodeStatus === 'FAILED' || nodeStatus === 'IN_PROGRESS';
        case 'NOT_STARTED':
          return nodeStatus === 'NOT_STARTED';
        default:
          return true;
      }
    });
  };

  // Recalculate layout when layout type changes
  useEffect(() => {
    if (allNodes.length === 0 || allEdges.length === 0) return;

    const nodesWithoutPosition = allNodes.map((n) => ({
      ...n,
      position: { x: 0, y: 0 }, // Reset position for recalculation
    }));

    const repositionedNodes = calculateLayout(
      nodesWithoutPosition,
      allEdges,
      layoutType
    );

    setAllNodes(repositionedNodes);
  }, [layoutType]);

  // Apply filters and update displayed nodes/edges
  useEffect(() => {
    // Apply status filter to nodes
    const filteredNodes = filterNodesByStatus(allNodes, statusFilter);
    
    // Filter edges to only show edges between visible nodes
    const visibleNodeIds = new Set(filteredNodes.map((n) => n.id));
    let filteredEdges = allEdges.filter(
      (e) => visibleNodeIds.has(e.source) && visibleNodeIds.has(e.target)
    );

    // Highlight violation path if violation is selected
    if (selectedViolation && selectedViolation.moduleName) {
      const dependencyChain = parseDependencyChain(selectedViolation.moduleName);
      filteredEdges = highlightViolationPath(filteredEdges, dependencyChain);
    }

    setNodes(filteredNodes as Node[]);
    setEdges(filteredEdges as Edge[]);
  }, [allNodes, allEdges, statusFilter, selectedViolation]);

  const parseDependencyChain = (moduleName: string): string[] => {
    if (moduleName.includes('→')) {
      return moduleName.split('→').map((part) => part.trim());
    }
    return [moduleName];
  };

  const onNodeClick = useCallback((_event: React.MouseEvent, node: Node) => {
    setSelectedModule(node.id);
  }, []);

  const onPaneClick = useCallback(() => {
    setSelectedModule(null);
  }, []);

  const onInit = useCallback((instance: any) => {
    setReactFlowInstance(instance);
    // Fit view after a short delay to ensure nodes are rendered
    setTimeout(() => {
      instance.fitView({ padding: 0.2 });
    }, 100);
  }, []);

  // Auto-refresh functionality
  useEffect(() => {
    if (autoRefresh) {
      refreshIntervalRef.current = setInterval(() => {
        fetchGraphData();
      }, 30000); // Refresh every 30 seconds
    } else {
      if (refreshIntervalRef.current) {
        clearInterval(refreshIntervalRef.current);
        refreshIntervalRef.current = null;
      }
    }

    return () => {
      if (refreshIntervalRef.current) {
        clearInterval(refreshIntervalRef.current);
      }
    };
  }, [autoRefresh, validationRunId, roadmapId]);

  // Export functions
  const handleExportPNG = useCallback(async () => {
    try {
      await exportGraphToPNG(reactFlowInstance, `dependency-graph-${validationRunId}`);
    } catch (error) {
      console.error('Error exporting PNG:', error);
      alert('Error al exportar el gráfico como PNG');
    }
  }, [reactFlowInstance, validationRunId]);

  const handleExportSVG = useCallback(async () => {
    try {
      await exportGraphToSVG(reactFlowInstance, `dependency-graph-${validationRunId}`);
    } catch (error) {
      console.error('Error exporting SVG:', error);
      alert('Error al exportar el gráfico como SVG');
    }
  }, [reactFlowInstance, validationRunId]);

  // Edit mode handlers
  const onConnect = useCallback(
    (params: Connection) => {
      if (isEditMode) {
        setEdges((eds) => addEdge(params, eds));
      }
    },
    [isEditMode, setEdges]
  );

  const onNodeDelete = useCallback(
    (nodesToDelete: Node[]) => {
      if (isEditMode) {
        const nodeIds = nodesToDelete.map((n) => n.id);
        setNodes((nds) => nds.filter((node) => !nodeIds.includes(node.id)));
        setEdges((eds) =>
          eds.filter(
            (edge) =>
              !nodeIds.includes(edge.source) && !nodeIds.includes(edge.target)
          )
        );
      }
    },
    [isEditMode, setNodes, setEdges]
  );

  const onEdgeDelete = useCallback(
    (edgesToDelete: Edge[]) => {
      if (isEditMode) {
        const edgeIds = edgesToDelete.map((e) => e.id);
        setEdges((eds) => eds.filter((edge) => !edgeIds.includes(edge.id)));
      }
    },
    [isEditMode, setEdges]
  );

  const handleAddNode = useCallback(() => {
    if (isEditMode) {
      const newNodeId = `new-module-${Date.now()}`;
      const newNode: Node = {
        id: newNodeId,
        type: 'module',
        position: {
          x: Math.random() * 400 + 100,
          y: Math.random() * 400 + 100,
        },
        data: {
          label: 'Nuevo Módulo',
          moduleName: newNodeId,
          status: 'NOT_STARTED',
          violationsCount: 0,
        },
      };
      setNodes((nds) => [...nds, newNode]);
    }
  }, [isEditMode, setNodes]);

  if (loading) {
    return (
      <div className="flex h-[600px] items-center justify-center rounded-lg border border-gray-200 bg-white">
        <div className="text-gray-500">Cargando gráfico de dependencias...</div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="rounded-lg border border-red-300 bg-red-50 p-4 text-red-800">
        {error}
      </div>
    );
  }

  return (
    <div className="space-y-4">
      <GraphControls
        reactFlowInstance={reactFlowInstance}
        onFilterChange={setStatusFilter}
        statusFilter={statusFilter}
        layoutType={layoutType}
        onLayoutChange={(layout) => setLayoutType(layout as LayoutType)}
        onExportPNG={handleExportPNG}
        onExportSVG={handleExportSVG}
        isEditMode={isEditMode}
        onToggleEditMode={() => setIsEditMode(!isEditMode)}
      />

      {/* Auto-refresh toggle */}
      <div className="flex items-center space-x-2">
        <label className="flex items-center space-x-2">
          <input
            type="checkbox"
            checked={autoRefresh}
            onChange={(e) => setAutoRefresh(e.target.checked)}
            className="rounded border-gray-300"
          />
          <span className="text-sm text-gray-700">
            Actualización automática (30s)
          </span>
        </label>
      </div>

      <div className="h-[600px] rounded-lg border border-gray-200 bg-white relative">
        <ReactFlow
          nodes={nodes}
          edges={edges}
          nodeTypes={nodeTypes}
          onNodesChange={onNodesChange}
          onEdgesChange={onEdgesChange}
          onConnect={isEditMode ? onConnect : undefined}
          onNodeClick={onNodeClick}
          onPaneClick={onPaneClick}
          onInit={onInit}
          nodesDraggable={isEditMode}
          nodesConnectable={isEditMode}
          elementsSelectable={isEditMode}
          deleteKeyCode={isEditMode ? 'Delete' : null}
          onNodesDelete={isEditMode ? onNodeDelete : undefined}
          onEdgesDelete={isEditMode ? onEdgeDelete : undefined}
          fitView
          attributionPosition="bottom-left"
        >
          <Background />
          <Controls />
          <MiniMap
            nodeColor={(node) => {
              const status = (node.data as any)?.status || 'NOT_STARTED';
              if (status === 'PASSED' || status === 'COMPLETE') return '#10b981';
              if (status === 'FAILED' || status === 'IN_PROGRESS') return '#f59e0b';
              return '#9ca3af';
            }}
          />
          {isEditMode && (
            <Panel position="top-right">
              <button
                onClick={handleAddNode}
                className="rounded-md bg-blue-600 px-3 py-2 text-sm font-medium text-white hover:bg-blue-700"
              >
                + Agregar Nodo
              </button>
            </Panel>
          )}
        </ReactFlow>
      </div>

      {/* Module Detail Panel */}
      {selectedModule && (
        <div className="rounded-lg border border-gray-200 bg-white p-4 shadow">
          <h3 className="mb-2 text-lg font-semibold text-gray-900">
            Detalles del Módulo
          </h3>
          {nodes
            .find((n) => n.id === selectedModule)
            ?.data && (
            <div className="space-y-2 text-sm">
              <div>
                <span className="font-medium">Nombre: </span>
                <span className="text-gray-700">
                  {(nodes.find((n) => n.id === selectedModule)?.data as any)
                    ?.moduleName}
                </span>
              </div>
              <div>
                <span className="font-medium">Estado: </span>
                <span className="text-gray-700">
                  {(nodes.find((n) => n.id === selectedModule)?.data as any)
                    ?.status}
                </span>
              </div>
              <div>
                <span className="font-medium">Violaciones: </span>
                <span className="text-gray-700">
                  {(nodes.find((n) => n.id === selectedModule)?.data as any)
                    ?.violationsCount || 0}
                </span>
              </div>
            </div>
          )}
        </div>
      )}
    </div>
  );
}

export const DependencyGraph: React.FC<DependencyGraphProps> = (props) => {
  return (
    <ReactFlowProvider>
      <DependencyGraphContent {...props} />
    </ReactFlowProvider>
  );
};
