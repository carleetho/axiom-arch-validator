/**
 * Main violation viewer component with filtering, sorting, and detail view.
 */
import React, { useState, useEffect, useMemo } from 'react';
import { ViolationList } from './ViolationList';
import { ViolationDetail } from './ViolationDetail';
import { ViolationFilters } from './ViolationFilters';
import { DependencyGraph } from './DependencyGraph';
import { apiClient } from '../services/api';
import type {
  ViolationResponse,
  ViolationSeverity,
  ViolationType,
  SortField,
  SortDirection,
  ProjectResponse,
} from '../types';

interface ViolationViewerProps {
  validationRunId: number;
}

export const ViolationViewer: React.FC<ViolationViewerProps> = ({
  validationRunId,
}) => {
  const [violations, setViolations] = useState<ViolationResponse[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [selectedViolation, setSelectedViolation] =
    useState<ViolationResponse | null>(null);
  const [project, setProject] = useState<ProjectResponse | null>(null);
  const [showGraph, setShowGraph] = useState(false);

  // Filter and sort state
  const [severityFilter, setSeverityFilter] = useState<
    ViolationSeverity | 'ALL'
  >('ALL');
  const [typeFilter, setTypeFilter] = useState<ViolationType>('ALL');
  const [searchQuery, setSearchQuery] = useState('');
  const [sortField, setSortField] = useState<SortField>('severity');
  const [sortDirection, setSortDirection] = useState<SortDirection>('desc');
  const [currentPage, setCurrentPage] = useState(0);
  const pageSize = 10;

  useEffect(() => {
    fetchData();
  }, [validationRunId]);

  const fetchData = async () => {
    try {
      setLoading(true);
      setError(null);
      
      // Fetch validation, project, and violations in parallel
      const [validationData, violationsData] = await Promise.all([
        apiClient.getValidationResult(validationRunId),
        apiClient.getViolations(validationRunId),
      ]);
      
      setViolations(violationsData);
      
      // Fetch project to get roadmapId
      if (validationData.projectId) {
        try {
          const projectData = await apiClient.getProject(validationData.projectId);
          setProject(projectData);
        } catch (err) {
          console.error('Error fetching project:', err);
        }
      }
    } catch (err) {
      console.error('Error fetching data:', err);
      setError('Error al cargar los datos');
    } finally {
      setLoading(false);
    }
  };

  // Filter violations
  const filteredViolations = useMemo(() => {
    let filtered = [...violations];

    // Filter by severity
    if (severityFilter !== 'ALL') {
      filtered = filtered.filter(
        (v) => v.severity.toUpperCase() === severityFilter.toUpperCase()
      );
    }

    // Filter by type (based on rule name pattern)
    if (typeFilter !== 'ALL') {
      filtered = filtered.filter((v) => {
        const ruleName = v.ruleName.toUpperCase();
        switch (typeFilter) {
          case 'STATE':
            return ruleName.includes('STATE') || ruleName.includes('STATUS');
          case 'DATA':
            return ruleName.includes('DATA') || ruleName.includes('ENTITY');
          case 'TEMPORAL':
            return ruleName.includes('TIME') || ruleName.includes('DATE');
          case 'BUSINESS_LOGIC':
            return (
              ruleName.includes('BUSINESS') ||
              ruleName.includes('RULE') ||
              ruleName.includes('LOGIC')
            );
          default:
            return true;
        }
      });
    }

    // Filter by search query
    if (searchQuery.trim()) {
      const query = searchQuery.toLowerCase();
      filtered = filtered.filter(
        (v) =>
          v.message.toLowerCase().includes(query) ||
          v.moduleName.toLowerCase().includes(query) ||
          v.ruleName.toLowerCase().includes(query)
      );
    }

    return filtered;
  }, [violations, severityFilter, typeFilter, searchQuery]);

  // Sort violations
  const sortedViolations = useMemo(() => {
    const sorted = [...filteredViolations];

    sorted.sort((a, b) => {
      let comparison = 0;

      switch (sortField) {
        case 'severity':
          const severityOrder = { CRITICAL: 3, WARNING: 2, INFO: 1 };
          const aSeverity =
            severityOrder[a.severity.toUpperCase() as keyof typeof severityOrder] || 0;
          const bSeverity =
            severityOrder[b.severity.toUpperCase() as keyof typeof severityOrder] || 0;
          comparison = aSeverity - bSeverity;
          break;
        case 'module':
          comparison = a.moduleName.localeCompare(b.moduleName);
          break;
        case 'rule':
          comparison = a.ruleName.localeCompare(b.ruleName);
          break;
        default:
          comparison = 0;
      }

      return sortDirection === 'asc' ? comparison : -comparison;
    });

    return sorted;
  }, [filteredViolations, sortField, sortDirection]);

  const handleSort = (field: SortField) => {
    if (sortField === field) {
      setSortDirection(sortDirection === 'asc' ? 'desc' : 'asc');
    } else {
      setSortField(field);
      setSortDirection('asc');
    }
    setCurrentPage(0); // Reset to first page on sort
  };

  const handlePageChange = (page: number) => {
    setCurrentPage(page);
  };

  return (
    <div className="min-h-screen bg-gray-50 p-4 md:p-8">
      <div className="mx-auto max-w-7xl">
        {/* Header */}
        <div className="mb-6">
          <h1 className="text-3xl font-bold text-gray-900">
            Visor de Violaciones
          </h1>
          <p className="mt-2 text-gray-600">
            Validación #{validationRunId} - {violations.length} violaciones
            encontradas
          </p>
        </div>

        {/* Error Message */}
        {error && (
          <div className="mb-4 rounded-lg border border-red-300 bg-red-50 p-4 text-red-800">
            {error}
          </div>
        )}

        {/* Filters */}
        <ViolationFilters
          severityFilter={severityFilter}
          typeFilter={typeFilter}
          searchQuery={searchQuery}
          onSeverityChange={setSeverityFilter}
          onTypeChange={setTypeFilter}
          onSearchChange={setSearchQuery}
        />

        {/* Violation List */}
        <ViolationList
          violations={sortedViolations}
          loading={loading}
          onViolationClick={setSelectedViolation}
          sortField={sortField}
          sortDirection={sortDirection}
          onSort={handleSort}
          currentPage={currentPage}
          pageSize={pageSize}
          onPageChange={handlePageChange}
        />

        {/* Dependency Graph Toggle */}
        {project?.roadmapId && (
          <div className="mb-4">
            <button
              onClick={() => setShowGraph(!showGraph)}
              className="rounded-md bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
            >
              {showGraph ? 'Ocultar' : 'Mostrar'} Gráfico de Dependencias
            </button>
          </div>
        )}

        {/* Dependency Graph */}
        {showGraph && project?.roadmapId && (
          <div className="mb-6">
            <h2 className="mb-4 text-2xl font-bold text-gray-900">
              Gráfico de Dependencias
            </h2>
            <DependencyGraph
              validationRunId={validationRunId}
              roadmapId={project.roadmapId}
              selectedViolation={selectedViolation}
            />
          </div>
        )}

        {/* Violation Detail Modal */}
        {selectedViolation && (
          <ViolationDetail
            violation={selectedViolation}
            onClose={() => setSelectedViolation(null)}
          />
        )}
      </div>
    </div>
  );
};
