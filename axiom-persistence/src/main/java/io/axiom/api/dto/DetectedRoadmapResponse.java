package io.axiom.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Response DTO for detected roadmaps in a repository.
 */
@Schema(description = "Detected roadmaps in repository")
public final class DetectedRoadmapResponse {

    @Schema(description = "Repository URL", example = "https://github.com/user/repo")
    @JsonProperty("repositoryUrl")
    private String repositoryUrl;

    @Schema(description = "List of detected roadmaps")
    @JsonProperty("roadmaps")
    private List<DetectedRoadmapInfo> roadmaps;

    /**
     * Default constructor for JSON deserialization.
     */
    public DetectedRoadmapResponse() {
        // Default constructor
    }

    /**
     * Creates a new DetectedRoadmapResponse.
     *
     * @param repositoryUrl repository URL
     * @param roadmaps list of detected roadmaps
     */
    public DetectedRoadmapResponse(
            final String repositoryUrl,
            final List<DetectedRoadmapInfo> roadmaps) {
        this.repositoryUrl = repositoryUrl;
        this.roadmaps = roadmaps;
    }

    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    public void setRepositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
    }

    public List<DetectedRoadmapInfo> getRoadmaps() {
        return roadmaps;
    }

    public void setRoadmaps(final List<DetectedRoadmapInfo> roadmaps) {
        this.roadmaps = roadmaps;
    }

    /**
     * Information about a detected roadmap.
     */
    @Schema(description = "Detected roadmap information")
    public static final class DetectedRoadmapInfo {

        @Schema(description = "Roadmap ID", example = "budgetpro-construction")
        @JsonProperty("id")
        private String id;

        @Schema(description = "Roadmap name", example = "BudgetPro Construction Roadmap")
        @JsonProperty("name")
        private String name;

        @Schema(description = "Roadmap version", example = "1.0.0")
        @JsonProperty("version")
        private String version;

        @Schema(description = "Roadmap description")
        @JsonProperty("description")
        private String description;

        @Schema(description = "Path to roadmap file in repository", example = ".axiom/roadmap.json")
        @JsonProperty("filePath")
        private String filePath;

        @Schema(description = "Number of modules in roadmap", example = "4")
        @JsonProperty("moduleCount")
        private int moduleCount;

        @Schema(description = "Whether roadmap was generated from architecture documentation", example = "false")
        @JsonProperty("generatedFromDocs")
        private boolean generatedFromDocs;

        @Schema(description = "Whether roadmap was suggested from code structure analysis", example = "false")
        @JsonProperty("suggested")
        private boolean suggested;

        /**
         * Default constructor for JSON deserialization.
         */
        public DetectedRoadmapInfo() {
            // Default constructor
        }

        /**
         * Creates a new DetectedRoadmapInfo.
         *
         * @param id roadmap ID
         * @param name roadmap name
         * @param version roadmap version
         * @param description roadmap description
         * @param filePath path to roadmap file
         * @param moduleCount number of modules
         * @param generatedFromDocs whether generated from docs
         * @param suggested whether suggested from code structure
         */
        public DetectedRoadmapInfo(
                final String id,
                final String name,
                final String version,
                final String description,
                final String filePath,
                final int moduleCount,
                final boolean generatedFromDocs,
                final boolean suggested) {
            this.id = id;
            this.name = name;
            this.version = version;
            this.description = description;
            this.filePath = filePath;
            this.moduleCount = moduleCount;
            this.generatedFromDocs = generatedFromDocs;
            this.suggested = suggested;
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

        public String getFilePath() {
            return filePath;
        }

        public void setFilePath(final String filePath) {
            this.filePath = filePath;
        }

        public int getModuleCount() {
            return moduleCount;
        }

        public void setModuleCount(final int moduleCount) {
            this.moduleCount = moduleCount;
        }

        public boolean isGeneratedFromDocs() {
            return generatedFromDocs;
        }

        public void setGeneratedFromDocs(final boolean generatedFromDocs) {
            this.generatedFromDocs = generatedFromDocs;
        }

        public boolean isSuggested() {
            return suggested;
        }

        public void setSuggested(final boolean suggested) {
            this.suggested = suggested;
        }
    }
}
