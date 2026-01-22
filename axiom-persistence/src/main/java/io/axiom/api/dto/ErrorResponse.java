package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

/**
 * Error response DTO for API errors.
 */
@Schema(description = "Error response")
public final class ErrorResponse {

    @Schema(description = "Error message", example = "Resource not found")
    private String message;

    @Schema(description = "Error code", example = "NOT_FOUND")
    private String errorCode;

    @Schema(description = "Timestamp when error occurred")
    private LocalDateTime timestamp;

    @Schema(description = "Request path", example = "/api/v1/validations/123")
    private String path;

    /**
     * Default constructor for JSON deserialization.
     */
    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Creates a new ErrorResponse.
     *
     * @param message error message
     * @param errorCode error code
     * @param path request path
     */
    public ErrorResponse(final String message, final String errorCode, final String path) {
        this.message = message;
        this.errorCode = errorCode;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(final String errorCode) {
        this.errorCode = errorCode;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(final LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(final String path) {
        this.path = path;
    }
}
