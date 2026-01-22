/**
 * Graph layout utilities for dependency graph visualization.
 */
import type { GraphNode, GraphEdge } from '../types';

export type LayoutType = 'grid' | 'hierarchical' | 'circular';

/**
 * Calculates positions for nodes using a simple grid layout.
 *
 * @param nodes graph nodes
 * @returns nodes with calculated positions
 */
export function calculateGridLayout(
  nodes: GraphNode[]
): GraphNode[] {
  if (nodes.length === 0) {
    return nodes;
  }

  // Simple grid layout
  const cols = Math.ceil(Math.sqrt(nodes.length));
  const nodeWidth = 200;
  const nodeHeight = 100;
  const spacing = 50;

  const positionedNodes = nodes.map((node, index) => {
    const row = Math.floor(index / cols);
    const col = index % cols;

    return {
      ...node,
      position: {
        x: col * (nodeWidth + spacing) + spacing,
        y: row * (nodeHeight + spacing) + spacing,
      },
    };
  });

  return positionedNodes;
}

/**
 * Calculates positions for nodes using a hierarchical layout.
 * Organizes nodes in layers based on dependencies.
 *
 * @param nodes graph nodes
 * @param edges graph edges
 * @returns nodes with calculated positions
 */
export function calculateHierarchicalLayout(
  nodes: GraphNode[],
  edges: GraphEdge[]
): GraphNode[] {
  if (nodes.length === 0) {
    return nodes;
  }

  // Build adjacency list and calculate in-degrees
  const nodeMap = new Map<string, GraphNode>();
  const inDegree = new Map<string, number>();
  const children = new Map<string, string[]>();

  nodes.forEach((node) => {
    nodeMap.set(node.id, node);
    inDegree.set(node.id, 0);
    children.set(node.id, []);
  });

  edges.forEach((edge) => {
    const currentInDegree = inDegree.get(edge.target) || 0;
    inDegree.set(edge.target, currentInDegree + 1);
    
    const childList = children.get(edge.source) || [];
    childList.push(edge.target);
    children.set(edge.source, childList);
  });

  // Topological sort to assign layers
  const layers: string[][] = [];
  const processed = new Set<string>();
  const layerMap = new Map<string, number>();

  // Find root nodes (in-degree = 0)
  const roots: string[] = [];
  inDegree.forEach((degree, nodeId) => {
    if (degree === 0) {
      roots.push(nodeId);
    }
  });

  // If no roots, use all nodes as roots
  if (roots.length === 0) {
    roots.push(...Array.from(nodeMap.keys()));
  }

  // BFS to assign layers
  let currentLayer = 0;
  let currentLevel = [...roots];

  while (currentLevel.length > 0) {
    layers.push([...currentLevel]);
    currentLevel.forEach((nodeId) => {
      layerMap.set(nodeId, currentLayer);
      processed.add(nodeId);
    });

    const nextLevel: string[] = [];
    currentLevel.forEach((nodeId) => {
      const childList = children.get(nodeId) || [];
      childList.forEach((childId) => {
        if (!processed.has(childId)) {
          const remainingInDegree = (inDegree.get(childId) || 0) - 1;
          inDegree.set(childId, remainingInDegree);
          if (remainingInDegree === 0) {
            nextLevel.push(childId);
          }
        }
      });
    });

    currentLevel = nextLevel;
    currentLayer++;
  }

  // Assign remaining nodes to last layer
  nodes.forEach((node) => {
    if (!layerMap.has(node.id)) {
      layerMap.set(node.id, currentLayer);
      if (!layers[currentLayer]) {
        layers[currentLayer] = [];
      }
      layers[currentLayer].push(node.id);
    }
  });

  // Position nodes in layers
  const layerSpacing = 300;
  const nodeSpacing = 250;

  const positionedNodes = nodes.map((node) => {
    const layer = layerMap.get(node.id) || 0;
    const layerNodes = layers[layer] || [];
    const indexInLayer = layerNodes.indexOf(node.id);
    const nodesInLayer = layerNodes.length;

    const x = layer * layerSpacing + 100;
    const y = (indexInLayer - (nodesInLayer - 1) / 2) * nodeSpacing + 200;

    return {
      ...node,
      position: { x, y },
    };
  });

  return positionedNodes;
}

/**
 * Calculates positions for nodes using a circular layout.
 *
 * @param nodes graph nodes
 * @returns nodes with calculated positions
 */
export function calculateCircularLayout(
  nodes: GraphNode[]
): GraphNode[] {
  if (nodes.length === 0) {
    return nodes;
  }

  const centerX = 400;
  const centerY = 400;
  const radius = Math.max(300, nodes.length * 15);
  const angleStep = (2 * Math.PI) / nodes.length;

  const positionedNodes = nodes.map((node, index) => {
    const angle = index * angleStep - Math.PI / 2; // Start from top
    const x = centerX + radius * Math.cos(angle);
    const y = centerY + radius * Math.sin(angle);

    return {
      ...node,
      position: { x, y },
    };
  });

  return positionedNodes;
}

/**
 * Calculates positions for nodes based on layout type.
 *
 * @param nodes graph nodes
 * @param edges graph edges (required for hierarchical layout)
 * @param layoutType type of layout to use
 * @returns nodes with calculated positions
 */
export function calculateLayout(
  nodes: GraphNode[],
  edges: GraphEdge[] = [],
  layoutType: LayoutType = 'grid'
): GraphNode[] {
  switch (layoutType) {
    case 'hierarchical':
      return calculateHierarchicalLayout(nodes, edges);
    case 'circular':
      return calculateCircularLayout(nodes);
    case 'grid':
    default:
      return calculateGridLayout(nodes);
  }
}

/**
 * Infers dependencies from module names and paths.
 * For MVP, creates dependencies based on module name patterns.
 *
 * @param modules list of modules
 * @returns list of edges representing dependencies
 */
export function inferDependencies(
  modules: Array<{ name: string; path: string }>
): GraphEdge[] {
  const edges: GraphEdge[] = [];

  // Simple dependency inference: modules with similar prefixes
  // In a real implementation, this would parse actual dependency declarations
  for (let i = 0; i < modules.length; i++) {
    for (let j = i + 1; j < modules.length; j++) {
      const module1 = modules[i];
      const module2 = modules[j];

      // Create edge if modules share a common prefix or follow a pattern
      if (shouldCreateEdge(module1.name, module2.name)) {
        edges.push({
          id: `${module1.name}-${module2.name}`,
          source: module1.name,
          target: module2.name,
          type: 'smoothstep',
          animated: false,
        });
      }
    }
  }

  return edges;
}

/**
 * Determines if an edge should be created between two modules.
 * Simple heuristic for MVP - can be enhanced with actual dependency data.
 */
function shouldCreateEdge(module1: string, module2: string): boolean {
  // Simple heuristic: create edge if modules share common prefix
  // or if one is a submodule of another
  const parts1 = module1.toLowerCase().split(/[-_]/);
  const parts2 = module2.toLowerCase().split(/[-_]/);

  // Check for common prefix
  if (parts1[0] === parts2[0] && parts1.length > 1 && parts2.length > 1) {
    return true;
  }

  // Check if one contains the other
  if (module1.toLowerCase().includes(module2.toLowerCase()) ||
      module2.toLowerCase().includes(module1.toLowerCase())) {
    return true;
  }

  return false;
}

/**
 * Highlights violation paths in the graph.
 *
 * @param edges existing edges
 * @param violationPath dependency chain from violation
 * @returns edges with highlighted violation paths
 */
export function highlightViolationPath(
  edges: GraphEdge[],
  violationPath: string[]
): GraphEdge[] {
  const highlightedEdges = edges.map((edge) => {
    // Check if this edge is part of the violation path
    const sourceIndex = violationPath.indexOf(edge.source);
    const targetIndex = violationPath.indexOf(edge.target);

    if (
      sourceIndex !== -1 &&
      targetIndex !== -1 &&
      targetIndex === sourceIndex + 1
    ) {
      // This edge is part of the violation path
      return {
        ...edge,
        style: {
          stroke: '#ef4444',
          strokeWidth: 3,
        },
        animated: true,
      };
    }

    return edge;
  });

  return highlightedEdges;
}
