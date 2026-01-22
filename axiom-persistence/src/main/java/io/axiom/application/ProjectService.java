package io.axiom.application;

import io.axiom.application.dto.ProjectDto;
import io.axiom.application.exception.ProjectNotFoundException;
import io.axiom.persistence.entity.Project;
import io.axiom.persistence.repository.ProjectRepository;
import io.axiom.persistence.repository.RoadmapRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing projects.
 * Provides CRUD operations for projects and roadmap assignment.
 */
@Service
public class ProjectService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ProjectService.class);

    private final ProjectRepository projectRepository;
    private final RoadmapRepository roadmapRepository;

    /**
     * Creates a new ProjectService.
     *
     * @param projectRepository project repository
     * @param roadmapRepository roadmap repository
     */
    public ProjectService(
            final ProjectRepository projectRepository,
            final RoadmapRepository roadmapRepository) {
        this.projectRepository = projectRepository;
        this.roadmapRepository = roadmapRepository;
    }

    /**
     * Creates a new project.
     *
     * @param projectDto project DTO
     * @return created project DTO
     */
    @Transactional
    public ProjectDto createProject(final ProjectDto projectDto) {
        LOGGER.info("Creating project: {}", projectDto.getName());

        // Validate roadmap exists if provided
        if (projectDto.getRoadmapId() != null) {
            validateRoadmapExists(projectDto.getRoadmapId());
        }

        // Check for duplicate name
        if (projectRepository.findByName(projectDto.getName()).isPresent()) {
            throw new IllegalArgumentException(
                    "Project with name already exists: "
                            + projectDto.getName());
        }

        // Create project entity
        final Project project = new Project(
                projectDto.getName(),
                projectDto.getDescription(),
                projectDto.getRepositoryUrl(),
                projectDto.getRoadmapId());

        final Project saved = projectRepository.save(project);
        LOGGER.info("Project created with ID: {}", saved.getId());

        return toProjectDto(saved);
    }

    /**
     * Updates an existing project.
     *
     * @param projectId project ID
     * @param projectDto project DTO with updated data
     * @return updated project DTO
     * @throws ProjectNotFoundException if project not found
     */
    @Transactional
    public ProjectDto updateProject(
            final Long projectId,
            final ProjectDto projectDto) {
        LOGGER.info("Updating project: {}", projectId);

        final Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Project not found: " + projectId));

        // Validate roadmap exists if provided
        if (projectDto.getRoadmapId() != null) {
            validateRoadmapExists(projectDto.getRoadmapId());
        }

        // Check for duplicate name if name changed
        if (!project.getName().equals(projectDto.getName())) {
            if (projectRepository.findByName(projectDto.getName())
                    .isPresent()) {
                throw new IllegalArgumentException(
                        "Project with name already exists: "
                                + projectDto.getName());
            }
        }

        // Update project fields
        project.setName(projectDto.getName());
        project.setDescription(projectDto.getDescription());
        project.setRepositoryUrl(projectDto.getRepositoryUrl());
        project.setRoadmapId(projectDto.getRoadmapId());

        final Project saved = projectRepository.save(project);
        LOGGER.info("Project updated: {}", saved.getId());

        return toProjectDto(saved);
    }

    /**
     * Gets a project by ID.
     *
     * @param projectId project ID
     * @return project DTO
     * @throws ProjectNotFoundException if project not found
     */
    @Transactional(readOnly = true)
    public ProjectDto getProject(final Long projectId) {
        final Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Project not found: " + projectId));

        return toProjectDto(project);
    }

    /**
     * Lists all projects.
     *
     * @param pageable pagination information
     * @return page of project DTOs
     */
    @Transactional(readOnly = true)
    public Page<ProjectDto> listProjects(final Pageable pageable) {
        final List<Project> projects = projectRepository.findAll();

        // Manual pagination
        final int start = (int) pageable.getOffset();
        final int end = Math.min(start + pageable.getPageSize(), projects.size());
        final List<Project> pagedProjects = start < projects.size()
                ? projects.subList(start, end)
                : List.of();

        final List<ProjectDto> dtos = pagedProjects.stream()
                .map(this::toProjectDto)
                .collect(Collectors.toList());

        return new PageImpl<>(dtos, pageable, projects.size());
    }

    /**
     * Deletes a project by ID.
     *
     * @param projectId project ID
     * @throws ProjectNotFoundException if project not found
     */
    @Transactional
    public void deleteProject(final Long projectId) {
        LOGGER.info("Deleting project: {}", projectId);

        final Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Project not found: " + projectId));

        projectRepository.delete(project);
        LOGGER.info("Project deleted: {}", projectId);
    }

    /**
     * Validates that a roadmap exists.
     *
     * @param roadmapId roadmap ID
     * @throws IllegalArgumentException if roadmap not found
     */
    private void validateRoadmapExists(final String roadmapId) {
        if (!roadmapRepository.existsById(roadmapId)) {
            // Try file system provider as fallback
            try {
                final io.axiom.domainloader.FileSystemRoadmapProvider provider =
                        new io.axiom.domainloader.FileSystemRoadmapProvider();
                provider.loadRoadmap(roadmapId);
            } catch (final Exception e) {
                throw new IllegalArgumentException(
                        "Roadmap not found: " + roadmapId, e);
            }
        }
    }

    /**
     * Converts a Project entity to a DTO.
     *
     * @param project project entity
     * @return project DTO
     */
    private ProjectDto toProjectDto(final Project project) {
        return new ProjectDto(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getRepositoryUrl(),
                project.getRoadmapId());
    }
}
