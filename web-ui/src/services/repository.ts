import { MOCK_REPO_INFO, MOCK_VALIDATION_ITEMS, MOCK_DETECTED_MODULES, mockDelay } from './mocks/data';

const USE_MOCKS = import.meta.env.VITE_USE_MOCKS === 'true';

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

export const repositoryService = {
  async getInfo(path: string): Promise<RepositoryInfo> {
    if (USE_MOCKS) {
      await mockDelay();
      console.log('[MOCK] getInfo', path);
      return { ...MOCK_REPO_INFO, rootPath: path } as RepositoryInfo;
    }
    
    const response = await fetch('/api/repository/info', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ path }),
    });
    
    if (!response.ok) throw new Error('Failed to fetch repository info');
    return response.json();
  },

  async validate(path: string): Promise<{ validationItems: ValidationItem[], detectedModules: DetectedModule[] }> {
    if (USE_MOCKS) {
        await mockDelay();
        console.log('[MOCK] validate', path);
        return {
            validationItems: MOCK_VALIDATION_ITEMS,
            detectedModules: MOCK_DETECTED_MODULES
        };
    }

    const response = await fetch('/api/repository/validate', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ path }),
      });
  
      if (!response.ok) throw new Error('Failed to validate project');
      return response.json();
  },
  
  async selectFolder(): Promise<string> {
      if (USE_MOCKS) {
          await mockDelay();
          console.log('[MOCK] selectFolder');
          return '/home/mock/project';
      }

      const response = await fetch('/api/repository/select-folder', {
        method: 'POST',
      });

      if (!response.ok) throw new Error('Failed to select folder');
      const data = await response.json();
      return data.path;
  }
};
