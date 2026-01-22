/**
 * Custom node component for graph visualization.
 */
import React from 'react';
import { Handle, Position } from 'reactflow';

interface ModuleNodeProps {
  data: {
    label: string;
    moduleName: string;
    status: string;
    violationsCount: number;
    description?: string;
  };
}

export const ModuleNode: React.FC<ModuleNodeProps> = ({ data }) => {
  const getStatusColor = () => {
    switch (data.status.toUpperCase()) {
      case 'PASSED':
      case 'COMPLETE':
        return 'bg-green-100 border-green-300 text-green-800';
      case 'FAILED':
      case 'IN_PROGRESS':
        return 'bg-yellow-100 border-yellow-300 text-yellow-800';
      case 'NOT_STARTED':
      default:
        return 'bg-gray-100 border-gray-300 text-gray-800';
    }
  };

  return (
    <div
      className={`min-w-[150px] rounded-lg border-2 p-3 shadow-md ${getStatusColor()}`}
    >
      <Handle type="target" position={Position.Top} />
      <div className="text-center">
        <div className="font-semibold text-sm">{data.label}</div>
        {data.violationsCount > 0 && (
          <div className="mt-1 text-xs font-medium text-red-600">
            {data.violationsCount} violación{data.violationsCount !== 1 ? 'es' : ''}
          </div>
        )}
        <div className="mt-1 text-xs opacity-75">{data.status}</div>
      </div>
      <Handle type="source" position={Position.Bottom} />
    </div>
  );
};
