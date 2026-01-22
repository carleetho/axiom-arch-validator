/**
 * Component for displaying project details and validation history.
 */
import React, { useState, useEffect } from 'react';
import { useParams, useNavigate, Link } from 'react-router-dom';
import { apiClient } from '../services/api';
import type { ProjectResponse, ValidationResponse } from '../types';

export const ProjectDetail: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const projectId = id ? parseInt(id, 10) : null;

  const [project, setProject] = useState<ProjectResponse | null>(null);
  const [validations, setValidations] = useState<ValidationResponse[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [showDeleteConfirm, setShowDeleteConfirm] = useState(false);
  const [deleting, setDeleting] = useState(false);
  const [triggeringValidation, setTriggeringValidation] = useState(false);
  const [validationBranch, setValidationBranch] = useState('main');
  const [availableBranches, setAvailableBranches] = useState<string[]>([]);
  const [loadingBranches, setLoadingBranches] = useState(false);
  const [repositoryConnected, setRepositoryConnected] = useState<boolean | null>(null);
  const [verifyingConnection, setVerifyingConnection] = useState(false);
  const [detectedRoadmaps, setDetectedRoadmaps] = useState<any[]>([]);
  const [loadingRoadmaps, setLoadingRoadmaps] = useState(false);

  useEffect(() => {
    if (projectId) {
      fetchData();
    }
  }, [projectId]);

  useEffect(() => {
    if (project?.repositoryUrl) {
      verifyRepositoryConnection();
      loadBranches();
      detectRoadmaps();
    }
  }, [project?.repositoryUrl, validationBranch]);

  const fetchData = async () => {
    if (!projectId) return;

    try {
      setLoading(true);
      setError(null);

      const [projectData, validationsData] = await Promise.all([
        apiClient.getProject(projectId),
        apiClient.listProjectValidations(projectId, 0, 10),
      ]);

      setProject(projectData);
      setValidations(validationsData.content);
    } catch (err) {
      console.error('Error fetching project data:', err);
      setError('Error al cargar el proyecto');
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async () => {
    if (!projectId) return;

    try {
      setDeleting(true);
      await apiClient.deleteProject(projectId);
      navigate('/projects');
    } catch (err) {
      console.error('Error deleting project:', err);
      alert('Error al eliminar el proyecto');
    } finally {
      setDeleting(false);
      setShowDeleteConfirm(false);
    }
  };

  const verifyRepositoryConnection = async () => {
    if (!project?.repositoryUrl) return;

    try {
      setVerifyingConnection(true);
      const result = await apiClient.verifyRepositoryConnection(
        project.repositoryUrl
      );
      setRepositoryConnected(result.connected);
    } catch (err) {
      console.error('Error verifying repository connection:', err);
      setRepositoryConnected(false);
    } finally {
      setVerifyingConnection(false);
    }
  };

  const loadBranches = async () => {
    if (!project?.repositoryUrl) return;

    try {
      setLoadingBranches(true);
      const result = await apiClient.listRepositoryBranches(
        project.repositoryUrl
      );
      setAvailableBranches(result.branches);
      if (result.defaultBranch && !validationBranch) {
        setValidationBranch(result.defaultBranch);
      }
    } catch (err) {
      console.error('Error loading branches:', err);
      // Fallback to manual input
      setAvailableBranches([]);
    } finally {
      setLoadingBranches(false);
    }
  };

  const detectRoadmaps = async () => {
    if (!project?.repositoryUrl) return;

    try {
      setLoadingRoadmaps(true);
      const result = await apiClient.detectRepositoryRoadmaps(
        project.repositoryUrl,
        validationBranch || 'main'
      );
      setDetectedRoadmaps(result.roadmaps);
    } catch (err) {
      console.error('Error detecting roadmaps:', err);
      setDetectedRoadmaps([]);
    } finally {
      setLoadingRoadmaps(false);
    }
  };

  const handleTriggerValidation = async () => {
    if (!projectId || !project) return;

    if (!project.repositoryUrl) {
      alert('El proyecto no tiene una URL de repositorio configurada');
      return;
    }

    try {
      setTriggeringValidation(true);
      setError(null);

      const validation = await apiClient.triggerValidation({
        projectId: projectId,
        branch: validationBranch || 'main',
      });

      // Refresh data to show new validation
      await fetchData();

      // Navigate to validation details
      navigate(`/validations/${validation.validationId}/violations`);
    } catch (err: any) {
      console.error('Error triggering validation:', err);
      const errorMessage =
        err.response?.data?.message ||
        err.message ||
        'Error al ejecutar la validación. Verifica que el repositorio sea accesible.';
      setError(errorMessage);
      alert(errorMessage);
    } finally {
      setTriggeringValidation(false);
    }
  };

  if (loading) {
    return (
      <div className="flex h-64 items-center justify-center">
        <div className="text-gray-500">Cargando proyecto...</div>
      </div>
    );
  }

  if (error || !project) {
    return (
      <div className="min-h-screen bg-gray-50 p-4 md:p-8">
        <div className="mx-auto max-w-4xl">
          <div className="rounded-lg border border-red-300 bg-red-50 p-4 text-red-800">
            {error || 'Proyecto no encontrado'}
          </div>
          <Link
            to="/projects"
            className="mt-4 inline-block text-blue-600 hover:text-blue-800"
          >
            ← Volver a proyectos
          </Link>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50 p-4 md:p-8">
      <div className="mx-auto max-w-4xl">
        {/* Header */}
        <div className="mb-6 flex items-center justify-between">
          <div>
            <Link
              to="/projects"
              className="mb-2 inline-block text-sm text-blue-600 hover:text-blue-800"
            >
              ← Volver a proyectos
            </Link>
            <h1 className="text-3xl font-bold text-gray-900">{project.name}</h1>
            {project.description && (
              <p className="mt-2 text-gray-600">{project.description}</p>
            )}
          </div>
          <div className="flex space-x-2">
            {project.repositoryUrl && (
              <button
                onClick={handleTriggerValidation}
                disabled={triggeringValidation}
                className="rounded-md bg-green-600 px-4 py-2 text-sm font-medium text-white hover:bg-green-700 disabled:opacity-50 disabled:cursor-not-allowed"
              >
                {triggeringValidation ? 'Ejecutando...' : '▶ Ejecutar Validación'}
              </button>
            )}
            <Link
              to={`/projects/${project.id}/edit`}
              className="rounded-md border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
            >
              Editar
            </Link>
            <button
              onClick={() => setShowDeleteConfirm(true)}
              className="rounded-md border border-red-300 bg-white px-4 py-2 text-sm font-medium text-red-700 hover:bg-red-50"
            >
              Eliminar
            </button>
          </div>
        </div>

        {/* Trigger Validation Section */}
        {project.repositoryUrl && (
          <div className="mb-6 rounded-lg border border-blue-200 bg-blue-50 p-6 shadow-sm">
            <h2 className="mb-4 text-xl font-semibold text-gray-900">
              Ejecutar Validación
            </h2>
            <p className="mb-4 text-sm text-gray-600">
              Ejecuta una validación del repositorio. El sistema clonará el
              repositorio, analizará el código y generará un reporte de
              violaciones.
            </p>
            <div className="flex items-center space-x-4">
              <div className="flex-1">
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Rama del Repositorio
                </label>
                {loadingBranches ? (
                  <div className="flex items-center space-x-2">
                    <svg
                      className="h-4 w-4 animate-spin text-gray-500"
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
                    <span className="text-sm text-gray-500">
                      Cargando ramas...
                    </span>
                  </div>
                ) : availableBranches.length > 0 ? (
                  <select
                    value={validationBranch}
                    onChange={(e) => setValidationBranch(e.target.value)}
                    className="w-full rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
                  >
                    {availableBranches.map((branch) => (
                      <option key={branch} value={branch}>
                        {branch}
                      </option>
                    ))}
                  </select>
                ) : (
                  <input
                    type="text"
                    value={validationBranch}
                    onChange={(e) => setValidationBranch(e.target.value)}
                    placeholder="main"
                    className="w-full rounded-md border border-gray-300 px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500"
                  />
                )}
              </div>
              <div className="flex items-end">
                <button
                  onClick={handleTriggerValidation}
                  disabled={triggeringValidation || !project.repositoryUrl}
                  className="rounded-md bg-green-600 px-6 py-2 text-sm font-medium text-white hover:bg-green-700 disabled:opacity-50 disabled:cursor-not-allowed"
                >
                  {triggeringValidation ? (
                    <span className="flex items-center">
                      <svg
                        className="mr-2 h-4 w-4 animate-spin"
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
                      Ejecutando...
                    </span>
                  ) : (
                    '▶ Ejecutar Validación'
                  )}
                </button>
              </div>
            </div>
            {triggeringValidation && (
              <div className="mt-4 text-sm text-gray-600">
                <p>
                  ⏳ Clonando repositorio y analizando código. Esto puede tomar
                  varios minutos...
                </p>
              </div>
            )}
          </div>
        )}

        {/* Detected Roadmaps Section */}
        {project.repositoryUrl && (
          <div className="mb-6 rounded-lg border border-purple-200 bg-purple-50 p-6 shadow-sm">
            <h2 className="mb-4 text-xl font-semibold text-gray-900">
              Roadmaps Detectados en el Repositorio
            </h2>
            {loadingRoadmaps ? (
              <div className="flex items-center space-x-2 text-sm text-gray-600">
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
                <span>Buscando roadmaps en el repositorio...</span>
              </div>
            ) : detectedRoadmaps.length > 0 ? (
              <div className="space-y-3">
                <p className="text-sm text-gray-600">
                  Se encontraron {detectedRoadmaps.length} roadmap(s) en el repositorio:
                </p>
                {detectedRoadmaps.map((roadmap) => (
                  <div
                    key={roadmap.id}
                    className="rounded-md border border-purple-200 bg-white p-4"
                  >
                    <div className="flex items-start justify-between">
                      <div className="flex-1">
                        <h3 className="font-semibold text-gray-900">
                          {roadmap.name}
                        </h3>
                        <p className="mt-1 text-sm text-gray-600">
                          {roadmap.description || 'Sin descripción'}
                        </p>
                        <div className="mt-2 flex items-center space-x-4 text-xs text-gray-500">
                          <span>ID: {roadmap.id}</span>
                          <span>Versión: {roadmap.version}</span>
                          <span>{roadmap.moduleCount} módulos</span>
                          <span>📁 {roadmap.filePath}</span>
                        </div>
                      </div>
                      <div className="ml-4 flex flex-col items-end space-y-1">
                        <span className="inline-flex items-center rounded-full bg-green-100 px-2 py-1 text-xs font-medium text-green-800">
                          ✓ Detectado
                        </span>
                        {roadmap.generatedFromDocs && (
                          <span className="inline-flex items-center rounded-full bg-purple-100 px-2 py-1 text-xs font-medium text-purple-800">
                            📄 Desde Docs
                          </span>
                        )}
                        {roadmap.suggested && (
                          <span className="inline-flex items-center rounded-full bg-yellow-100 px-2 py-1 text-xs font-medium text-yellow-800">
                            💡 Sugerido
                          </span>
                        )}
                      </div>
                    </div>
                  </div>
                ))}
                <p className="mt-3 text-xs text-gray-500">
                  💡 Si no hay roadmap configurado en el proyecto, se usará
                  automáticamente el primero detectado al ejecutar la validación.
                </p>
              </div>
            ) : (
              <div className="text-sm text-gray-600">
                <p>No se encontraron roadmaps en el repositorio.</p>
                <p className="mt-2 text-xs text-gray-500">
                  Los roadmaps deben estar en ubicaciones como:
                  <code className="ml-1 rounded bg-gray-100 px-1">
                    .axiom/roadmap.json
                  </code>
                  ,
                  <code className="ml-1 rounded bg-gray-100 px-1">
                    roadmap.json
                  </code>
                  , o
                  <code className="ml-1 rounded bg-gray-100 px-1">
                    docs/roadmap.json
                  </code>
                </p>
              </div>
            )}
          </div>
        )}

        {/* Project Information */}
        <div className="mb-6 rounded-lg border border-gray-200 bg-white p-6 shadow-sm">
          <h2 className="mb-4 text-xl font-semibold text-gray-900">
            Información del Proyecto
          </h2>
          <dl className="grid grid-cols-1 gap-4 sm:grid-cols-2">
            <div>
              <dt className="text-sm font-medium text-gray-500">ID</dt>
              <dd className="mt-1 text-sm text-gray-900">{project.id}</dd>
            </div>
            <div>
              <dt className="text-sm font-medium text-gray-500">Roadmap</dt>
              <dd className="mt-1 text-sm text-gray-900">
                {project.roadmapId || 'No asignado'}
              </dd>
            </div>
            <div>
              <dt className="text-sm font-medium text-gray-500">
                URL del Repositorio
              </dt>
              <dd className="mt-1 text-sm text-gray-900">
                {project.repositoryUrl ? (
                  <div className="flex items-center space-x-2">
                    <a
                      href={project.repositoryUrl}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="text-blue-600 hover:text-blue-800"
                    >
                      {project.repositoryUrl}
                    </a>
                    {verifyingConnection ? (
                      <span className="inline-flex items-center rounded-full bg-gray-100 px-2 py-1 text-xs font-medium text-gray-600">
                        <svg
                          className="mr-1 h-3 w-3 animate-spin"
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
                        Verificando...
                      </span>
                    ) : repositoryConnected === true ? (
                      <span className="inline-flex items-center rounded-full bg-green-100 px-2 py-1 text-xs font-medium text-green-800">
                        ✓ Conectado
                      </span>
                    ) : repositoryConnected === false ? (
                      <span className="inline-flex items-center rounded-full bg-red-100 px-2 py-1 text-xs font-medium text-red-800">
                        ✗ No conectado
                      </span>
                    ) : null}
                    <button
                      onClick={verifyRepositoryConnection}
                      disabled={verifyingConnection}
                      className="ml-2 text-xs text-blue-600 hover:text-blue-800 disabled:opacity-50"
                      title="Verificar conexión"
                    >
                      🔄
                    </button>
                  </div>
                ) : (
                  <div>
                    <span className="text-gray-500">No configurado</span>
                    <p className="mt-1 text-xs text-gray-400">
                      Agrega una URL de repositorio para ejecutar validaciones
                    </p>
                  </div>
                )}
              </dd>
            </div>
            <div>
              <dt className="text-sm font-medium text-gray-500">Creado</dt>
              <dd className="mt-1 text-sm text-gray-900">
                {new Date(project.createdAt).toLocaleString()}
              </dd>
            </div>
            <div>
              <dt className="text-sm font-medium text-gray-500">Actualizado</dt>
              <dd className="mt-1 text-sm text-gray-900">
                {new Date(project.updatedAt).toLocaleString()}
              </dd>
            </div>
          </dl>
        </div>

        {/* Validation History */}
        <div className="rounded-lg border border-gray-200 bg-white p-6 shadow-sm">
          <div className="mb-4 flex items-center justify-between">
            <h2 className="text-xl font-semibold text-gray-900">
              Historial de Validaciones
            </h2>
            <Link
              to={`/validations?projectId=${project.id}`}
              className="text-sm text-blue-600 hover:text-blue-800"
            >
              Ver todas →
            </Link>
          </div>

          {validations.length === 0 ? (
            <p className="text-gray-500">
              No hay validaciones para este proyecto aún.
            </p>
          ) : (
            <div className="overflow-x-auto">
              <table className="min-w-full divide-y divide-gray-200">
                <thead className="bg-gray-50">
                  <tr>
                    <th className="px-4 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                      ID
                    </th>
                    <th className="px-4 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                      Estado
                    </th>
                    <th className="px-4 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                      Violaciones
                    </th>
                    <th className="px-4 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                      Fecha
                    </th>
                    <th className="px-4 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500">
                      Acciones
                    </th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-200 bg-white">
                  {validations.map((validation) => (
                    <tr key={validation.validationId}>
                      <td className="whitespace-nowrap px-4 py-3 text-sm text-gray-900">
                        #{validation.validationId}
                      </td>
                      <td className="whitespace-nowrap px-4 py-3 text-sm">
                        <span
                          className={`inline-flex rounded-full px-2 py-1 text-xs font-semibold ${
                            validation.status === 'COMPLETED'
                              ? 'bg-green-100 text-green-800'
                              : validation.status === 'FAILED'
                              ? 'bg-red-100 text-red-800'
                              : validation.status === 'RUNNING'
                              ? 'bg-yellow-100 text-yellow-800'
                              : 'bg-gray-100 text-gray-800'
                          }`}
                        >
                          {validation.status}
                        </span>
                      </td>
                      <td className="whitespace-nowrap px-4 py-3 text-sm text-gray-900">
                        {validation.totalViolations} total
                        {validation.blockingViolations > 0 && (
                          <span className="ml-1 text-red-600">
                            ({validation.blockingViolations} bloqueantes)
                          </span>
                        )}
                      </td>
                      <td className="whitespace-nowrap px-4 py-3 text-sm text-gray-500">
                        {new Date(validation.startedAt).toLocaleString()}
                      </td>
                      <td className="whitespace-nowrap px-4 py-3 text-sm">
                        <Link
                          to={`/validations/${validation.validationId}/violations`}
                          className="text-blue-600 hover:text-blue-800"
                        >
                          Ver detalles
                        </Link>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>

        {/* Delete Confirmation Dialog */}
        {showDeleteConfirm && (
          <div className="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50">
            <div className="rounded-lg border border-gray-200 bg-white p-6 shadow-lg">
              <h3 className="mb-4 text-lg font-semibold text-gray-900">
                Confirmar Eliminación
              </h3>
              <p className="mb-6 text-sm text-gray-600">
                ¿Estás seguro de que deseas eliminar el proyecto "{project.name}"?
                Esta acción no se puede deshacer.
              </p>
              <div className="flex justify-end space-x-3">
                <button
                  onClick={() => setShowDeleteConfirm(false)}
                  className="rounded-md border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
                  disabled={deleting}
                >
                  Cancelar
                </button>
                <button
                  onClick={handleDelete}
                  disabled={deleting}
                  className="rounded-md bg-red-600 px-4 py-2 text-sm font-medium text-white hover:bg-red-700 disabled:opacity-50"
                >
                  {deleting ? 'Eliminando...' : 'Eliminar'}
                </button>
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
};
