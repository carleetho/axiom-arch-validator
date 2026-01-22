/**
 * Main dashboard component displaying validation status overview.
 */
import React, { useState, useEffect } from 'react';
import { ValidationStatusCard } from './ValidationStatusCard';
import { RecentValidationsTable } from './RecentValidationsTable';
import { ProjectHealthMetrics } from './ProjectHealthMetrics';
import { apiClient } from '../services/api';
import type { ValidationResponse } from '../types';

const POLLING_INTERVAL = 30000; // 30 seconds

export const Dashboard: React.FC = () => {
  const [validations, setValidations] = useState<ValidationResponse[]>([]);
  const [loading, setLoading] = useState(true);
  const [currentPage, setCurrentPage] = useState(0);
  const [totalPages, setTotalPages] = useState(1);
  const [totalElements, setTotalElements] = useState(0);
  const [error, setError] = useState<string | null>(null);

  const fetchValidations = async (page: number = 0) => {
    try {
      setLoading(true);
      setError(null);
      const response = await apiClient.listValidations(page, 10);
      setValidations(response.content);
      setTotalPages(response.totalPages);
      setTotalElements(response.totalElements);
      setCurrentPage(page);
    } catch (err) {
      console.error('Error fetching validations:', err);
      setError('Error al cargar las validaciones');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchValidations(0);
  }, []);

  useEffect(() => {
    // Set up polling
    const interval = setInterval(() => {
      fetchValidations(currentPage);
    }, POLLING_INTERVAL);

    return () => clearInterval(interval);
  }, [currentPage]);

  // Calculate status counts
  const statusCounts = {
    total: validations.length,
    passed: validations.filter(
      (v) => v.status === 'COMPLETED' && v.blockingViolations === 0
    ).length,
    failed: validations.filter((v) => v.blockingViolations > 0).length,
    warning: validations.filter(
      (v) => v.status === 'COMPLETED' && v.totalViolations > 0 && v.blockingViolations === 0
    ).length,
  };

  const handlePageChange = (page: number) => {
    fetchValidations(page);
  };

  return (
    <div className="min-h-screen bg-gray-50 p-4 md:p-8">
      <div className="mx-auto max-w-7xl">
        {/* Header */}
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900">Dashboard</h1>
          <p className="mt-2 text-gray-600">
            Resumen del estado de las validaciones
          </p>
        </div>

        {/* Error Message */}
        {error && (
          <div className="mb-4 rounded-lg border border-red-300 bg-red-50 p-4 text-red-800">
            {error}
          </div>
        )}

        {/* Status Cards */}
        <div className="mb-8 grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
          <ValidationStatusCard
            title="Total Validaciones"
            count={statusCounts.total}
            status="total"
            icon={<span>📊</span>}
          />
          <ValidationStatusCard
            title="Exitosas"
            count={statusCounts.passed}
            status="passed"
            icon={<span>✅</span>}
          />
          <ValidationStatusCard
            title="Fallidas"
            count={statusCounts.failed}
            status="failed"
            icon={<span>❌</span>}
          />
          <ValidationStatusCard
            title="Advertencias"
            count={statusCounts.warning}
            status="warning"
            icon={<span>⚠️</span>}
          />
        </div>

        {/* Recent Validations Table */}
        <div className="mb-8">
          <h2 className="mb-4 text-xl font-semibold text-gray-900">
            Validaciones Recientes
          </h2>
          <RecentValidationsTable
            validations={validations}
            loading={loading}
            onPageChange={handlePageChange}
            currentPage={currentPage}
            totalPages={totalPages}
            totalElements={totalElements}
          />
        </div>

        {/* Project Health Metrics */}
        <div className="mb-8">
          <h2 className="mb-4 text-xl font-semibold text-gray-900">
            Métricas de Salud del Proyecto
          </h2>
          <ProjectHealthMetrics validations={validations} loading={loading} />
        </div>
      </div>
    </div>
  );
};
