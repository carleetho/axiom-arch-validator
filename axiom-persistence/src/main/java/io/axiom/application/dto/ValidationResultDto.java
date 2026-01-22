package io.axiom.application.dto;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * DTO for validation result.
 */
public final class ValidationResultDto {

    private final Long validationId;
    private final Long projectId;
    private final String status;
    private final Integer totalViolations;
    private final Integer blockingViolations;
    private final LocalDateTime startedAt;
    private final LocalDateTime completedAt;
    private final String repositoryBranch;
    private final String repositoryCommit;

    /**
     * Creates a new ValidationResultDto.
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
    public ValidationResultDto(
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
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.totalViolations = Objects.requireNonNull(
                totalViolations, "Total violations cannot be null");
        this.blockingViolations = Objects.requireNonNull(
                blockingViolations, "Blocking violations cannot be null");
        this.startedAt = Objects.requireNonNull(
                startedAt, "Started at cannot be null");
        this.completedAt = completedAt;
        this.repositoryBranch = repositoryBranch;
        this.repositoryCommit = repositoryCommit;
    }

    /**
     * Gets the validation run ID.
     *
     * @return validation run ID
     */
    public Long getValidationId() {
        return validationId;
    }

    /**
     * Gets the project ID.
     *
     * @return project ID
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Gets the validation status.
     *
     * @return validation status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Gets the total violations count.
     *
     * @return total violations count
     */
    public Integer getTotalViolations() {
        return totalViolations;
    }

    /**
     * Gets the blocking violations count.
     *
     * @return blocking violations count
     */
    public Integer getBlockingViolations() {
        return blockingViolations;
    }

    /**
     * Gets the start time.
     *
     * @return start time
     */
    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    /**
     * Gets the completion time.
     *
     * @return completion time, may be null
     */
    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    /**
     * Gets the repository branch.
     *
     * @return repository branch, may be null
     */
    public String getRepositoryBranch() {
        return repositoryBranch;
    }

    /**
     * Gets the repository commit.
     *
     * @return repository commit, may be null
     */
    public String getRepositoryCommit() {
        return repositoryCommit;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final ValidationResultDto that = (ValidationResultDto) obj;
        return Objects.equals(validationId, that.validationId)
                && Objects.equals(projectId, that.projectId)
                && Objects.equals(status, that.status)
                && Objects.equals(totalViolations, that.totalViolations)
                && Objects.equals(blockingViolations, that.blockingViolations)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(repositoryBranch, that.repositoryBranch)
                && Objects.equals(repositoryCommit, that.repositoryCommit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(validationId, projectId, status, totalViolations,
                blockingViolations, startedAt, completedAt, repositoryBranch,
                repositoryCommit);
    }
}
