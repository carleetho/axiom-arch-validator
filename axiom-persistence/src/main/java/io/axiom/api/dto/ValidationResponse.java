package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

/**
 * Response DTO for validation result.
 */
@Schema(description = "Validation result")
public final class ValidationResponse {

    @Schema(description = "Validation run ID", example = "1")
    private Long validationId;

    @Schema(description = "Project ID", example = "1")
    private Long projectId;

    @Schema(description = "Validation status", example = "COMPLETED")
    private String status;

    @Schema(description = "Total violations found", example = "5")
    private Integer totalViolations;

    @Schema(description = "Blocking violations count", example = "2")
    private Integer blockingViolations;

    @Schema(description = "Validation start time")
    private LocalDateTime startedAt;

    @Schema(description = "Validation completion time")
    private LocalDateTime completedAt;

    @Schema(description = "Repository branch validated", example = "main")
    private String repositoryBranch;

    @Schema(description = "Repository commit hash", example = "abc123")
    private String repositoryCommit;

    /**
     * Default constructor for JSON deserialization.
     */
    public ValidationResponse() {
        // Default constructor
    }

    /**
     * Creates a new ValidationResponse.
     *
     * @param validationId validation run ID
     * @param projectId project ID
     * @param status validation status
     * @param totalViolations total violations count
     * @param blockingViolations blocking violations count
     * @param startedAt start time
     * @param completedAt completion time
     * @param repositoryBranch repository branch
     * @param repositoryCommit repository commit
     */
    public ValidationResponse(
            final Long validationId,
            final Long projectId,
            final String status,
            final Integer totalViolations,
            final Integer blockingViolations,
            final LocalDateTime startedAt,
            final LocalDateTime completedAt,
            final String repositoryBranch,
            final String repositoryCommit) {
        this.validationId = validationId;
        this.projectId = projectId;
        this.status = status;
        this.totalViolations = totalViolations;
        this.blockingViolations = blockingViolations;
        this.startedAt = startedAt;
        this.completedAt = completedAt;
        this.repositoryBranch = repositoryBranch;
        this.repositoryCommit = repositoryCommit;
    }

    public Long getValidationId() {
        return validationId;
    }

    public void setValidationId(final Long validationId) {
        this.validationId = validationId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(final Long projectId) {
        this.projectId = projectId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public Integer getTotalViolations() {
        return totalViolations;
    }

    public void setTotalViolations(final Integer totalViolations) {
        this.totalViolations = totalViolations;
    }

    public Integer getBlockingViolations() {
        return blockingViolations;
    }

    public void setBlockingViolations(final Integer blockingViolations) {
        this.blockingViolations = blockingViolations;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(final LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(final LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public String getRepositoryBranch() {
        return repositoryBranch;
    }

    public void setRepositoryBranch(final String repositoryBranch) {
        this.repositoryBranch = repositoryBranch;
    }

    public String getRepositoryCommit() {
        return repositoryCommit;
    }

    public void setRepositoryCommit(final String repositoryCommit) {
        this.repositoryCommit = repositoryCommit;
    }
}
