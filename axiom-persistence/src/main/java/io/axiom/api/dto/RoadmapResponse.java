package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Response DTO for roadmap information.
 */
@Schema(description = "Roadmap information")
public final class RoadmapResponse {

    @Schema(description = "Roadmap ID", example = "budgetpro-construction")
    private String id;

    @Schema(description = "Roadmap name", example = "BudgetPro Construction Roadmap")
    private String name;

    @Schema(description = "Roadmap version", example = "1.0.0")
    private String version;

    @Schema(description = "Roadmap description")
    private String description;

    /**
     * Default constructor for JSON deserialization.
     */
    public RoadmapResponse() {
        // Default constructor
    }

    /**
     * Creates a new RoadmapResponse.
     *
     * @param id roadmap ID
     * @param name roadmap name
     * @param version roadmap version
     * @param description roadmap description
     */
    public RoadmapResponse(
            final String id,
            final String name,
            final String version,
            final String description) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(final String version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }
}
