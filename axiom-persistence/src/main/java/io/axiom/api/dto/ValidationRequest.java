package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request DTO for triggering a validation.
 */
@Schema(description = "Request to trigger a validation")
public final class ValidationRequest {

    @Schema(description = "Project ID", example = "1", required = true)
    private Long projectId;

    @Schema(description = "Repository branch to validate", example = "main")
    private String branch;

    /**
     * Default constructor for JSON deserialization.
     */
    public ValidationRequest() {
        // Default constructor
    }

    /**
     * Creates a new ValidationRequest.
     *
     * @param projectId project ID
     * @param branch branch name
     */
    public ValidationRequest(final Long projectId, final String branch) {
        this.projectId = projectId;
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
     * Sets the project ID.
     *
     * @param projectId project ID
     */
    public void setProjectId(final Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the branch name.
     *
     * @return branch name
     */
    public String getBranch() {
        return branch;
    }

    /**
     * Sets the branch name.
     *
     * @param branch branch name
     */
    public void setBranch(final String branch) {
        this.branch = branch;
    }
}
