package io.axiom.api.controller;

import io.axiom.api.dto.PageResponse;
import io.axiom.api.dto.ProjectRequest;
import io.axiom.api.dto.ProjectResponse;
import io.axiom.api.dto.ValidationResponse;
import io.axiom.api.dto.RepositoryBranchesResponse;
import io.axiom.api.dto.RepositoryConnectionResponse;
import io.axiom.api.dto.DetectedRoadmapResponse;
import io.axiom.api.mapper.DtoMapper;
import io.axiom.application.ProjectService;
import io.axiom.application.ValidationService;
import io.axiom.application.dto.ProjectDto;
import io.axiom.application.dto.ValidationResultDto;
import io.axiom.persistence.entity.Project;
import io.axiom.persistence.repository.ProjectRepository;
import io.axiom.repoconnector.RepositoryConnector;
import io.axiom.repoconnector.RepositoryException;
import io.axiom.domainloader.RepositoryRoadmapDetector;
import io.axiom.core.Roadmap;

import java.nio.file.Path;
import java.util.stream.Collectors;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for project operations.
 */
@RestController
@RequestMapping("/api/v1/projects")
@Tag(name = "Projects", description = "API for managing projects")
public class ProjectController {

    private final ProjectService projectService;
    private final ValidationService validationService;
    private final ProjectRepository projectRepository;
    private final RepositoryConnector repositoryConnector;

    /**
     * Creates a new ProjectController.
     *
     * @param projectService project service
     * @param validationService validation service
     * @param projectRepository project repository
     * @param repositoryConnector repository connector
     */
    public ProjectController(
            final ProjectService projectService,
            final ValidationService validationService,
            final ProjectRepository projectRepository,
            final RepositoryConnector repositoryConnector) {
        this.projectService = projectService;
        this.validationService = validationService;
        this.projectRepository = projectRepository;
        this.repositoryConnector = repositoryConnector;
    }

    /**
     * Creates a new project.
     *
     * @param request project request
     * @return created project response
     */
    @PostMapping
    @Operation(
            summary = "Create a new project",
            description = "Creates a new project with the provided information")
    @ApiResponses({
        @ApiResponse(
                responseCode = "201",
                description = "Project created successfully",
                content = @Content(schema = @Schema(implementation = ProjectResponse.class))),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid request")
    })
    public ResponseEntity<ProjectResponse> createProject(
            @Valid @RequestBody final ProjectRequest request) {
        final ProjectDto dto = DtoMapper.toProjectDto(request);
        final ProjectDto created = projectService.createProject(dto);
        final Project project = projectRepository.findById(created.getId())
                .orElseThrow();
        final ProjectResponse response = DtoMapper.toProjectResponse(created, project);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Updates an existing project.
     *
     * @param id project ID
     * @param request project request
     * @return updated project response
     */
    @PutMapping("/{id}")
    @Operation(
            summary = "Update a project",
            description = "Updates an existing project with the provided information")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Project updated successfully",
                content = @Content(schema = @Schema(implementation = ProjectResponse.class))),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid request"),
        @ApiResponse(
                responseCode = "404",
                description = "Project not found")
    })
    public ResponseEntity<ProjectResponse> updateProject(
            @Parameter(description = "Project ID", example = "1")
            @PathVariable final Long id,
            @Valid @RequestBody final ProjectRequest request) {
        final ProjectDto dto = DtoMapper.toProjectDto(request);
        final ProjectDto updated = projectService.updateProject(id, dto);
        final Project project = projectRepository.findById(updated.getId())
                .orElseThrow();
        final ProjectResponse response = DtoMapper.toProjectResponse(updated, project);
        return ResponseEntity.ok(response);
    }

    /**
     * Gets a project by ID.
     *
     * @param id project ID
     * @return project response
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get a project",
            description = "Retrieves a project by ID")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Project found",
                content = @Content(schema = @Schema(implementation = ProjectResponse.class))),
        @ApiResponse(
                responseCode = "404",
                description = "Project not found")
    })
    public ResponseEntity<ProjectResponse> getProject(
            @Parameter(description = "Project ID", example = "1")
            @PathVariable final Long id) {
        final ProjectDto dto = projectService.getProject(id);
        final Project project = projectRepository.findById(id)
                .orElseThrow();
        final ProjectResponse response = DtoMapper.toProjectResponse(dto, project);
        return ResponseEntity.ok(response);
    }

    /**
     * Lists all projects.
     *
     * @param page page number (0-indexed)
     * @param size page size
     * @return page of project responses
     */
    @GetMapping
    @Operation(
            summary = "List all projects",
            description = "Lists all projects with pagination")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Projects retrieved successfully")
    })
    public ResponseEntity<PageResponse<ProjectResponse>> listProjects(
            @Parameter(description = "Page number (0-indexed)", example = "0")
            @RequestParam(defaultValue = "0") final int page,
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") final int size) {
        final Pageable pageable = PageRequest.of(page, size);
        final Page<ProjectDto> dtos = projectService.listProjects(pageable);
        
        // Convert to ProjectResponse with timestamps
        final Page<ProjectResponse> responses = dtos.map(dto -> {
            final Project project = projectRepository.findById(dto.getId())
                    .orElseThrow();
            return DtoMapper.toProjectResponse(dto, project);
        });
        
        final PageResponse<ProjectResponse> pageResponse = new PageResponse<>(
                responses.getContent(),
                responses.getTotalElements(),
                responses.getTotalPages(),
                responses.getNumber(),
                responses.getSize());
        
        return ResponseEntity.ok(pageResponse);
    }

    /**
     * Lists validation runs for a project.
     *
     * @param id project ID
     * @param page page number (0-indexed)
     * @param size page size
     * @return page of validation responses
     */
    @GetMapping("/{id}/validations")
    @Operation(
            summary = "List project validations",
            description = "Lists all validation runs for a project with pagination")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Validations retrieved successfully"),
        @ApiResponse(
                responseCode = "404",
                description = "Project not found")
    })
    public ResponseEntity<PageResponse<ValidationResponse>> listProjectValidations(
            @Parameter(description = "Project ID", example = "1")
            @PathVariable final Long id,
            @Parameter(description = "Page number (0-indexed)", example = "0")
            @RequestParam(defaultValue = "0") final int page,
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") final int size) {
        // Verify project exists
        projectService.getProject(id);
        
        final org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(page, size);
        final org.springframework.data.domain.Page<ValidationResultDto> results =
                validationService.listValidationsByProject(id, pageable);
        
        final java.util.List<ValidationResponse> responses = results.getContent().stream()
                .map(DtoMapper::toValidationResponse)
                .collect(java.util.stream.Collectors.toList());
        
        final PageResponse<ValidationResponse> pageResponse = new PageResponse<>(
                responses,
                results.getTotalElements(),
                results.getTotalPages(),
                results.getNumber(),
                results.getSize());
        
        return ResponseEntity.ok(pageResponse);
    }

    /**
     * Deletes a project by ID.
     *
     * @param id project ID
     * @return no content response
     */
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a project",
            description = "Deletes a project by ID")
    @ApiResponses({
        @ApiResponse(
                responseCode = "204",
                description = "Project deleted successfully"),
        @ApiResponse(
                responseCode = "404",
                description = "Project not found")
    })
    public ResponseEntity<Void> deleteProject(
            @Parameter(description = "Project ID", example = "1")
            @PathVariable final Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Lists branches available in a repository.
     *
     * @param repositoryUrl repository URL
     * @return repository branches response
     */
    @GetMapping("/repository/branches")
    @Operation(
            summary = "List repository branches",
            description = "Lists all branches available in a Git repository")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Branches retrieved successfully"),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid repository URL"),
        @ApiResponse(
                responseCode = "404",
                description = "Repository not found or not accessible")
    })
    public ResponseEntity<RepositoryBranchesResponse> listRepositoryBranches(
            @Parameter(description = "Repository URL", example = "https://github.com/user/repo")
            @RequestParam final String repositoryUrl) {
        try {
            final java.util.List<String> branches =
                    repositoryConnector.listBranches(repositoryUrl);
            
            // Determine default branch (usually "main" or "master")
            final String defaultBranch = branches.stream()
                    .filter(b -> b.equals("main") || b.equals("master"))
                    .findFirst()
                    .orElse(branches.isEmpty() ? "main" : branches.get(0));

            final RepositoryBranchesResponse response =
                    new RepositoryBranchesResponse(
                            repositoryUrl, branches, defaultBranch);
            return ResponseEntity.ok(response);
        } catch (final RepositoryException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new RepositoryBranchesResponse(
                            repositoryUrl, java.util.Collections.emptyList(), "main"));
        }
    }

    /**
     * Verifies connection to a repository.
     *
     * @param repositoryUrl repository URL
     * @return repository connection response
     */
    @GetMapping("/repository/verify")
    @Operation(
            summary = "Verify repository connection",
            description = "Verifies that a repository URL is accessible and valid")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Connection verification completed")
    })
    public ResponseEntity<RepositoryConnectionResponse> verifyRepositoryConnection(
            @Parameter(description = "Repository URL", example = "https://github.com/user/repo")
            @RequestParam final String repositoryUrl) {
        final boolean connected = repositoryConnector.verifyConnection(repositoryUrl);
        final String errorMessage = connected
                ? null
                : "Repository is not accessible. Verify the URL and permissions.";

        final RepositoryConnectionResponse response =
                new RepositoryConnectionResponse(repositoryUrl, connected, errorMessage);
        return ResponseEntity.ok(response);
    }

    /**
     * Detects roadmaps available in a repository.
     *
     * @param repositoryUrl repository URL
     * @param branch branch to check (optional, defaults to main)
     * @return detected roadmaps response
     */
    @GetMapping("/repository/roadmaps")
    @Operation(
            summary = "Detect roadmaps in repository",
            description = "Detects roadmaps available in a Git repository by searching for roadmap files")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Roadmaps detected successfully"),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid repository URL or branch"),
        @ApiResponse(
                responseCode = "404",
                description = "Repository not found or not accessible")
    })
    public ResponseEntity<DetectedRoadmapResponse> detectRepositoryRoadmaps(
            @Parameter(description = "Repository URL", example = "https://github.com/user/repo")
            @RequestParam final String repositoryUrl,
            @Parameter(description = "Branch to check", example = "main")
            @RequestParam(required = false, defaultValue = "main") final String branch) {
        try {
            // Clone repository to temporary workspace
            final Path workspace = repositoryConnector.fetchAndAnalyze(repositoryUrl, branch);
            
            try {
                // Detect roadmaps
                final RepositoryRoadmapDetector detector = new RepositoryRoadmapDetector();
                final var detectedRoadmaps = detector.detectRoadmaps(workspace);

                // Convert to DTO
                final List<DetectedRoadmapResponse.DetectedRoadmapInfo> roadmapInfos =
                        detectedRoadmaps.stream()
                                .map(dr -> {
                                    final Roadmap roadmap = dr.getRoadmap();
                                    final String relativePath = dr.getRelativePath();
                                    // Check if generated from docs (contains .md extension)
                                    final boolean fromDocs = relativePath.toLowerCase().endsWith(".md") ||
                                                             relativePath.toLowerCase().contains("architecture");
                                    // Check if suggested from code structure
                                    final boolean suggested = relativePath.equals("code-structure-analysis");
                                    return new DetectedRoadmapResponse.DetectedRoadmapInfo(
                                            roadmap.getId(),
                                            roadmap.getName(),
                                            roadmap.getVersion(),
                                            roadmap.getDescription(),
                                            relativePath,
                                            roadmap.getModules().size(),
                                            fromDocs,
                                            suggested
                                    );
                                })
                                .collect(Collectors.toList());

                final DetectedRoadmapResponse response =
                        new DetectedRoadmapResponse(repositoryUrl, roadmapInfos);
                return ResponseEntity.ok(response);
            } finally {
                // Cleanup workspace
                repositoryConnector.cleanup(workspace);
            }
        } catch (final RepositoryException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new DetectedRoadmapResponse(repositoryUrl, java.util.Collections.emptyList()));
        }
    }
}
