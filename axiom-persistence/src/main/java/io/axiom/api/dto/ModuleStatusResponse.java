package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Response DTO for module status information.
 */
@Schema(description = "Module status")
public final class ModuleStatusResponse {

    @Schema(description = "Module status ID", example = "1")
    private Long id;

    @Schema(description = "Validation run ID", example = "1")
    private Long validationRunId;

    @Schema(description = "Module name", example = "domain")
    private String moduleName;

    @Schema(description = "Module status", example = "PASSED")
    private String status;

    @Schema(description = "Violations count", example = "5")
    private Integer violationsCount;

    /**
     * Default constructor for JSON deserialization.
     */
    public ModuleStatusResponse() {
        // Default constructor
    }

    /**
     * Creates a new ModuleStatusResponse.
     *
     * @param id module status ID
     * @param validationRunId validation run ID
     * @param moduleName module name
     * @param status module status
     * @param violationsCount violations count
     */
    public ModuleStatusResponse(
            final Long id,
            final Long validationRunId,
            final String moduleName,
            final String status,
            final Integer violationsCount) {
        this.id = id;
        this.validationRunId = validationRunId;
        this.moduleName = moduleName;
        this.status = status;
        this.violationsCount = violationsCount;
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

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(final String moduleName) {
        this.moduleName = moduleName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public Integer getViolationsCount() {
        return violationsCount;
    }

    public void setViolationsCount(final Integer violationsCount) {
        this.violationsCount = violationsCount;
    }
}
