import { useState, useEffect, useCallback } from 'react';
import { repositoryService, RepositoryInfo, ValidationItem, DetectedModule } from '../services/repository';

export type { RepositoryInfo, ValidationItem, DetectedModule };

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
      const data = await repositoryService.getInfo(path);
      setRepoInfo(data);
    } catch (error) {
      console.error('Error fetching repository info:', error);
    }
  }, []);

  // Función para validar la estructura del proyecto
  const validateProjectStructure = useCallback(async (path: string) => {
    try {
      const data = await repositoryService.validate(path);
      setValidationItems(data.validationItems || []);
      setDetectedModules(data.detectedModules || []);
    } catch (error) {
      console.error('Error validating project structure:', error);
    }
  }, []);

  // Función para seleccionar carpeta local
  const selectLocalFolder = useCallback(async () => {
    try {
      const selectedPath = await repositoryService.selectFolder();
      setLocalPath(selectedPath);
      await fetchRepositoryInfo(selectedPath);
      await validateProjectStructure(selectedPath);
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
