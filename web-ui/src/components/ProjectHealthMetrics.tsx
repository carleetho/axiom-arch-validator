/**
 * Component for displaying project health metrics with charts.
 */
import React from 'react';
import {
  LineChart,
  Line,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  Legend,
  ResponsiveContainer,
} from 'recharts';
import type { ValidationResponse } from '../types';

interface ProjectHealthMetricsProps {
  validations: ValidationResponse[];
  loading?: boolean;
}

export const ProjectHealthMetrics: React.FC<ProjectHealthMetricsProps> = ({
  validations,
  loading = false,
}) => {
  // Calculate pass rate over time
  const calculatePassRateData = () => {
    const sortedValidations = [...validations]
      .sort(
        (a, b) =>
          new Date(a.startedAt).getTime() - new Date(b.startedAt).getTime()
      )
      .slice(-10); // Last 10 validations

    return sortedValidations.map((validation) => {
      const total = validation.totalViolations;
      const passed = total === 0 ? 100 : Math.max(0, 100 - (validation.blockingViolations / total) * 100);
      return {
        date: new Date(validation.startedAt).toLocaleDateString('es-ES', {
          month: 'short',
          day: 'numeric',
        }),
        passRate: Math.round(passed),
        violations: validation.totalViolations,
      };
    });
  };

  // Calculate violation trends
  const calculateViolationTrends = () => {
    const sortedValidations = [...validations]
      .sort(
        (a, b) =>
          new Date(a.startedAt).getTime() - new Date(b.startedAt).getTime()
      )
      .slice(-10); // Last 10 validations

    return sortedValidations.map((validation) => ({
      date: new Date(validation.startedAt).toLocaleDateString('es-ES', {
        month: 'short',
        day: 'numeric',
      }),
      total: validation.totalViolations,
      blocking: validation.blockingViolations,
      warnings: validation.totalViolations - validation.blockingViolations,
    }));
  };

  const passRateData = calculatePassRateData();
  const violationTrends = calculateViolationTrends();

  if (loading) {
    return (
      <div className="flex items-center justify-center p-8">
        <div className="text-gray-500">Cargando métricas...</div>
      </div>
    );
  }

  if (validations.length === 0) {
    return (
      <div className="rounded-lg border border-gray-200 bg-white p-8 text-center">
        <p className="text-gray-500">No hay datos suficientes para mostrar métricas</p>
      </div>
    );
  }

  return (
    <div className="space-y-6">
      {/* Pass Rate Chart */}
      <div className="rounded-lg border border-gray-200 bg-white p-6 shadow">
        <h3 className="mb-4 text-lg font-semibold text-gray-900">
          Tasa de Éxito
        </h3>
        <ResponsiveContainer width="100%" height={300}>
          <LineChart data={passRateData}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="date" />
            <YAxis domain={[0, 100]} />
            <Tooltip />
            <Legend />
            <Line
              type="monotone"
              dataKey="passRate"
              stroke="#10b981"
              strokeWidth={2}
              name="Tasa de Éxito (%)"
            />
          </LineChart>
        </ResponsiveContainer>
      </div>

      {/* Violation Trends Chart */}
      <div className="rounded-lg border border-gray-200 bg-white p-6 shadow">
        <h3 className="mb-4 text-lg font-semibold text-gray-900">
          Tendencias de Violaciones
        </h3>
        <ResponsiveContainer width="100%" height={300}>
          <BarChart data={violationTrends}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="date" />
            <YAxis />
            <Tooltip />
            <Legend />
            <Bar dataKey="blocking" stackId="a" fill="#ef4444" name="Bloqueantes" />
            <Bar dataKey="warnings" stackId="a" fill="#f59e0b" name="Advertencias" />
          </BarChart>
        </ResponsiveContainer>
      </div>
    </div>
  );
};
