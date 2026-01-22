/**
 * Component for filtering violations by severity and type.
 */
import React from 'react';
import type { ViolationSeverity, ViolationType } from '../types';

interface ViolationFiltersProps {
  severityFilter: ViolationSeverity | 'ALL';
  typeFilter: ViolationType;
  searchQuery: string;
  onSeverityChange: (severity: ViolationSeverity | 'ALL') => void;
  onTypeChange: (type: ViolationType) => void;
  onSearchChange: (query: string) => void;
}

export const ViolationFilters: React.FC<ViolationFiltersProps> = ({
  severityFilter,
  typeFilter,
  searchQuery,
  onSeverityChange,
  onTypeChange,
  onSearchChange,
}) => {
  return (
    <div className="mb-6 space-y-4 rounded-lg border border-gray-200 bg-white p-4 shadow-sm">
      <div className="grid grid-cols-1 gap-4 md:grid-cols-3">
        {/* Search Box */}
        <div>
          <label className="mb-2 block text-sm font-medium text-gray-700">
            Buscar
          </label>
          <input
            type="text"
            value={searchQuery}
            onChange={(e) => onSearchChange(e.target.value)}
            placeholder="Buscar por mensaje o módulo..."
            className="w-full rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
          />
        </div>

        {/* Severity Filter */}
        <div>
          <label className="mb-2 block text-sm font-medium text-gray-700">
            Severidad
          </label>
          <select
            value={severityFilter}
            onChange={(e) =>
              onSeverityChange(e.target.value as ViolationSeverity | 'ALL')
            }
            className="w-full rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
          >
            <option value="ALL">Todas</option>
            <option value="CRITICAL">Críticas</option>
            <option value="WARNING">Advertencias</option>
            <option value="INFO">Información</option>
          </select>
        </div>

        {/* Type Filter */}
        <div>
          <label className="mb-2 block text-sm font-medium text-gray-700">
            Tipo
          </label>
          <select
            value={typeFilter}
            onChange={(e) => onTypeChange(e.target.value as ViolationType)}
            className="w-full rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
          >
            <option value="ALL">Todos</option>
            <option value="STATE">Estado</option>
            <option value="DATA">Datos</option>
            <option value="TEMPORAL">Temporal</option>
            <option value="BUSINESS_LOGIC">Lógica de Negocio</option>
          </select>
        </div>
      </div>
    </div>
  );
};
