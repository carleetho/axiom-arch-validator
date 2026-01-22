package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Response DTO for violation information.
 */
@Schema(description = "Validation violation")
public final class ViolationResponse {

    @Schema(description = "Violation ID", example = "1")
    private Long id;

    @Schema(description = "Validation run ID", example = "1")
    private Long validationRunId;

    @Schema(description = "Rule name", example = "entity_exists")
    private String ruleName;

    @Schema(description = "Module name", example = "domain")
    private String moduleName;

    @Schema(description = "Violation message")
    private String message;

    @Schema(description = "File path", example = "src/main/java/com/example/Entity.java")
    private String filePath;

    @Schema(description = "Line number", example = "42")
    private Integer lineNumber;

    @Schema(description = "Severity level", example = "CRITICAL")
    private String severity;

    @Schema(description = "Whether violation is blocking", example = "true")
    private Boolean blocking;

    /**
     * Default constructor for JSON deserialization.
     */
    public ViolationResponse() {
        // Default constructor
    }

    /**
     * Creates a new ViolationResponse.
     *
     * @param id violation ID
     * @param validationRunId validation run ID
     * @param ruleName rule name
     * @param moduleName module name
     * @param message violation message
     * @param filePath file path
     * @param lineNumber line number
     * @param severity severity level
     * @param blocking whether blocking
     */
    public ViolationResponse(
            final Long id,
            final Long validationRunId,
            final String ruleName,
            final String moduleName,
            final String message,
            final String filePath,
            final Integer lineNumber,
            final String severity,
            final Boolean blocking) {
        this.id = id;
        this.validationRunId = validationRunId;
        this.ruleName = ruleName;
        this.moduleName = moduleName;
        this.message = message;
        this.filePath = filePath;
        this.lineNumber = lineNumber;
        this.severity = severity;
        this.blocking = blocking;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Long getValidationRunId() {
        return validationRunId;
    }

    public void setValidationRunId(final Long validationRunId) {
        this.validationRunId = validationRunId;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(final String ruleName) {
        this.ruleName = ruleName;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(final String moduleName) {
        this.moduleName = moduleName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(final String filePath) {
        this.filePath = filePath;
    }

    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(final Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(final String severity) {
        this.severity = severity;
    }

    public Boolean getBlocking() {
        return blocking;
    }

    public void setBlocking(final Boolean blocking) {
        this.blocking = blocking;
    }
}
