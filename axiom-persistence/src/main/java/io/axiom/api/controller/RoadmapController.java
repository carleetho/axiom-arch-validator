package io.axiom.api.controller;

import io.axiom.api.dto.PageResponse;
import io.axiom.api.dto.RoadmapResponse;
import io.axiom.api.dto.RoadmapDetailResponse;
import io.axiom.application.util.RoadmapConverter;
import io.axiom.core.Roadmap;
import io.axiom.persistence.repository.RoadmapRepository;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for roadmap operations.
 */
@RestController
@RequestMapping("/api/v1/roadmaps")
@Tag(name = "Roadmaps", description = "API for retrieving available roadmaps")
public class RoadmapController {

    private final RoadmapRepository roadmapRepository;

    /**
     * Creates a new RoadmapController.
     *
     * @param roadmapRepository roadmap repository
     */
    public RoadmapController(final RoadmapRepository roadmapRepository) {
        this.roadmapRepository = roadmapRepository;
    }

    /**
     * Lists all available roadmaps.
     *
     * @param page page number (0-indexed)
     * @param size page size
     * @return page of roadmap responses
     */
    @GetMapping
    @Operation(
            summary = "List all roadmaps",
            description = "Lists all available roadmaps with pagination")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Roadmaps retrieved successfully")
    })
    public ResponseEntity<PageResponse<RoadmapResponse>> listRoadmaps(
            @Parameter(description = "Page number (0-indexed)", example = "0")
            @RequestParam(defaultValue = "0") final int page,
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") final int size) {
        final Pageable pageable = PageRequest.of(page, size);
        final Page<io.axiom.persistence.entity.Roadmap> roadmaps =
                roadmapRepository.findAll(pageable);
        
        final List<RoadmapResponse> responses = roadmaps.getContent().stream()
                .map(roadmap -> new RoadmapResponse(
                        roadmap.getId(),
                        roadmap.getName(),
                        roadmap.getVersion(),
                        roadmap.getDescription()))
                .collect(Collectors.toList());
        
        final PageResponse<RoadmapResponse> pageResponse = new PageResponse<>(
                responses,
                roadmaps.getTotalElements(),
                roadmaps.getTotalPages(),
                roadmaps.getNumber(),
                roadmaps.getSize());
        
        return ResponseEntity.ok(pageResponse);
    }

    /**
     * Gets detailed roadmap information including modules.
     *
     * @param id roadmap ID
     * @return detailed roadmap response
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get roadmap details",
            description = "Retrieves detailed roadmap information including modules")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Roadmap found",
                content = @Content(schema = @Schema(implementation = RoadmapDetailResponse.class))),
        @ApiResponse(
                responseCode = "404",
                description = "Roadmap not found")
    })
    public ResponseEntity<RoadmapDetailResponse> getRoadmapDetails(
            @Parameter(description = "Roadmap ID", example = "budgetpro-construction")
            @PathVariable final String id) {
        // Try to load from database first
        final java.util.Optional<io.axiom.persistence.entity.Roadmap> roadmapEntity =
                roadmapRepository.findById(id);

        Roadmap coreRoadmap;
        if (roadmapEntity.isPresent()) {
            coreRoadmap = RoadmapConverter.toCoreRoadmap(roadmapEntity.get());
        } else {
            // Fall back to file system provider
            try {
                final io.axiom.domainloader.FileSystemRoadmapProvider provider =
                        new io.axiom.domainloader.FileSystemRoadmapProvider();
                coreRoadmap = provider.loadRoadmap(id);
            } catch (final Exception e) {
                return ResponseEntity.notFound().build();
            }
        }

        // Convert modules to ModuleInfo
        final List<RoadmapDetailResponse.ModuleInfo> moduleInfos =
                coreRoadmap.getModules().stream()
                        .map(module -> new RoadmapDetailResponse.ModuleInfo(
                                module.getName(),
                                module.getPath(),
                                module.getDescription()))
                        .collect(Collectors.toList());

        final RoadmapDetailResponse response = new RoadmapDetailResponse(
                coreRoadmap.getId(),
                coreRoadmap.getName(),
                coreRoadmap.getVersion(),
                coreRoadmap.getDescription(),
                moduleInfos);

        return ResponseEntity.ok(response);
    }
}
