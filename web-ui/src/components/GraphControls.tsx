/**
 * Component for graph controls (zoom, pan, fit view, reset).
 */
import React from 'react';
import { ReactFlowInstance } from 'reactflow';

interface GraphControlsProps {
  reactFlowInstance: ReactFlowInstance | null;
  onFilterChange: (status: string) => void;
  statusFilter: string;
  layoutType: string;
  onLayoutChange: (layout: string) => void;
  onExportPNG: () => void;
  onExportSVG: () => void;
  isEditMode: boolean;
  onToggleEditMode: () => void;
}

export const GraphControls: React.FC<GraphControlsProps> = ({
  reactFlowInstance,
  onFilterChange,
  statusFilter,
  layoutType,
  onLayoutChange,
  onExportPNG,
  onExportSVG,
  isEditMode,
  onToggleEditMode,
}) => {
  const handleZoomIn = () => {
    if (reactFlowInstance) {
      reactFlowInstance.zoomIn();
    }
  };

  const handleZoomOut = () => {
    if (reactFlowInstance) {
      reactFlowInstance.zoomOut();
    }
  };

  const handleFitView = () => {
    if (reactFlowInstance) {
      reactFlowInstance.fitView({ padding: 0.2 });
    }
  };

  const handleReset = () => {
    if (reactFlowInstance) {
      reactFlowInstance.setViewport({ x: 0, y: 0, zoom: 1 });
    }
  };

  return (
    <div className="mb-4 flex flex-wrap items-center justify-between gap-4 rounded-lg border border-gray-200 bg-white p-4 shadow-sm">
      {/* Zoom Controls */}
      <div className="flex items-center space-x-2">
        <button
          onClick={handleZoomIn}
          className="rounded-md border border-gray-300 bg-white px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
          title="Acercar"
        >
          <svg
            className="h-5 w-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M12 6v6m0 0v6m0-6h6m-6 0H6"
            />
          </svg>
        </button>
        <button
          onClick={handleZoomOut}
          className="rounded-md border border-gray-300 bg-white px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
          title="Alejar"
        >
          <svg
            className="h-5 w-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M20 12H4"
            />
          </svg>
        </button>
        <button
          onClick={handleFitView}
          className="rounded-md border border-gray-300 bg-white px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
          title="Ajustar vista"
        >
          <svg
            className="h-5 w-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M4 8V4m0 0h4M4 4l5 5m11-1V4m0 0h-4m4 0l-5 5M4 16v4m0 0h4m-4 0l5-5m11 5l-5-5m5 5v-4m0 4h-4"
            />
          </svg>
        </button>
        <button
          onClick={handleReset}
          className="rounded-md border border-gray-300 bg-white px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
          title="Restablecer"
        >
          <svg
            className="h-5 w-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"
            />
          </svg>
        </button>
      </div>

      {/* Layout Selector */}
      <div className="flex items-center space-x-2">
        <label className="text-sm font-medium text-gray-700">
          Layout:
        </label>
        <select
          value={layoutType}
          onChange={(e) => onLayoutChange(e.target.value)}
          className="rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
        >
          <option value="grid">Grid</option>
          <option value="hierarchical">Jerárquico</option>
          <option value="circular">Circular</option>
        </select>
      </div>

      {/* Status Filter */}
      <div className="flex items-center space-x-2">
        <label className="text-sm font-medium text-gray-700">
          Filtrar por estado:
        </label>
        <select
          value={statusFilter}
          onChange={(e) => onFilterChange(e.target.value)}
          className="rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
        >
          <option value="ALL">Todos</option>
          <option value="PASSED">Completados</option>
          <option value="FAILED">Fallidos</option>
          <option value="NOT_STARTED">No Iniciados</option>
        </select>
      </div>

      {/* Export Controls */}
      <div className="flex items-center space-x-2">
        <button
          onClick={onExportPNG}
          className="rounded-md border border-gray-300 bg-white px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
          title="Exportar como PNG"
        >
          PNG
        </button>
        <button
          onClick={onExportSVG}
          className="rounded-md border border-gray-300 bg-white px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
          title="Exportar como SVG"
        >
          SVG
        </button>
      </div>

      {/* Edit Mode Toggle */}
      <div className="flex items-center space-x-2">
        <button
          onClick={onToggleEditMode}
          className={`rounded-md px-3 py-2 text-sm font-medium ${
            isEditMode
              ? 'bg-blue-600 text-white hover:bg-blue-700'
              : 'border border-gray-300 bg-white text-gray-700 hover:bg-gray-50'
          }`}
          title="Modo edición"
        >
          {isEditMode ? 'Edición ON' : 'Edición OFF'}
        </button>
      </div>
    </div>
  );
};
