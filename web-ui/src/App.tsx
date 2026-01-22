/**
 * Main application component with routing.
 */
import React from 'react';
import { BrowserRouter, Routes, Route, Link, useParams } from 'react-router-dom';
import { Dashboard } from './components/Dashboard';
import { ViolationViewer } from './components/ViolationViewer';
import { ProjectList } from './components/ProjectList';
import { ProjectForm } from './components/ProjectForm';
import { ProjectDetail } from './components/ProjectDetail';
import './App.css';

const App: React.FC = () => {
  return (
    <BrowserRouter>
      <div className="min-h-screen bg-gray-50">
        {/* Navigation */}
        <nav className="border-b border-gray-200 bg-white shadow-sm">
          <div className="mx-auto max-w-7xl px-4 sm:px-6 lg:px-8">
            <div className="flex h-16 items-center justify-between">
              <div className="flex items-center">
                <Link to="/" className="text-xl font-bold text-gray-900">
                  AXIOM Validator
                </Link>
              </div>
              <div className="flex space-x-4">
                <Link
                  to="/"
                  className="rounded-md px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-100"
                >
                  Dashboard
                </Link>
                <Link
                  to="/projects"
                  className="rounded-md px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-100"
                >
                  Proyectos
                </Link>
                <Link
                  to="/validations"
                  className="rounded-md px-3 py-2 text-sm font-medium text-gray-700 hover:bg-gray-100"
                >
                  Validaciones
                </Link>
              </div>
            </div>
          </div>
        </nav>

        {/* Main Content */}
        <main>
          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/projects" element={<ProjectList />} />
            <Route path="/projects/new" element={<ProjectForm />} />
            <Route path="/projects/:id" element={<ProjectDetail />} />
            <Route path="/projects/:id/edit" element={<ProjectFormWrapper />} />
            <Route
              path="/validations/:id/violations"
              element={<ViolationViewerWrapper />}
            />
            <Route
              path="/validations"
              element={
                <div className="p-8">
                  <h1 className="text-2xl font-bold">Validaciones</h1>
                  <p className="mt-2 text-gray-600">
                    Lista de validaciones (próximamente)
                  </p>
                </div>
              }
            />
          </Routes>
        </main>
      </div>
    </BrowserRouter>
  );
};

// Wrapper component to extract route params
const ViolationViewerWrapper: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const validationRunId = id ? parseInt(id, 10) : 0;

  if (!id || isNaN(validationRunId)) {
    return (
      <div className="p-8">
        <h1 className="text-2xl font-bold text-red-600">Error</h1>
        <p className="mt-2 text-gray-600">ID de validación inválido</p>
      </div>
    );
  }

  return <ViolationViewer validationRunId={validationRunId} />;
};

// Wrapper component for ProjectForm with route params
const ProjectFormWrapper: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const projectId = id ? parseInt(id, 10) : undefined;

  if (id && isNaN(projectId!)) {
    return (
      <div className="p-8">
        <h1 className="text-2xl font-bold text-red-600">Error</h1>
        <p className="mt-2 text-gray-600">ID de proyecto inválido</p>
      </div>
    );
  }

  return <ProjectForm projectId={projectId} />;
};

export default App;
