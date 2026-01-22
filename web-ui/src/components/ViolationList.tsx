/**
 * Component for displaying violations in a table with sorting and filtering.
 */
import React from 'react';
import type {
  ViolationResponse,
  SortField,
  SortDirection,
} from '../types';

interface ViolationListProps {
  violations: ViolationResponse[];
  loading?: boolean;
  onViolationClick: (violation: ViolationResponse) => void;
  sortField: SortField;
  sortDirection: SortDirection;
  onSort: (field: SortField) => void;
  currentPage: number;
  pageSize: number;
  onPageChange: (page: number) => void;
}

export const ViolationList: React.FC<ViolationListProps> = ({
  violations,
  loading = false,
  onViolationClick,
  sortField,
  sortDirection,
  onSort,
  currentPage,
  pageSize,
  onPageChange,
}) => {
  const getSeverityColor = (severity: string) => {
    switch (severity.toUpperCase()) {
      case 'CRITICAL':
        return 'bg-red-100 text-red-800 border-red-300';
      case 'WARNING':
        return 'bg-yellow-100 text-yellow-800 border-yellow-300';
      case 'INFO':
        return 'bg-blue-100 text-blue-800 border-blue-300';
      default:
        return 'bg-gray-100 text-gray-800 border-gray-300';
    }
  };

  const getSeverityBadge = (severity: string, blocking: boolean) => {
    const colorClass = getSeverityColor(severity);
    return (
      <span
        className={`inline-flex items-center rounded-full border px-3 py-1 text-xs font-semibold ${colorClass}`}
      >
        {severity}
        {blocking && (
          <span className="ml-1 text-xs">🔴</span>
        )}
      </span>
    );
  };

  const SortButton: React.FC<{
    field: SortField;
    label: string;
  }> = ({ field, label }) => {
    const isActive = sortField === field;
    return (
      <button
        onClick={() => onSort(field)}
        className="flex items-center space-x-1 text-left font-medium text-gray-700 hover:text-gray-900"
      >
        <span>{label}</span>
        {isActive && (
          <span className="text-xs">
            {sortDirection === 'asc' ? '↑' : '↓'}
          </span>
        )}
      </button>
    );
  };

  const totalPages = Math.ceil(violations.length / pageSize);
  const startIndex = currentPage * pageSize;
  const endIndex = startIndex + pageSize;
  const paginatedViolations = violations.slice(startIndex, endIndex);

  if (loading) {
    return (
      <div className="flex items-center justify-center p-8">
        <div className="text-gray-500">Cargando violaciones...</div>
      </div>
    );
  }

  if (violations.length === 0) {
    return (
      <div className="rounded-lg border border-gray-200 bg-white p-8 text-center">
        <p className="text-gray-500">No se encontraron violaciones</p>
      </div>
    );
  }

  return (
    <div className="space-y-4">
      <div className="overflow-hidden rounded-lg border border-gray-200 bg-white shadow">
        <div className="overflow-x-auto">
          <table className="min-w-full divide-y divide-gray-200">
            <thead className="bg-gray-50">
              <tr>
                <th className="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                  <SortButton field="severity" label="Severidad" />
                </th>
                <th className="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                  <SortButton field="rule" label="Regla" />
                </th>
                <th className="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                  <SortButton field="module" label="Módulo" />
                </th>
                <th className="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                  Mensaje
                </th>
                <th className="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                  Ubicación
                </th>
              </tr>
            </thead>
            <tbody className="divide-y divide-gray-200 bg-white">
              {paginatedViolations.map((violation) => (
                <tr
                  key={violation.id}
                  onClick={() => onViolationClick(violation)}
                  className="cursor-pointer hover:bg-gray-50 transition-colors"
                >
                  <td className="whitespace-nowrap px-6 py-4 text-sm">
                    {getSeverityBadge(violation.severity, violation.blocking)}
                  </td>
                  <td className="whitespace-nowrap px-6 py-4 text-sm font-medium text-gray-900">
                    {violation.ruleName}
                  </td>
                  <td className="whitespace-nowrap px-6 py-4 text-sm text-gray-500">
                    {violation.moduleName}
                  </td>
                  <td className="px-6 py-4 text-sm text-gray-500">
                    <div className="max-w-md truncate" title={violation.message}>
                      {violation.message}
                    </div>
                  </td>
                  <td className="whitespace-nowrap px-6 py-4 text-sm text-gray-500">
                    {violation.filePath ? (
                      <div>
                        <div className="font-mono text-xs">
                          {violation.filePath}
                        </div>
                        {violation.lineNumber && (
                          <div className="text-xs text-gray-400">
                            Línea {violation.lineNumber}
                          </div>
                        )}
                      </div>
                    ) : (
                      <span className="text-gray-400">-</span>
                    )}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>

        {totalPages > 1 && (
          <div className="flex items-center justify-between border-t border-gray-200 bg-white px-6 py-3">
            <div className="text-sm text-gray-700">
              Mostrando {startIndex + 1}-
              {Math.min(endIndex, violations.length)} de {violations.length}{' '}
              violaciones
            </div>
            <div className="flex space-x-2">
              <button
                onClick={() => onPageChange(currentPage - 1)}
                disabled={currentPage === 0}
                className="rounded-md border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 disabled:cursor-not-allowed disabled:opacity-50"
              >
                Anterior
              </button>
              <span className="flex items-center px-4 text-sm text-gray-700">
                Página {currentPage + 1} de {totalPages}
              </span>
              <button
                onClick={() => onPageChange(currentPage + 1)}
                disabled={currentPage >= totalPages - 1}
                className="rounded-md border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 disabled:cursor-not-allowed disabled:opacity-50"
              >
                Siguiente
              </button>
            </div>
          </div>
        )}
      </div>
    </div>
  );
};
