package io.axiom.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Response DTO for repository branches.
 */
@Schema(description = "Repository branches information")
public final class RepositoryBranchesResponse {

    @Schema(description = "Repository URL", example = "https://github.com/user/repo")
    @JsonProperty("repositoryUrl")
    private String repositoryUrl;

    @Schema(description = "List of branch names", example = "[\"main\", \"develop\", \"feature/new-feature\"]")
    @JsonProperty("branches")
    private List<String> branches;

    @Schema(description = "Default branch name", example = "main")
    @JsonProperty("defaultBranch")
    private String defaultBranch;

    /**
     * Default constructor for JSON deserialization.
     */
    public RepositoryBranchesResponse() {
        // Default constructor
    }

    /**
     * Creates a new RepositoryBranchesResponse.
     *
     * @param repositoryUrl repository URL
     * @param branches list of branch names
     * @param defaultBranch default branch name
     */
    public RepositoryBranchesResponse(
            final String repositoryUrl,
            final List<String> branches,
            final String defaultBranch) {
        this.repositoryUrl = repositoryUrl;
        this.branches = branches;
        this.defaultBranch = defaultBranch;
    }

    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    public void setRepositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
    }

    public List<String> getBranches() {
        return branches;
    }

    public void setBranches(final List<String> branches) {
        this.branches = branches;
    }

    public String getDefaultBranch() {
        return defaultBranch;
    }

    public void setDefaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
    }
}
