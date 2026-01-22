package io.axiom.domainloader;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import io.axiom.core.Roadmap;
import io.axiom.core.RoadmapLoadException;
import io.axiom.core.RoadmapNotFoundException;
import io.axiom.core.RoadmapProvider;
import io.axiom.core.RoadmapValidationException;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * File system implementation of RoadmapProvider.
 * Loads roadmaps from JSON/YAML files on the local file system.
 */
public final class FileSystemRoadmapProvider implements RoadmapProvider {

    private final Path baseDirectory;
    private final ObjectMapper objectMapper;
    private final RoadmapSchemaValidator schemaValidator;
    private final Map<String, Roadmap> cache;

    /**
     * Creates a new FileSystemRoadmapProvider with the default base directory.
     */
    public FileSystemRoadmapProvider() {
        this(Paths.get("."));
    }

    /**
     * Creates a new FileSystemRoadmapProvider with a custom base directory.
     *
     * @param baseDirectory base directory for roadmap files
     */
    public FileSystemRoadmapProvider(final Path baseDirectory) {
        this.baseDirectory = baseDirectory;
        this.objectMapper = new ObjectMapper();
        this.schemaValidator = new RoadmapSchemaValidator();
        this.cache = new ConcurrentHashMap<>();
    }

    @Override
    public Roadmap loadRoadmap(final String roadmapId)
            throws RoadmapNotFoundException, RoadmapValidationException, RoadmapLoadException {
        // Check cache first
        final Roadmap cached = cache.get(roadmapId);
        if (cached != null) {
            return cached;
        }

        // Load from file system
        final Roadmap roadmap = loadFromFileSystem(roadmapId);

        // Validate schema
        validateSchema(roadmap);

        // Cache the validated roadmap
        cache.put(roadmapId, roadmap);

        return roadmap;
    }

    @Override
    public void validateSchema(final Roadmap roadmap) throws RoadmapValidationException {
        schemaValidator.validate(roadmap);
    }

    private Roadmap loadFromFileSystem(final String roadmapId)
            throws RoadmapNotFoundException, RoadmapLoadException {
        // Try JSON first, then YAML
        final Path jsonPath = baseDirectory.resolve(roadmapId + ".json");
        final Path yamlPath = baseDirectory.resolve(roadmapId + ".yaml");
        final Path ymlPath = baseDirectory.resolve(roadmapId + ".yml");

        Path roadmapPath = null;
        if (Files.exists(jsonPath)) {
            roadmapPath = jsonPath;
        } else if (Files.exists(yamlPath)) {
            roadmapPath = yamlPath;
        } else if (Files.exists(ymlPath)) {
            roadmapPath = ymlPath;
        }

        if (roadmapPath == null) {
            throw new RoadmapNotFoundException(
                    "Roadmap not found: " + roadmapId
                            + ". Searched in: " + baseDirectory.toAbsolutePath());
        }

        try {
            final File roadmapFile = roadmapPath.toFile();
            return objectMapper.readValue(roadmapFile, Roadmap.class);
        } catch (final IOException e) {
            throw new RoadmapLoadException(
                    "Failed to load roadmap from file: " + roadmapPath.toAbsolutePath()
                            + ". Error: " + e.getMessage(), e);
        }
    }

    /**
     * Clears the in-memory cache.
     */
    public void clearCache() {
        cache.clear();
    }

    /**
     * Gets the number of roadmaps currently cached.
     *
     * @return cache size
     */
    public int getCacheSize() {
        return cache.size();
    }
}
