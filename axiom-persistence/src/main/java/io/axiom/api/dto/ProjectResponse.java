package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

/**
 * Response DTO for project operations.
 */
@Schema(description = "Project information")
public final class ProjectResponse {

    @Schema(description = "Project ID", example = "1")
    private Long id;

    @Schema(description = "Project name", example = "My Project")
    private String name;

    @Schema(description = "Project description", example = "A sample project")
    private String description;

    @Schema(description = "Repository URL", example = "https://github.com/user/repo")
    private String repositoryUrl;

    @Schema(description = "Roadmap ID", example = "budgetpro-construction")
    private String roadmapId;

    @Schema(description = "Project creation time")
    private LocalDateTime createdAt;

    @Schema(description = "Project last update time")
    private LocalDateTime updatedAt;

    /**
     * Default constructor for JSON deserialization.
     */
    public ProjectResponse() {
        // Default constructor
    }

    /**
     * Creates a new ProjectResponse.
     *
     * @param id project ID
     * @param name project name
     * @param description project description
     * @param repositoryUrl repository URL
     * @param roadmapId roadmap identifier
     * @param createdAt creation time
     * @param updatedAt update time
     */
    public ProjectResponse(
            final Long id,
            final String name,
            final String description,
            final String repositoryUrl,
            final String roadmapId,
            final LocalDateTime createdAt,
            final LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.repositoryUrl = repositoryUrl;
        this.roadmapId = roadmapId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(final LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(final LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
