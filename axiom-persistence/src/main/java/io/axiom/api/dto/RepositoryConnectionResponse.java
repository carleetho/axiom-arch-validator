package io.axiom.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Response DTO for repository connection verification.
 */
@Schema(description = "Repository connection verification result")
public final class RepositoryConnectionResponse {

    @Schema(description = "Repository URL", example = "https://github.com/user/repo")
    @JsonProperty("repositoryUrl")
    private String repositoryUrl;

    @Schema(description = "Connection status", example = "true")
    @JsonProperty("connected")
    private boolean connected;

    @Schema(description = "Error message if connection failed", example = "Repository not found")
    @JsonProperty("errorMessage")
    private String errorMessage;

    /**
     * Default constructor for JSON deserialization.
     */
    public RepositoryConnectionResponse() {
        // Default constructor
    }

    /**
     * Creates a new RepositoryConnectionResponse.
     *
     * @param repositoryUrl repository URL
     * @param connected connection status
     * @param errorMessage error message if connection failed
     */
    public RepositoryConnectionResponse(
            final String repositoryUrl,
            final boolean connected,
            final String errorMessage) {
        this.repositoryUrl = repositoryUrl;
        this.connected = connected;
        this.errorMessage = errorMessage;
    }

    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    public void setRepositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
    }

    public boolean isConnected() {
        return connected;
    }

    public void setConnected(final boolean connected) {
        this.connected = connected;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
