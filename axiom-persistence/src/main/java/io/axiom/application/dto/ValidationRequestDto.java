package io.axiom.application.dto;

import java.util.Objects;

/**
 * DTO for validation request.
 */
public final class ValidationRequestDto {

    private final Long projectId;
    private final String branch;

    /**
     * Creates a new ValidationRequestDto.
     *
     * @param projectId project ID
     * @param branch branch name
     */
    public ValidationRequestDto(final Long projectId, final String branch) {
        this.projectId = Objects.requireNonNull(
                projectId, "Project ID cannot be null");
        this.branch = branch;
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
     * Gets the branch name.
     *
     * @return branch name, may be null
     */
    public String getBranch() {
        return branch;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final ValidationRequestDto that = (ValidationRequestDto) obj;
        return Objects.equals(projectId, that.projectId)
                && Objects.equals(branch, that.branch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectId, branch);
    }
}
