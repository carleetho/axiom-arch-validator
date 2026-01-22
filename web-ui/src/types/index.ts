/**
 * Type definitions for API responses and entities.
 */

export interface ValidationResponse {
  validationId: number;
  projectId: number;
  status: string;
  totalViolations: number;
  blockingViolations: number;
  startedAt: string;
  completedAt: string | null;
  repositoryBranch: string | null;
  repositoryCommit: string | null;
  roadmapId?: string;
}

export interface ProjectResponse {
  id: number;
  name: string;
  description: string | null;
  repositoryUrl: string | null;
  roadmapId: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface RoadmapResponse {
  id: string;
  name: string;
  version: string;
  description: string | null;
}

export interface PageResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  page: number;
  size: number;
}

export interface ValidationRequest {
  projectId: number;
  branch?: string;
}

export interface ProjectRequest {
  name: string;
  description?: string;
  repositoryUrl?: string;
  roadmapId?: string;
}

export interface ErrorResponse {
  message: string;
  errorCode: string;
  timestamp: string;
  path: string;
}

export interface ViolationResponse {
  id: number;
  validationRunId: number;
  ruleName: string;
  moduleName: string;
  message: string;
  filePath: string | null;
  lineNumber: number | null;
  severity: string;
  blocking: boolean;
}

export type ViolationSeverity = 'CRITICAL' | 'WARNING' | 'INFO';
export type ViolationType = 'STATE' | 'DATA' | 'TEMPORAL' | 'BUSINESS_LOGIC' | 'ALL';
export type SortField = 'severity' | 'timestamp' | 'module' | 'rule';
export type SortDirection = 'asc' | 'desc';

export interface ModuleStatusResponse {
  id: number;
  validationRunId: number;
  moduleName: string;
  status: string;
  violationsCount: number;
}

export interface RoadmapDetailResponse {
  id: string;
  name: string;
  version: string;
  description: string | null;
  modules: ModuleInfo[];
}

export interface ModuleInfo {
  name: string;
  path: string;
  description: string | null;
}

export interface GraphNode {
  id: string;
  type: string;
  position: { x: number; y: number };
  data: {
    label: string;
    moduleName: string;
    status: string;
    violationsCount: number;
    description?: string;
  };
}

export interface GraphEdge {
  id: string;
  source: string;
  target: string;
  type?: string;
  style?: { stroke?: string; strokeWidth?: number };
  animated?: boolean;
}

export interface RepositoryBranchesResponse {
  repositoryUrl: string;
  branches: string[];
  defaultBranch: string;
}

export interface RepositoryConnectionResponse {
  repositoryUrl: string;
  connected: boolean;
  errorMessage?: string;
}

export interface DetectedRoadmapInfo {
  id: string;
  name: string;
  version: string;
  description?: string;
  filePath: string;
  moduleCount: number;
  generatedFromDocs?: boolean;
  suggested?: boolean;
}

export interface DetectedRoadmapResponse {
  repositoryUrl: string;
  roadmaps: DetectedRoadmapInfo[];
}
