import { apiClient } from './apiClient';

export interface RepositoryInfoResponse {
  path: string;
  name: string;
  currentFocus: string | null;
  lastAuditTime: string | null;
}

export interface BitacoraResponse {
    projectRoot: string;
    currentFocus: string | null;
    activeRequirement: string | null;
    lastAction: string | null;
    lastAudit: string | null;
    modules: string[];
    validationStatus: string;
}

export const repositoryService = {
  selectRepository: async (path: string): Promise<RepositoryInfoResponse> => {
    return apiClient.post<RepositoryInfoResponse>('/repository/select', { path });
  },

  getRepositoryInfo: async (): Promise<BitacoraResponse> => {
    return apiClient.get<BitacoraResponse>('/repository/info');
  },
  
  // Kept for UI compatibility/testing if needed, triggers the backend mock folder selection logic
  selectFolder: async (): Promise<{ path: string }> => {
      // This endpoint was kept in controller for backward compatibility/simulated testing of file picker
      return apiClient.post<{ path: string }>('/repository/select-folder');
  }
};
