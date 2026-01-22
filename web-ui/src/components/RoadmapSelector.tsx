/**
 * Component for selecting a roadmap for a project.
 */
import React, { useState, useEffect } from 'react';
import { apiClient } from '../services/api';
import type { RoadmapResponse } from '../types';

interface RoadmapSelectorProps {
  value: string | null;
  onChange: (roadmapId: string | null) => void;
  error?: string;
}

export const RoadmapSelector: React.FC<RoadmapSelectorProps> = ({
  value,
  onChange,
  error,
}) => {
  const [roadmaps, setRoadmaps] = useState<RoadmapResponse[]>([]);
  const [loading, setLoading] = useState(true);
  const [errorMessage, setErrorMessage] = useState<string | null>(null);

  useEffect(() => {
    fetchRoadmaps();
  }, []);

  const fetchRoadmaps = async () => {
    try {
      setLoading(true);
      setErrorMessage(null);
      // Fetch all roadmaps (using a large page size)
      const response = await apiClient.listRoadmaps(0, 100);
      setRoadmaps(response.content);
    } catch (err) {
      console.error('Error fetching roadmaps:', err);
      setErrorMessage('Error al cargar los roadmaps');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <label className="block text-sm font-medium text-gray-700 mb-1">
        Roadmap
      </label>
      {loading ? (
        <div className="text-sm text-gray-500">Cargando roadmaps...</div>
      ) : errorMessage ? (
        <div className="text-sm text-red-600">{errorMessage}</div>
      ) : (
        <select
          value={value || ''}
          onChange={(e) => onChange(e.target.value || null)}
          className={`w-full rounded-md border ${
            error ? 'border-red-300' : 'border-gray-300'
          } px-3 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500`}
        >
          <option value="">Seleccionar roadmap (opcional)</option>
          {roadmaps.map((roadmap) => (
            <option key={roadmap.id} value={roadmap.id}>
              {roadmap.name} ({roadmap.version})
            </option>
          ))}
        </select>
      )}
      {error && <p className="mt-1 text-sm text-red-600">{error}</p>}
    </div>
  );
};
