package io.axiom.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Response DTO for detailed roadmap information including modules.
 */
@Schema(description = "Detailed roadmap information with modules")
public final class RoadmapDetailResponse {

    @Schema(description = "Roadmap ID", example = "budgetpro-construction")
    private String id;

    @Schema(description = "Roadmap name", example = "BudgetPro Construction Roadmap")
    private String name;

    @Schema(description = "Roadmap version", example = "1.0.0")
    private String version;

    @Schema(description = "Roadmap description")
    private String description;

    @Schema(description = "List of modules")
    private List<ModuleInfo> modules;

    /**
     * Default constructor for JSON deserialization.
     */
    public RoadmapDetailResponse() {
        // Default constructor
    }

    /**
     * Creates a new RoadmapDetailResponse.
     *
     * @param id roadmap ID
     * @param name roadmap name
     * @param version roadmap version
     * @param description roadmap description
     * @param modules list of modules
     */
    public RoadmapDetailResponse(
            final String id,
            final String name,
            final String version,
            final String description,
            final List<ModuleInfo> modules) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.description = description;
        this.modules = modules;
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

    public List<ModuleInfo> getModules() {
        return modules;
    }

    public void setModules(final List<ModuleInfo> modules) {
        this.modules = modules;
    }

    /**
     * Module information.
     */
    @Schema(description = "Module information")
    public static final class ModuleInfo {

        @Schema(description = "Module name", example = "domain")
        @JsonProperty("name")
        private String name;

        @Schema(description = "Module path pattern", example = "src/main/java/com/example/domain/**")
        @JsonProperty("path")
        private String path;

        @Schema(description = "Module description")
        @JsonProperty("description")
        private String description;

        /**
         * Default constructor for JSON deserialization.
         */
        public ModuleInfo() {
            // Default constructor
        }

        /**
         * Creates a new ModuleInfo.
         *
         * @param name module name
         * @param path module path
         * @param description module description
         */
        public ModuleInfo(final String name, final String path, final String description) {
            this.name = name;
            this.path = path;
            this.description = description;
        }

        public String getName() {
            return name;
        }

        public void setName(final String name) {
            this.name = name;
        }

        public String getPath() {
            return path;
        }

        public void setPath(final String path) {
            this.path = path;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(final String description) {
            this.description = description;
        }
    }
}
