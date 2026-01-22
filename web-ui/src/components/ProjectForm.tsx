/**
 * Form component for creating and editing projects.
 */
import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { apiClient } from '../services/api';
import { RoadmapSelector } from './RoadmapSelector';
import type { ProjectRequest } from '../types';

interface ProjectFormProps {
  projectId?: number;
  onSuccess?: () => void;
}

export const ProjectForm: React.FC<ProjectFormProps> = ({
  projectId,
  onSuccess,
}) => {
  const navigate = useNavigate();
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [formData, setFormData] = useState<{
    name: string;
    description: string;
    repositoryUrl: string;
    roadmapId: string | null;
  }>({
    name: '',
    description: '',
    repositoryUrl: '',
    roadmapId: null,
  });
  const [errors, setErrors] = useState<Record<string, string>>({});
  const [verifyingConnection, setVerifyingConnection] = useState(false);
  const [connectionStatus, setConnectionStatus] = useState<{
    connected: boolean | null;
    message?: string;
  }>({ connected: null });

  const isEditMode = !!projectId;

  useEffect(() => {
    if (isEditMode) {
      fetchProject();
    }
  }, [projectId]);

  const fetchProject = async () => {
    if (!projectId) return;

    try {
      setLoading(true);
      const project = await apiClient.getProject(projectId);
      setFormData({
        name: project.name,
        description: project.description || '',
        repositoryUrl: project.repositoryUrl || '',
        roadmapId: project.roadmapId,
      });
    } catch (err) {
      console.error('Error fetching project:', err);
      setError('Error al cargar el proyecto');
    } finally {
      setLoading(false);
    }
  };

  const verifyRepositoryConnection = async () => {
    if (!formData.repositoryUrl || !formData.repositoryUrl.trim()) {
      return;
    }

    try {
      setVerifyingConnection(true);
      const result = await apiClient.verifyRepositoryConnection(
        formData.repositoryUrl
      );
      setConnectionStatus({
        connected: result.connected,
        message: result.errorMessage,
      });
    } catch (err) {
      console.error('Error verifying repository connection:', err);
      setConnectionStatus({
        connected: false,
        message: 'Error al verificar la conexión',
      });
    } finally {
      setVerifyingConnection(false);
    }
  };

  const validateForm = (): boolean => {
    const newErrors: Record<string, string> = {};

    // Validate name
    if (!formData.name.trim()) {
      newErrors.name = 'El nombre del proyecto es requerido';
    } else if (formData.name.length > 255) {
      newErrors.name = 'El nombre no puede exceder 255 caracteres';
    }

    // Validate repository URL format if provided
    if (formData.repositoryUrl && formData.repositoryUrl.trim()) {
      try {
        new URL(formData.repositoryUrl);
      } catch {
        newErrors.repositoryUrl = 'La URL del repositorio no es válida';
      }
    }

    // Warn if repository is not connected
    if (formData.repositoryUrl && formData.repositoryUrl.trim() && 
        connectionStatus.connected === false) {
      // Don't block submission, but show warning
      console.warn('Repository connection verification failed');
    }

    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!validateForm()) {
      return;
    }

    try {
      setLoading(true);
      setError(null);

      const request: ProjectRequest = {
        name: formData.name.trim(),
        description: formData.description?.trim() || undefined,
        repositoryUrl: formData.repositoryUrl?.trim() || undefined,
        roadmapId: formData.roadmapId || undefined,
      };

      if (isEditMode && projectId) {
        await apiClient.updateProject(projectId, request);
      } else {
        await apiClient.createProject(request);
      }

      if (onSuccess) {
        onSuccess();
      } else {
        navigate('/projects');
      }
    } catch (err: any) {
      console.error('Error saving project:', err);
      setError(
        err.response?.data?.message ||
          `Error al ${isEditMode ? 'actualizar' : 'crear'} el proyecto`
      );
    } finally {
      setLoading(false);
    }
  };

  const handleChange = (
    e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement>
  ) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
    // Clear error for this field
    if (errors[name]) {
      setErrors((prev) => {
        const newErrors = { ...prev };
        delete newErrors[name];
        return newErrors;
      });
    }
  };

  const handleRoadmapChange = (roadmapId: string | null) => {
    setFormData((prev) => ({ ...prev, roadmapId }));
  };

  if (loading && isEditMode) {
    return (
      <div className="flex items-center justify-center p-8">
        <div className="text-gray-500">Cargando proyecto...</div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50 p-4 md:p-8">
      <div className="mx-auto max-w-2xl">
        <div className="mb-6">
          <h1 className="text-3xl font-bold text-gray-900">
            {isEditMode ? 'Editar Proyecto' : 'Nuevo Proyecto'}
          </h1>
          <p className="mt-2 text-gray-600">
            {isEditMode
              ? 'Modifica la información del proyecto'
              : 'Crea un nuevo proyecto para validación de arquitectura'}
          </p>
        </div>

        {error && (
          <div className="mb-4 rounded-lg border border-red-300 bg-red-50 p-4 text-red-800">
            {error}
          </div>
        )}

        <form onSubmit={handleSubmit} className="space-y-6">
          <div className="rounded-lg border border-gray-200 bg-white p-6 shadow-sm">
            {/* Name */}
            <div className="mb-4">
              <label
                htmlFor="name"
                className="block text-sm font-medium text-gray-700 mb-1"
              >
                Nombre del Proyecto <span className="text-red-500">*</span>
              </label>
              <input
                type="text"
                id="name"
                name="name"
                value={formData.name}
                onChange={handleChange}
                className={`w-full rounded-md border ${
                  errors.name ? 'border-red-300' : 'border-gray-300'
                } px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500`}
                placeholder="Mi Proyecto"
                maxLength={255}
                required
              />
              {errors.name && (
                <p className="mt-1 text-sm text-red-600">{errors.name}</p>
              )}
            </div>

            {/* Description */}
            <div className="mb-4">
              <label
                htmlFor="description"
                className="block text-sm font-medium text-gray-700 mb-1"
              >
                Descripción
              </label>
              <textarea
                id="description"
                name="description"
                value={formData.description}
                onChange={handleChange}
                rows={3}
                className="w-full rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
                placeholder="Descripción del proyecto (opcional)"
              />
            </div>

            {/* Repository URL */}
            <div className="mb-4">
              <label
                htmlFor="repositoryUrl"
                className="block text-sm font-medium text-gray-700 mb-1"
              >
                URL del Repositorio
              </label>
              <div className="mt-1 flex items-center space-x-2">
                <input
                  type="url"
                  id="repositoryUrl"
                  name="repositoryUrl"
                  value={formData.repositoryUrl}
                  onChange={(e) => {
                    handleChange(e);
                    setConnectionStatus({ connected: null });
                  }}
                  onBlur={() => {
                    if (formData.repositoryUrl && formData.repositoryUrl.trim()) {
                      verifyRepositoryConnection();
                    }
                  }}
                  className={`flex-1 rounded-md border ${
                    errors.repositoryUrl
                      ? 'border-red-300'
                      : 'border-gray-300'
                  } px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500`}
                  placeholder="https://github.com/usuario/repositorio"
                />
                {formData.repositoryUrl && formData.repositoryUrl.trim() && (
                  <button
                    type="button"
                    onClick={() => verifyRepositoryConnection()}
                    disabled={verifyingConnection}
                    className="rounded-md border border-gray-300 bg-white px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 disabled:opacity-50"
                    title="Verificar conexión"
                  >
                    {verifyingConnection ? (
                      <svg
                        className="h-4 w-4 animate-spin"
                        fill="none"
                        viewBox="0 0 24 24"
                      >
                        <circle
                          className="opacity-25"
                          cx="12"
                          cy="12"
                          r="10"
                          stroke="currentColor"
                          strokeWidth="4"
                        />
                        <path
                          className="opacity-75"
                          fill="currentColor"
                          d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"
                        />
                      </svg>
                    ) : (
                      '🔍'
                    )}
                  </button>
                )}
              </div>
              {errors.repositoryUrl && (
                <p className="mt-1 text-sm text-red-600">
                  {errors.repositoryUrl}
                </p>
              )}
              {formData.repositoryUrl && formData.repositoryUrl.trim() && (
                <div className="mt-1">
                  {verifyingConnection ? (
                    <p className="text-xs text-gray-500">Verificando conexión...</p>
                  ) : connectionStatus.connected === true ? (
                    <p className="text-xs text-green-600">
                      ✓ Repositorio accesible
                    </p>
                  ) : connectionStatus.connected === false ? (
                    <p className="text-xs text-red-600">
                      ✗ {connectionStatus.message || 'Repositorio no accesible. Verifica la URL y permisos.'}
                    </p>
                  ) : null}
                </div>
              )}
            </div>

            {/* Roadmap Selector */}
            <div className="mb-4">
              <RoadmapSelector
                value={formData.roadmapId}
                onChange={handleRoadmapChange}
                error={errors.roadmapId}
              />
            </div>
          </div>

          {/* Actions */}
          <div className="flex justify-end space-x-3">
            <button
              type="button"
              onClick={() => navigate('/projects')}
              className="rounded-md border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
            >
              Cancelar
            </button>
            <button
              type="submit"
              disabled={loading}
              className="rounded-md bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {loading
                ? isEditMode
                  ? 'Guardando...'
                  : 'Creando...'
                : isEditMode
                ? 'Guardar Cambios'
                : 'Crear Proyecto'}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};
