/**
 * Component for displaying validation status summary card.
 */
import React from 'react';

interface ValidationStatusCardProps {
  title: string;
  count: number;
  status: 'passed' | 'failed' | 'warning' | 'total';
  icon?: React.ReactNode;
}

export const ValidationStatusCard: React.FC<ValidationStatusCardProps> = ({
  title,
  count,
  status,
  icon,
}) => {
  const getStatusColor = () => {
    switch (status) {
      case 'passed':
        return 'bg-green-100 text-green-800 border-green-300';
      case 'failed':
        return 'bg-red-100 text-red-800 border-red-300';
      case 'warning':
        return 'bg-yellow-100 text-yellow-800 border-yellow-300';
      default:
        return 'bg-blue-100 text-blue-800 border-blue-300';
    }
  };

  return (
    <div
      className={`rounded-lg border-2 p-6 shadow-md transition-all hover:shadow-lg ${getStatusColor()}`}
    >
      <div className="flex items-center justify-between">
        <div>
          <p className="text-sm font-medium opacity-75">{title}</p>
          <p className="mt-2 text-3xl font-bold">{count}</p>
        </div>
        {icon && <div className="text-4xl opacity-50">{icon}</div>}
      </div>
    </div>
  );
};
