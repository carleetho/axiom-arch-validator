import { useState, useEffect, useCallback } from 'react';

export interface RepositoryInfo {
  rootPath: string | null;
  remoteOrigin: string | null;
  branch: string | null;
  commit: string | null;
  dirtyState: 'CLEAN' | 'DIRTY' | 'UNKNOWN';
  lastSyncTimestamp: string | null;
  detectedProject: string | null;
  isConnected: boolean;
}

export interface ValidationItem {
  name: string;
  expected: string;
  detected: string;
  isValid: boolean;
}

export interface DetectedModule {
  name: string;
}

const useRepository = () => {
  const [repoInfo, setRepoInfo] = useState<RepositoryInfo>({
    rootPath: null,
    remoteOrigin: null,
    branch: null,
    commit: null,
    dirtyState: 'UNKNOWN',
    lastSyncTimestamp: null,
    detectedProject: null,
    isConnected: false,
  });

  const [validationItems, setValidationItems] = useState<ValidationItem[]>([]);
  const [detectedModules, setDetectedModules] = useState<DetectedModule[]>([]);
  const [localPath, setLocalPath] = useState<string>('');

  // Función para obtener información del repositorio Git
  const fetchRepositoryInfo = useCallback(async (path: string) => {
    try {
      const response = await fetch('/api/repository/info', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ path }),
      });

      if (response.ok) {
        const data = await response.json();
        setRepoInfo({
          rootPath: data.rootPath || path,
          remoteOrigin: data.remoteOrigin || null,
          branch: data.branch || null,
          commit: data.commit || null,
          dirtyState: data.dirtyState || 'UNKNOWN',
          lastSyncTimestamp: data.lastSyncTimestamp || new Date().toLocaleString(),
          detectedProject: data.detectedProject || null,
          isConnected: true,
        });
      }
    } catch (error) {
      console.error('Error fetching repository info:', error);
    }
  }, []);

  // Función para validar la estructura del proyecto
  const validateProjectStructure = useCallback(async (path: string) => {
    try {
      const response = await fetch('/api/repository/validate', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ path }),
      });

      if (response.ok) {
        const data = await response.json();
        setValidationItems(data.validationItems || []);
        setDetectedModules(data.detectedModules || []);
      }
    } catch (error) {
      console.error('Error validating project structure:', error);
    }
  }, []);

  // Función para seleccionar carpeta local
  const selectLocalFolder = useCallback(async () => {
    try {
      // En un entorno real, esto abriría un diálogo de selección de carpeta
      // Por ahora, usamos una API para obtener la ruta seleccionada
      const response = await fetch('/api/repository/select-folder', {
        method: 'POST',
      });

      if (response.ok) {
        const data = await response.json();
        const selectedPath = data.path;
        setLocalPath(selectedPath);
        await fetchRepositoryInfo(selectedPath);
        await validateProjectStructure(selectedPath);
      }
    } catch (error) {
      console.error('Error selecting folder:', error);
    }
  }, [fetchRepositoryInfo, validateProjectStructure]);

  // Función para limpiar la conexión
  const clearConnection = useCallback(() => {
    setRepoInfo({
      rootPath: null,
      remoteOrigin: null,
      branch: null,
      commit: null,
      dirtyState: 'UNKNOWN',
      lastSyncTimestamp: null,
      detectedProject: null,
      isConnected: false,
    });
    setValidationItems([]);
    setDetectedModules([]);
    setLocalPath('');
  }, []);

  // Cargar información inicial si hay una ruta guardada
  useEffect(() => {
    const savedPath = localStorage.getItem('axiom-repo-path');
    if (savedPath) {
      setLocalPath(savedPath);
      fetchRepositoryInfo(savedPath);
      validateProjectStructure(savedPath);
    }
  }, [fetchRepositoryInfo, validateProjectStructure]);

  return {
    repoInfo,
    validationItems,
    detectedModules,
    localPath,
    selectLocalFolder,
    clearConnection,
    refreshInfo: () => {
      if (localPath) {
        fetchRepositoryInfo(localPath);
        validateProjectStructure(localPath);
      }
    },
  };
};

export default useRepository;
