package io.axiom.api.mapper;

import io.axiom.api.dto.ProjectResponse;
import io.axiom.api.dto.ValidationResponse;
import io.axiom.application.dto.ProjectDto;
import io.axiom.application.dto.ValidationResultDto;
import io.axiom.persistence.entity.Project;

/**
 * Mapper for converting between service DTOs and API DTOs.
 */
public final class DtoMapper {

    private DtoMapper() {
        // Utility class
    }

    /**
     * Converts ValidationResultDto to ValidationResponse.
     *
     * @param dto service DTO
     * @return API response DTO
     */
    public static ValidationResponse toValidationResponse(
            final ValidationResultDto dto) {
        return new ValidationResponse(
                dto.getValidationId(),
                dto.getProjectId(),
                dto.getStatus(),
                dto.getTotalViolations(),
                dto.getBlockingViolations(),
                dto.getStartedAt(),
                dto.getCompletedAt(),
                dto.getRepositoryBranch(),
                dto.getRepositoryCommit());
    }

    /**
     * Converts ProjectDto to ProjectResponse.
     *
     * @param dto service DTO
     * @param project project entity (for timestamps)
     * @return API response DTO
     */
    public static ProjectResponse toProjectResponse(
            final ProjectDto dto,
            final Project project) {
        return new ProjectResponse(
                dto.getId(),
                dto.getName(),
                dto.getDescription(),
                dto.getRepositoryUrl(),
                dto.getRoadmapId(),
                project.getCreatedAt(),
                project.getUpdatedAt());
    }

    /**
     * Converts ProjectRequest to ProjectDto.
     *
     * @param request API request DTO
     * @return service DTO
     */
    public static ProjectDto toProjectDto(
            final io.axiom.api.dto.ProjectRequest request) {
        return new ProjectDto(
                null, // ID will be set by service
                request.getName(),
                request.getDescription(),
                request.getRepositoryUrl(),
                request.getRoadmapId());
    }
}
