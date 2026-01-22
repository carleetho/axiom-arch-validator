/**
 * Component for displaying detailed violation information with dependency chain.
 */
import React from 'react';
import type { ViolationResponse } from '../types';

interface ViolationDetailProps {
  violation: ViolationResponse | null;
  onClose: () => void;
}

export const ViolationDetail: React.FC<ViolationDetailProps> = ({
  violation,
  onClose,
}) => {
  if (!violation) {
    return null;
  }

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

  // Parse dependency chain from module name
  // Format: "Project → Budget (FROZEN) → Purchases"
  const parseDependencyChain = (moduleName: string): string[] => {
    // For now, we'll use the module name as a simple chain
    // In a real implementation, this would parse a structured format
    if (moduleName.includes('→')) {
      return moduleName.split('→').map((part) => part.trim());
    }
    return [moduleName];
  };

  const dependencyChain = parseDependencyChain(violation.moduleName);

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50 p-4">
      <div className="w-full max-w-3xl rounded-lg border border-gray-200 bg-white shadow-xl">
        {/* Header */}
        <div className="flex items-center justify-between border-b border-gray-200 px-6 py-4">
          <h2 className="text-xl font-semibold text-gray-900">
            Detalle de Violación
          </h2>
          <button
            onClick={onClose}
            className="rounded-md p-2 text-gray-400 hover:bg-gray-100 hover:text-gray-600"
          >
            <svg
              className="h-6 w-6"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                strokeLinecap="round"
                strokeLinejoin="round"
                strokeWidth={2}
                d="M6 18L18 6M6 6l12 12"
              />
            </svg>
          </button>
        </div>

        {/* Content */}
        <div className="max-h-[calc(100vh-200px)] overflow-y-auto px-6 py-4">
          <div className="space-y-6">
            {/* Severity Badge */}
            <div>
              <label className="block text-sm font-medium text-gray-700">
                Severidad
              </label>
              <div className="mt-2">
                <span
                  className={`inline-flex items-center rounded-full border px-4 py-2 text-sm font-semibold ${getSeverityColor(
                    violation.severity
                  )}`}
                >
                  {violation.severity}
                  {violation.blocking && (
                    <span className="ml-2 text-sm">(Bloqueante)</span>
                  )}
                </span>
              </div>
            </div>

            {/* Rule Name */}
            <div>
              <label className="block text-sm font-medium text-gray-700">
                Regla
              </label>
              <p className="mt-2 text-sm text-gray-900">{violation.ruleName}</p>
            </div>

            {/* Dependency Chain */}
            <div>
              <label className="block text-sm font-medium text-gray-700">
                Cadena de Dependencias
              </label>
              <div className="mt-2 flex flex-wrap items-center gap-2">
                {dependencyChain.map((item, index) => (
                  <React.Fragment key={index}>
                    <span className="rounded-md bg-gray-100 px-3 py-1 text-sm font-medium text-gray-700">
                      {item}
                    </span>
                    {index < dependencyChain.length - 1 && (
                      <span className="text-gray-400">→</span>
                    )}
                  </React.Fragment>
                ))}
              </div>
            </div>

            {/* Module Name */}
            <div>
              <label className="block text-sm font-medium text-gray-700">
                Módulo
              </label>
              <p className="mt-2 text-sm text-gray-900">
                {violation.moduleName}
              </p>
            </div>

            {/* Message */}
            <div>
              <label className="block text-sm font-medium text-gray-700">
                Mensaje
              </label>
              <p className="mt-2 rounded-md bg-gray-50 p-3 text-sm text-gray-900">
                {violation.message}
              </p>
            </div>

            {/* File Path and Line Number */}
            {violation.filePath && (
              <div>
                <label className="block text-sm font-medium text-gray-700">
                  Ubicación
                </label>
                <div className="mt-2 rounded-md bg-gray-50 p-3">
                  <p className="font-mono text-sm text-gray-900">
                    {violation.filePath}
                  </p>
                  {violation.lineNumber && (
                    <p className="mt-1 text-sm text-gray-600">
                      Línea {violation.lineNumber}
                    </p>
                  )}
                </div>
              </div>
            )}

            {/* Validation Run ID */}
            <div>
              <label className="block text-sm font-medium text-gray-700">
                ID de Validación
              </label>
              <p className="mt-2 text-sm text-gray-900">
                #{violation.validationRunId}
              </p>
            </div>
          </div>
        </div>

        {/* Footer */}
        <div className="flex justify-end border-t border-gray-200 px-6 py-4">
          <button
            onClick={onClose}
            className="rounded-md bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
          >
            Cerrar
          </button>
        </div>
      </div>
    </div>
  );
};
