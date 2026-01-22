package io.axiom.api.controller;

import io.axiom.api.dto.ValidationRequest;
import io.axiom.api.dto.ValidationResponse;
import io.axiom.api.dto.ViolationResponse;
import io.axiom.api.dto.ModuleStatusResponse;
import io.axiom.api.mapper.DtoMapper;
import io.axiom.persistence.entity.Violation;
import io.axiom.persistence.entity.ModuleStatus;
import io.axiom.persistence.repository.ViolationRepository;
import io.axiom.persistence.repository.ModuleStatusRepository;
import io.axiom.application.ValidationService;
import io.axiom.application.dto.ValidationResultDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for validation operations.
 */
@RestController
@RequestMapping("/api/v1/validations")
@Tag(name = "Validations", description = "API for triggering and retrieving validations")
public class ValidationController {

    private final ValidationService validationService;
    private final ViolationRepository violationRepository;
    private final ModuleStatusRepository moduleStatusRepository;

    /**
     * Creates a new ValidationController.
     *
     * @param validationService validation service
     * @param violationRepository violation repository
     * @param moduleStatusRepository module status repository
     */
    public ValidationController(
            final ValidationService validationService,
            final ViolationRepository violationRepository,
            final ModuleStatusRepository moduleStatusRepository) {
        this.validationService = validationService;
        this.violationRepository = violationRepository;
        this.moduleStatusRepository = moduleStatusRepository;
    }

    /**
     * Triggers a validation for a project.
     *
     * @param request validation request
     * @return validation response
     */
    @PostMapping
    @Operation(
            summary = "Trigger a validation",
            description = "Triggers a validation for a project and branch")
    @ApiResponses({
        @ApiResponse(
                responseCode = "201",
                description = "Validation triggered successfully",
                content = @Content(schema = @Schema(implementation = ValidationResponse.class))),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid request"),
        @ApiResponse(
                responseCode = "404",
                description = "Project not found")
    })
    public ResponseEntity<ValidationResponse> triggerValidation(
            @RequestBody final ValidationRequest request) {
        final ValidationResultDto result = validationService.triggerValidation(
                request.getProjectId(),
                request.getBranch());
        final ValidationResponse response = DtoMapper.toValidationResponse(result);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Gets a validation result by ID.
     *
     * @param id validation run ID
     * @return validation response
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get validation result",
            description = "Retrieves a validation result by ID")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Validation result found",
                content = @Content(schema = @Schema(implementation = ValidationResponse.class))),
        @ApiResponse(
                responseCode = "404",
                description = "Validation not found")
    })
    public ResponseEntity<ValidationResponse> getValidationResult(
            @Parameter(description = "Validation run ID", example = "1")
            @PathVariable final Long id) {
        final ValidationResultDto result = validationService.getValidationResult(id);
        final ValidationResponse response = DtoMapper.toValidationResponse(result);
        return ResponseEntity.ok(response);
    }

    /**
     * Lists validation runs for a project.
     * This endpoint is also available via ProjectController for RESTful design.
     *
     * @param projectId project ID
     * @param page page number (0-indexed)
     * @param size page size
     * @return page of validation responses
     */
    @GetMapping("/projects/{projectId}")
    @Operation(
            summary = "List project validations",
            description = "Lists all validation runs for a project with pagination")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Validations retrieved successfully")
    })
    public ResponseEntity<Page<ValidationResponse>> listProjectValidations(
            @Parameter(description = "Project ID", example = "1")
            @PathVariable final Long projectId,
            @Parameter(description = "Page number (0-indexed)", example = "0")
            @RequestParam(defaultValue = "0") final int page,
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") final int size) {
        final Pageable pageable = PageRequest.of(page, size);
        final Page<ValidationResultDto> results = validationService
                .listValidationsByProject(projectId, pageable);
        final Page<ValidationResponse> responses = results.map(DtoMapper::toValidationResponse);
        return ResponseEntity.ok(responses);
    }

    /**
     * Gets all violations for a validation run.
     *
     * @param id validation run ID
     * @return list of violations
     */
    @GetMapping("/{id}/violations")
    @Operation(
            summary = "Get violations for a validation",
            description = "Retrieves all violations for a validation run")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Violations retrieved successfully"),
        @ApiResponse(
                responseCode = "404",
                description = "Validation not found")
    })
    public ResponseEntity<List<ViolationResponse>> getViolations(
            @Parameter(description = "Validation run ID", example = "1")
            @PathVariable final Long id) {
        // Verify validation exists
        validationService.getValidationResult(id);

        final List<Violation> violations = violationRepository
                .findByValidationRunId(id);

        final List<ViolationResponse> responses = violations.stream()
                .map(v -> new ViolationResponse(
                        v.getId(),
                        v.getValidationRun().getId(),
                        v.getRuleName(),
                        v.getModuleName(),
                        v.getMessage(),
                        v.getFilePath(),
                        v.getLineNumber(),
                        v.getSeverity(),
                        v.getBlocking()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Gets all module statuses for a validation run.
     *
     * @param id validation run ID
     * @return list of module statuses
     */
    @GetMapping("/{id}/module-statuses")
    @Operation(
            summary = "Get module statuses for a validation",
            description = "Retrieves all module statuses for a validation run")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Module statuses retrieved successfully"),
        @ApiResponse(
                responseCode = "404",
                description = "Validation not found")
    })
    public ResponseEntity<List<ModuleStatusResponse>> getModuleStatuses(
            @Parameter(description = "Validation run ID", example = "1")
            @PathVariable final Long id) {
        // Verify validation exists
        validationService.getValidationResult(id);

        final List<ModuleStatus> moduleStatuses = moduleStatusRepository
                .findByValidationRunId(id);

        final List<ModuleStatusResponse> responses = moduleStatuses.stream()
                .map(ms -> new ModuleStatusResponse(
                        ms.getId(),
                        ms.getValidationRun().getId(),
                        ms.getModuleName(),
                        ms.getStatus(),
                        ms.getViolationsCount()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }
}
