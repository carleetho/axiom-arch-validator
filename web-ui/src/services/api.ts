/**
 * API client service for consuming REST API endpoints.
 */
import axios, { AxiosInstance } from 'axios';
import type {
  ValidationResponse,
  ProjectResponse,
  RoadmapResponse,
  PageResponse,
  ValidationRequest,
  ProjectRequest,
  ViolationResponse,
  ModuleStatusResponse,
  RoadmapDetailResponse,
  RepositoryBranchesResponse,
  RepositoryConnectionResponse,
  DetectedRoadmapResponse,
} from '../types';

// Use environment variable if available, otherwise default to proxy path
const API_BASE_URL = (import.meta as any).env?.VITE_API_BASE_URL || '/api/v1';

class ApiClient {
  private client: AxiosInstance;

  constructor() {
    this.client = axios.create({
      baseURL: API_BASE_URL,
      headers: {
        'Content-Type': 'application/json',
      },
    });

    // Add response interceptor for error handling
    this.client.interceptors.response.use(
      (response) => response,
      (error) => {
        if (error.response) {
          console.error('API Error:', error.response.data);
        } else if (error.request) {
          console.error('Network Error:', error.request);
        } else {
          console.error('Error:', error.message);
        }
        return Promise.reject(error);
      }
    );
  }

  /**
   * Triggers a validation for a project.
   */
  async triggerValidation(
    request: ValidationRequest
  ): Promise<ValidationResponse> {
    const response = await this.client.post<ValidationResponse>(
      '/validations',
      request
    );
    return response.data;
  }

  /**
   * Gets a validation result by ID.
   */
  async getValidationResult(id: number): Promise<ValidationResponse> {
    const response = await this.client.get<ValidationResponse>(
      `/validations/${id}`
    );
    return response.data;
  }

  /**
   * Lists validation runs for a project with pagination.
   */
  async listProjectValidations(
    projectId: number,
    page: number = 0,
    size: number = 10
  ): Promise<PageResponse<ValidationResponse>> {
    const response = await this.client.get<PageResponse<ValidationResponse>>(
      `/projects/${projectId}/validations`,
      {
        params: { page, size },
      }
    );
    return response.data;
  }

  /**
   * Lists all validations with pagination.
   * Aggregates validations from all projects.
   */
  async listValidations(
    page: number = 0,
    size: number = 10
  ): Promise<PageResponse<ValidationResponse>> {
    // Fetch all projects first
    const projects = await this.listProjects(0, 100);
    const allValidations: ValidationResponse[] = [];

    // Fetch validations from each project
    for (const project of projects.content) {
      try {
        const validations = await this.listProjectValidations(project.id, 0, 100);
        allValidations.push(...validations.content);
      } catch (error) {
        // Skip projects without validations
        console.warn(`Failed to fetch validations for project ${project.id}:`, error);
      }
    }

    // Sort by startedAt descending (most recent first)
    allValidations.sort(
      (a, b) =>
        new Date(b.startedAt).getTime() - new Date(a.startedAt).getTime()
    );

    // Manual pagination
    const start = page * size;
    const end = start + size;
    const paginatedContent = allValidations.slice(start, end);

    return {
      content: paginatedContent,
      totalElements: allValidations.length,
      totalPages: Math.ceil(allValidations.length / size),
      page,
      size,
    };
  }

  /**
   * Creates a new project.
   */
  async createProject(request: ProjectRequest): Promise<ProjectResponse> {
    const response = await this.client.post<ProjectResponse>(
      '/projects',
      request
    );
    return response.data;
  }

  /**
   * Gets a project by ID.
   */
  async getProject(id: number): Promise<ProjectResponse> {
    const response = await this.client.get<ProjectResponse>(`/projects/${id}`);
    return response.data;
  }

  /**
   * Updates a project.
   */
  async updateProject(
    id: number,
    request: ProjectRequest
  ): Promise<ProjectResponse> {
    const response = await this.client.put<ProjectResponse>(
      `/projects/${id}`,
      request
    );
    return response.data;
  }

  /**
   * Lists all projects with pagination.
   */
  async listProjects(
    page: number = 0,
    size: number = 10
  ): Promise<PageResponse<ProjectResponse>> {
    const response = await this.client.get<PageResponse<ProjectResponse>>(
      '/projects',
      {
        params: { page, size },
      }
    );
    return response.data;
  }

  /**
   * Lists all available roadmaps.
   */
  async listRoadmaps(
    page: number = 0,
    size: number = 10
  ): Promise<PageResponse<RoadmapResponse>> {
    const response = await this.client.get<PageResponse<RoadmapResponse>>(
      '/roadmaps',
      {
        params: { page, size },
      }
    );
    return response.data;
  }

  /**
   * Gets all violations for a validation run.
   */
  async getViolations(validationRunId: number): Promise<ViolationResponse[]> {
    const response = await this.client.get<ViolationResponse[]>(
      `/validations/${validationRunId}/violations`
    );
    return response.data;
  }

  /**
   * Gets module statuses for a validation run.
   */
  async getModuleStatuses(
    validationRunId: number
  ): Promise<ModuleStatusResponse[]> {
    const response = await this.client.get<ModuleStatusResponse[]>(
      `/validations/${validationRunId}/module-statuses`
    );
    return response.data;
  }

  /**
   * Gets detailed roadmap information including modules.
   */
  async getRoadmapDetails(roadmapId: string): Promise<RoadmapDetailResponse> {
    const response = await this.client.get<RoadmapDetailResponse>(
      `/roadmaps/${roadmapId}`
    );
    return response.data;
  }

  /**
   * Deletes a project by ID.
   */
  async deleteProject(id: number): Promise<void> {
    await this.client.delete(`/projects/${id}`);
  }

  /**
   * Lists branches available in a repository.
   */
  async listRepositoryBranches(
    repositoryUrl: string
  ): Promise<RepositoryBranchesResponse> {
    const response = await this.client.get<RepositoryBranchesResponse>(
      '/projects/repository/branches',
      {
        params: { repositoryUrl },
      }
    );
    return response.data;
  }

  /**
   * Verifies connection to a repository.
   */
  async verifyRepositoryConnection(
    repositoryUrl: string
  ): Promise<RepositoryConnectionResponse> {
    const response = await this.client.get<RepositoryConnectionResponse>(
      '/projects/repository/verify',
      {
        params: { repositoryUrl },
      }
    );
    return response.data;
  }

  /**
   * Detects roadmaps available in a repository.
   */
  async detectRepositoryRoadmaps(
    repositoryUrl: string,
    branch: string = 'main'
  ): Promise<DetectedRoadmapResponse> {
    const response = await this.client.get<DetectedRoadmapResponse>(
      '/projects/repository/roadmaps',
      {
        params: { repositoryUrl, branch },
      }
    );
    return response.data;
  }
}

export const apiClient = new ApiClient();
