package io.axiom.application.dto;

import java.util.Objects;

/**
 * DTO for project operations.
 */
public final class ProjectDto {

    private final Long id;
    private final String name;
    private final String description;
    private final String repositoryUrl;
    private final String roadmapId;

    /**
     * Creates a new ProjectDto.
     *
     * @param id project ID (may be null for new projects)
     * @param name project name
     * @param description project description
     * @param repositoryUrl repository URL
     * @param roadmapId roadmap identifier
     */
    public ProjectDto(
            final Long id,
            final String name,
            final String description,
            final String repositoryUrl,
            final String roadmapId) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.description = description;
        this.repositoryUrl = repositoryUrl;
        this.roadmapId = roadmapId;
    }

    /**
     * Gets the project ID.
     *
     * @return project ID, may be null
     */
    public Long getId() {
        return id;
    }

    /**
     * Gets the project name.
     *
     * @return project name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the project description.
     *
     * @return project description, may be null
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the repository URL.
     *
     * @return repository URL, may be null
     */
    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    /**
     * Gets the roadmap identifier.
     *
     * @return roadmap identifier, may be null
     */
    public String getRoadmapId() {
        return roadmapId;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final ProjectDto that = (ProjectDto) obj;
        return Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(description, that.description)
                && Objects.equals(repositoryUrl, that.repositoryUrl)
                && Objects.equals(roadmapId, that.roadmapId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, repositoryUrl, roadmapId);
    }
}
