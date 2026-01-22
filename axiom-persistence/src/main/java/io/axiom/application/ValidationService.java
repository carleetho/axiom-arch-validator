package io.axiom.application;

import io.axiom.application.dto.ValidationResultDto;
import io.axiom.application.exception.ProjectNotFoundException;
import io.axiom.application.exception.RoadmapNotFoundException;
import io.axiom.application.exception.ValidationException;
import io.axiom.application.util.RoadmapConverter;
import io.axiom.core.AnalysisConfig;
import io.axiom.core.AnalysisConfigFactory;
import io.axiom.core.AnalysisException;
import io.axiom.core.CodeAnalyzer;
import io.axiom.core.CodebaseAnalysis;
import io.axiom.core.Roadmap;
import io.axiom.core.ValidationEngine;
import io.axiom.core.Violation;
import io.axiom.core.analyzer.JavaSpringAnalyzer;
import io.axiom.persistence.entity.ModuleStatus;
import io.axiom.persistence.entity.Project;
import io.axiom.persistence.entity.ValidationRun;
import io.axiom.persistence.repository.ModuleStatusRepository;
import io.axiom.persistence.repository.ProjectRepository;
import io.axiom.persistence.repository.RoadmapRepository;
import io.axiom.persistence.repository.ValidationRunRepository;
import io.axiom.persistence.repository.ViolationRepository;
import io.axiom.repoconnector.RepositoryConnector;
import io.axiom.repoconnector.RepositoryException;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service for orchestrating validation operations.
 * Coordinates repository connector, validation engine, and persistence layers.
 */
@Service
public class ValidationService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidationService.class);

    private final RepositoryConnector repositoryConnector;
    private final ValidationEngine validationEngine;
    private final CodeAnalyzer codeAnalyzer;
    private final ProjectRepository projectRepository;
    private final RoadmapRepository roadmapRepository;
    private final ValidationRunRepository validationRunRepository;
    private final ViolationRepository violationRepository;
    private final ModuleStatusRepository moduleStatusRepository;

    /**
     * Creates a new ValidationService.
     *
     * @param repositoryConnector repository connector
     * @param validationEngine validation engine
     * @param codeAnalyzer code analyzer
     * @param projectRepository project repository
     * @param roadmapRepository roadmap repository
     * @param validationRunRepository validation run repository
     * @param violationRepository violation repository
     * @param moduleStatusRepository module status repository
     */
    public ValidationService(
            final RepositoryConnector repositoryConnector,
            final ValidationEngine validationEngine,
            final CodeAnalyzer codeAnalyzer,
            final ProjectRepository projectRepository,
            final RoadmapRepository roadmapRepository,
            final ValidationRunRepository validationRunRepository,
            final ViolationRepository violationRepository,
            final ModuleStatusRepository moduleStatusRepository) {
        this.repositoryConnector = repositoryConnector;
        this.validationEngine = validationEngine;
        this.codeAnalyzer = codeAnalyzer;
        this.projectRepository = projectRepository;
        this.roadmapRepository = roadmapRepository;
        this.validationRunRepository = validationRunRepository;
        this.violationRepository = violationRepository;
        this.moduleStatusRepository = moduleStatusRepository;
    }

    /**
     * Triggers a validation for a project and branch.
     *
     * @param projectId project ID
     * @param branch branch name (may be null for default branch)
     * @return validation result DTO
     * @throws ProjectNotFoundException if project not found
     * @throws RoadmapNotFoundException if roadmap not found
     * @throws ValidationException if validation fails
     */
    @Transactional
    public ValidationResultDto triggerValidation(
            final Long projectId,
            final String branch) {
        LOGGER.info("Triggering validation for project {} on branch {}",
                projectId, branch);

        // Fetch project
        final Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Project not found: " + projectId));

        if (project.getRepositoryUrl() == null) {
            throw new ValidationException(
                    "Project does not have a repository URL configured");
        }

        // Fetch repository first
        Path workspacePath = null;
        try {
            workspacePath = repositoryConnector.fetchAndAnalyze(
                    project.getRepositoryUrl(), branch);
            LOGGER.debug("Repository fetched to: {}", workspacePath);

            // Load roadmap - try auto-detection if not configured
            Roadmap roadmap;
            if (project.getRoadmapId() != null && !project.getRoadmapId().isEmpty()) {
                roadmap = loadRoadmap(project.getRoadmapId());
            } else {
                // Auto-detect roadmap from repository
                LOGGER.info("No roadmap configured for project {}, attempting auto-detection", projectId);
                roadmap = detectRoadmapFromRepository(workspacePath);
            }

            // Analyze codebase
            final AnalysisConfig analysisConfig =
                    AnalysisConfigFactory.createDefaultJavaSpringConfig();
            final CodebaseAnalysis analysis = codeAnalyzer.analyze(
                    workspacePath, analysisConfig);
            LOGGER.debug("Codebase analyzed: {} entities, {} services",
                    analysis.getEntities().size(),
                    analysis.getServices().size());

            // Validate
            final List<Violation> violations = validationEngine.validate(
                    roadmap, analysis);
            LOGGER.info("Validation completed: {} violations found",
                    violations.size());

            // Persist results
            final ValidationRun validationRun = persistValidationResults(
                    project, roadmap, violations, branch, null);

            return toValidationResultDto(validationRun);

        } catch (final RepositoryException e) {
            LOGGER.error("Failed to fetch repository", e);
            throw new ValidationException(
                    "Failed to fetch repository: " + e.getMessage(), e);
        } catch (final AnalysisException e) {
            LOGGER.error("Failed to analyze codebase", e);
            throw new ValidationException(
                    "Failed to analyze codebase: " + e.getMessage(), e);
        } finally {
            // Cleanup workspace
            if (workspacePath != null) {
                try {
                    repositoryConnector.cleanup(workspacePath);
                } catch (final RepositoryException e) {
                    LOGGER.warn("Failed to cleanup workspace", e);
                }
            }
        }
    }

    /**
     * Gets a validation result by ID.
     *
     * @param validationId validation run ID
     * @return validation result DTO
     * @throws ValidationException if validation not found
     */
    @Transactional(readOnly = true)
    public ValidationResultDto getValidationResult(final Long validationId) {
        final ValidationRun validationRun = validationRunRepository
                .findById(validationId)
                .orElseThrow(() -> new ValidationException(
                        "Validation run not found: " + validationId));

        return toValidationResultDto(validationRun);
    }

    /**
     * Lists validation runs for a project.
     *
     * @param projectId project ID
     * @param pageable pagination information
     * @return page of validation results
     */
    @Transactional(readOnly = true)
    public Page<ValidationResultDto> listValidationsByProject(
            final Long projectId,
            final Pageable pageable) {
        final List<ValidationRun> runs = validationRunRepository
                .findByProjectId(projectId);

        // Manual pagination (Spring Data doesn't support Pageable
        // for custom queries easily)
        final int start = (int) pageable.getOffset();
        final int end = Math.min(start + pageable.getPageSize(), runs.size());
        final List<ValidationRun> pagedRuns = start < runs.size()
                ? runs.subList(start, end)
                : new ArrayList<>();

        final List<ValidationResultDto> dtos = pagedRuns.stream()
                .map(this::toValidationResultDto)
                .collect(Collectors.toList());

        return new PageImpl<>(dtos, pageable, runs.size());
    }

    /**
     * Loads a roadmap by ID.
     * First tries to load from database, then falls back to file system.
     *
     * @param roadmapId roadmap ID
     * @return roadmap
     * @throws RoadmapNotFoundException if roadmap not found
     */
    private Roadmap loadRoadmap(final String roadmapId) {
        if (roadmapId == null) {
            throw new RoadmapNotFoundException(
                    "Project does not have a roadmap configured");
        }

        // Try to load from database first
        final Optional<io.axiom.persistence.entity.Roadmap> roadmapEntity =
                roadmapRepository.findById(roadmapId);

        if (roadmapEntity.isPresent()) {
            return RoadmapConverter.toCoreRoadmap(roadmapEntity.get());
        }

        // Fall back to file system provider
        try {
            final io.axiom.domainloader.FileSystemRoadmapProvider provider =
                    new io.axiom.domainloader.FileSystemRoadmapProvider();
            return provider.loadRoadmap(roadmapId);
        } catch (final Exception e) {
            throw new RoadmapNotFoundException(
                    "Roadmap not found: " + roadmapId + ". Error: "
                            + e.getMessage(), e);
        }
    }

    /**
     * Detects a roadmap from the repository workspace.
     * If multiple roadmaps are found, uses the first one.
     * If none are found, throws an exception.
     *
     * @param workspacePath path to the repository workspace (already cloned)
     * @return detected roadmap
     * @throws ValidationException if no roadmap is found
     */
    private Roadmap detectRoadmapFromRepository(final Path workspacePath) {
        // Detect roadmaps
        final io.axiom.domainloader.RepositoryRoadmapDetector detector =
                new io.axiom.domainloader.RepositoryRoadmapDetector();
        final List<io.axiom.domainloader.RepositoryRoadmapDetector.DetectedRoadmap>
                detectedRoadmaps = detector.detectRoadmaps(workspacePath);
        
        if (detectedRoadmaps.isEmpty()) {
            throw new ValidationException(
                    "No roadmap found in repository. Please configure a roadmap manually or add a roadmap file to the repository.");
        }
        
        // Use the first detected roadmap
        final io.axiom.domainloader.RepositoryRoadmapDetector.DetectedRoadmap detected =
                detectedRoadmaps.get(0);
        final Roadmap roadmap = detected.getRoadmap();
        
        LOGGER.info("Auto-detected roadmap '{}' from repository at {}", 
                roadmap.getId(), detected.getRelativePath());
        
        return roadmap;
    }

    /**
     * Persists validation results to the database.
     *
     * @param project project
     * @param roadmap roadmap used
     * @param violations list of violations
     * @param branch repository branch
     * @param commit repository commit (may be null)
     * @return persisted validation run
     */
    private ValidationRun persistValidationResults(
            final Project project,
            final Roadmap roadmap,
            final List<Violation> violations,
            final String branch,
            final String commit) {
        // Count violations
        final int totalViolations = violations.size();
        final int blockingViolations = (int) violations.stream()
                .filter(v -> isBlocking(v))
                .count();

        // Create validation run
        final io.axiom.persistence.entity.Roadmap roadmapEntity =
                roadmapRepository.findById(roadmap.getId())
                        .orElse(null);

        final ValidationRun validationRun = new ValidationRun(
                project,
                null, // user (deferred to post-MVP)
                roadmapEntity,
                "COMPLETED",
                totalViolations,
                blockingViolations);
        validationRun.setRepositoryBranch(branch);
        validationRun.setRepositoryCommit(commit);
        validationRun.setCompletedAt(LocalDateTime.now());

        final ValidationRun savedRun = validationRunRepository.save(validationRun);

        // Persist violations
        for (final Violation violation : violations) {
            final io.axiom.persistence.entity.Violation persistenceViolation =
                    new io.axiom.persistence.entity.Violation(
                            savedRun,
                            violation.getRuleName(),
                            violation.getModuleName(),
                            violation.getMessage(),
                            violation.getFilePath(),
                            violation.getLineNumber(),
                            "WARNING", // Default severity
                            isBlocking(violation));
            violationRepository.save(persistenceViolation);
        }

        // Persist module statuses
        final Map<String, Long> moduleViolationCounts = violations.stream()
                .collect(Collectors.groupingBy(
                        Violation::getModuleName,
                        Collectors.counting()));

        for (final Roadmap.Module module : roadmap.getModules()) {
            final long violationsCount = moduleViolationCounts.getOrDefault(
                    module.getName(), 0L);
            final String status = violationsCount > 0 ? "FAILED" : "PASSED";

            final ModuleStatus moduleStatus = new ModuleStatus(
                    savedRun,
                    module.getName(),
                    status,
                    (int) violationsCount);
            moduleStatusRepository.save(moduleStatus);
        }

        return savedRun;
    }

    /**
     * Checks if a violation is blocking.
     *
     * @param violation violation to check
     * @return true if blocking
     */
    private boolean isBlocking(final Violation violation) {
        // For now, all violations are considered non-blocking
        // This can be enhanced based on roadmap configuration
        return false;
    }

    /**
     * Converts a ValidationRun entity to a DTO.
     *
     * @param validationRun validation run entity
     * @return validation result DTO
     */
    private ValidationResultDto toValidationResultDto(
            final ValidationRun validationRun) {
        return new ValidationResultDto(
                validationRun.getId(),
                validationRun.getProject().getId(),
                validationRun.getStatus(),
                validationRun.getTotalViolations(),
                validationRun.getBlockingViolations(),
                validationRun.getStartedAt(),
                validationRun.getCompletedAt(),
                validationRun.getRepositoryBranch(),
                validationRun.getRepositoryCommit());
    }
}
