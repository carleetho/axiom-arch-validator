import { apiClient } from './apiClient';

export interface AuditReport {
    timestamp: string;
    module: string;
    summary: {
        status: string;
        scope: string;
        violationCount: number;
        [key: string]: any;
    };
    domainDiscovery: string[];
    structuralIssues: string[];
    // Add other fields as needed
}

export const auditService = {
  executeAudit: async (scope?: string): Promise<AuditReport> => {
    const query = scope ? `?scope=${encodeURIComponent(scope)}` : '';
    return apiClient.post<AuditReport>(`/audit/execute${query}`);
  }
};
