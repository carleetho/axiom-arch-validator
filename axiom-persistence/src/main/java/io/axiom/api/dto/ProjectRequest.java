package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO for creating or updating a project.
 */
@Schema(description = "Request to create or update a project")
public final class ProjectRequest {

    @Schema(description = "Project name", example = "My Project", required = true)
    @NotBlank(message = "Project name is required")
    private String name;

    @Schema(description = "Project description", example = "A sample project")
    private String description;

    @Schema(description = "Repository URL", example = "https://github.com/user/repo")
    private String repositoryUrl;

    @Schema(description = "Roadmap ID", example = "budgetpro-construction")
    private String roadmapId;

    /**
     * Default constructor for JSON deserialization.
     */
    public ProjectRequest() {
        // Default constructor
    }

    /**
     * Creates a new ProjectRequest.
     *
     * @param name project name
     * @param description project description
     * @param repositoryUrl repository URL
     * @param roadmapId roadmap identifier
     */
    public ProjectRequest(
            final String name,
            final String description,
            final String repositoryUrl,
            final String roadmapId) {
        this.name = name;
        this.description = description;
        this.repositoryUrl = repositoryUrl;
        this.roadmapId = roadmapId;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    public void setRepositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
    }

    public String getRoadmapId() {
        return roadmapId;
    }

    public void setRoadmapId(final String roadmapId) {
        this.roadmapId = roadmapId;
    }
}
