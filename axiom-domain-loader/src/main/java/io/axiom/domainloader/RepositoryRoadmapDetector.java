package io.axiom.domainloader;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.axiom.core.Roadmap;
import io.axiom.core.RoadmapLoadException;
import io.axiom.core.RoadmapValidationException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Detects roadmaps in a repository workspace.
 * Searches for roadmap files in standard locations.
 */
public final class RepositoryRoadmapDetector {

    private static final String[] ROADMAP_FILE_NAMES = {
        ".axiom/roadmap.json",
        "axiom-roadmap.json",
        "docs/roadmap.json",
        "roadmap.json",
        ".axiom/roadmap.yaml",
        "axiom-roadmap.yaml",
        "docs/roadmap.yaml",
        "roadmap.yaml",
        ".axiom/roadmap.yml",
        "axiom-roadmap.yml",
        "docs/roadmap.yml",
        "roadmap.yml"
    };

    private final ObjectMapper objectMapper;
    private final RoadmapSchemaValidator schemaValidator;
    private final ArchitectureDocumentParser architectureParser;
    private final ArchitectureRoadmapGenerator roadmapGenerator;
    private final CodeStructureAnalyzer structureAnalyzer;
    private final SuggestedRoadmapGenerator suggestedGenerator;

    /**
     * Creates a new RepositoryRoadmapDetector.
     */
    public RepositoryRoadmapDetector() {
        this.objectMapper = new ObjectMapper();
        this.schemaValidator = new RoadmapSchemaValidator();
        this.architectureParser = new ArchitectureDocumentParser();
        this.roadmapGenerator = new ArchitectureRoadmapGenerator();
        this.structureAnalyzer = new CodeStructureAnalyzer();
        this.suggestedGenerator = new SuggestedRoadmapGenerator();
    }

    /**
     * Detects all roadmaps in the repository workspace.
     *
     * @param workspacePath path to the repository workspace
     * @return list of detected roadmaps
     */
    public List<DetectedRoadmap> detectRoadmaps(final Path workspacePath) {
        final List<DetectedRoadmap> detectedRoadmaps = new ArrayList<>();

        for (final String fileName : ROADMAP_FILE_NAMES) {
            final Path roadmapPath = workspacePath.resolve(fileName);
            if (Files.exists(roadmapPath) && Files.isRegularFile(roadmapPath)) {
                try {
                    final Roadmap roadmap = loadRoadmap(roadmapPath);
                    detectedRoadmaps.add(new DetectedRoadmap(
                            roadmap,
                            roadmapPath,
                            fileName
                    ));
                } catch (final RoadmapLoadException | RoadmapValidationException e) {
                    // Skip invalid roadmaps, but log for debugging
                    System.err.println("Skipping invalid roadmap at " + roadmapPath + ": " + e.getMessage());
                }
            }
        }

        // Also search for any .json files in .axiom directory
        final Path axiomDir = workspacePath.resolve(".axiom");
        if (Files.exists(axiomDir) && Files.isDirectory(axiomDir)) {
            try (Stream<Path> paths = Files.walk(axiomDir, 1)) {
                paths.filter(Files::isRegularFile)
                        .filter(p -> p.toString().endsWith(".json") || 
                                   p.toString().endsWith(".yaml") || 
                                   p.toString().endsWith(".yml"))
                        .forEach(roadmapPath -> {
                            try {
                                final Roadmap roadmap = loadRoadmap(roadmapPath);
                                final String relativePath = workspacePath.relativize(roadmapPath).toString();
                                detectedRoadmaps.add(new DetectedRoadmap(
                                        roadmap,
                                        roadmapPath,
                                        relativePath
                                ));
                            } catch (final RoadmapLoadException | RoadmapValidationException e) {
                                // Skip invalid roadmaps
                                System.err.println("Skipping invalid roadmap at " + roadmapPath + ": " + e.getMessage());
                            }
                        });
            } catch (final IOException e) {
                // Ignore IO errors when searching
            }
        }

        // Phase 2: Detect roadmaps from architecture documentation
        final List<DetectedRoadmap> architectureRoadmaps = detectFromArchitectureDocs(workspacePath);
        detectedRoadmaps.addAll(architectureRoadmaps);

        // Phase 3: Generate suggested roadmap from code structure (only if no roadmaps found)
        if (detectedRoadmaps.isEmpty()) {
            final List<DetectedRoadmap> suggestedRoadmaps = generateFromCodeStructure(workspacePath);
            detectedRoadmaps.addAll(suggestedRoadmaps);
        }

        return detectedRoadmaps;
    }

    /**
     * Detects roadmaps from architecture documentation files.
     *
     * @param workspacePath path to the repository workspace
     * @return list of roadmaps generated from architecture docs
     */
    private List<DetectedRoadmap> detectFromArchitectureDocs(final Path workspacePath) {
        final List<DetectedRoadmap> roadmaps = new ArrayList<>();

        try {
            final List<Path> architectureDocs = architectureParser.findArchitectureDocuments(workspacePath);

            for (final Path docPath : architectureDocs) {
                try {
                    final ArchitectureDocumentParser.ArchitectureInfo archInfo =
                            architectureParser.parseArchitectureDocument(docPath, workspacePath);

                    // Only generate roadmap if we found modules
                    if (!archInfo.getModules().isEmpty()) {
                        final Roadmap roadmap = roadmapGenerator.generateRoadmap(archInfo);
                        
                        // Validate the generated roadmap
                        schemaValidator.validate(roadmap);
                        
                        roadmaps.add(new DetectedRoadmap(
                                roadmap,
                                docPath,
                                archInfo.getRelativePath()
                        ));
                    }
                } catch (final IOException e) {
                    System.err.println("Failed to parse architecture document at " + docPath + ": " + e.getMessage());
                } catch (final RoadmapValidationException e) {
                    System.err.println("Generated roadmap from " + docPath + " failed validation: " + e.getMessage());
                }
            }
        } catch (final Exception e) {
            // Ignore errors in architecture doc detection
            System.err.println("Error detecting architecture documents: " + e.getMessage());
        }

        return roadmaps;
    }

    /**
     * Generates a suggested roadmap from code structure analysis.
     * Only used when no explicit roadmaps or architecture docs are found.
     *
     * @param workspacePath path to the repository workspace
     * @return list of suggested roadmaps (usually one)
     */
    private List<DetectedRoadmap> generateFromCodeStructure(final Path workspacePath) {
        final List<DetectedRoadmap> roadmaps = new ArrayList<>();

        try {
            // Analyze code structure
            final CodeStructureAnalyzer.StructureInfo structureInfo =
                    structureAnalyzer.analyzeStructure(workspacePath);

            // Only generate if we found modules
            if (!structureInfo.getModules().isEmpty()) {
                final Roadmap roadmap = suggestedGenerator.generateRoadmap(structureInfo);
                
                // Validate the generated roadmap
                schemaValidator.validate(roadmap);
                
                roadmaps.add(new DetectedRoadmap(
                        roadmap,
                        workspacePath,
                        "code-structure-analysis"
                ));
            }
        } catch (final RoadmapValidationException e) {
            System.err.println("Generated suggested roadmap failed validation: " + e.getMessage());
        } catch (final Exception e) {
            // Ignore errors in code structure analysis
            System.err.println("Error analyzing code structure: " + e.getMessage());
        }

        return roadmaps;
    }

    /**
     * Loads a roadmap from a file path.
     *
     * @param roadmapPath path to the roadmap file
     * @return loaded roadmap
     * @throws RoadmapLoadException if loading fails
     * @throws RoadmapValidationException if validation fails
     */
    private Roadmap loadRoadmap(final Path roadmapPath)
            throws RoadmapLoadException, RoadmapValidationException {
        try {
            final File roadmapFile = roadmapPath.toFile();
            final Roadmap roadmap = objectMapper.readValue(roadmapFile, Roadmap.class);
            
            // Validate schema
            schemaValidator.validate(roadmap);
            
            return roadmap;
        } catch (final IOException e) {
            throw new RoadmapLoadException(
                    "Failed to load roadmap from file: " + roadmapPath.toAbsolutePath()
                            + ". Error: " + e.getMessage(), e);
        }
    }

    /**
     * Represents a detected roadmap in the repository.
     */
    public static final class DetectedRoadmap {
        private final Roadmap roadmap;
        private final Path filePath;
        private final String relativePath;

        /**
         * Creates a new DetectedRoadmap.
         *
         * @param roadmap the roadmap instance
         * @param filePath absolute path to the roadmap file
         * @param relativePath relative path from workspace root
         */
        public DetectedRoadmap(
                final Roadmap roadmap,
                final Path filePath,
                final String relativePath) {
            this.roadmap = roadmap;
            this.filePath = filePath;
            this.relativePath = relativePath;
        }

        public Roadmap getRoadmap() {
            return roadmap;
        }

        public Path getFilePath() {
            return filePath;
        }

        public String getRelativePath() {
            return relativePath;
        }
    }
}
