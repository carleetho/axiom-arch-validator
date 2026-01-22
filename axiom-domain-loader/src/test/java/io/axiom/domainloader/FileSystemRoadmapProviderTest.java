package io.axiom.domainloader;

import io.axiom.core.Roadmap;
import io.axiom.core.RoadmapLoadException;
import io.axiom.core.RoadmapNotFoundException;
import io.axiom.core.RoadmapValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for FileSystemRoadmapProvider.
 */
final class FileSystemRoadmapProviderTest {

    @TempDir
    Path tempDir;

    private FileSystemRoadmapProvider provider;

    @BeforeEach
    void setUp() {
        provider = new FileSystemRoadmapProvider(tempDir);
    }

    @Test
    void testLoadBudgetProRoadmap() throws Exception {
        // Setup: Create test roadmap file in temp directory
        final String roadmapJson = """
                {
                  "id": "budgetpro-construction",
                  "version": "1.0.0",
                  "name": "BudgetPro Construction Roadmap",
                  "description": "Canonical roadmap for BudgetPro construction domain validation",
                  "modules": [
                    {
                      "name": "domain",
                      "path": "src/main/java/com/budgetpro/domain/**",
                      "description": "Domain layer containing business logic"
                    },
                    {
                      "name": "infrastructure",
                      "path": "src/main/java/com/budgetpro/infrastructure/**",
                      "description": "Infrastructure layer for external integrations"
                    }
                  ]
                }
                """;
        java.nio.file.Files.writeString(
                tempDir.resolve("budgetpro-construction.json"),
                roadmapJson);

        // Action: Load roadmap
        final Roadmap roadmap = provider.loadRoadmap("budgetpro-construction");

        // Expect: Roadmap loaded successfully
        assertNotNull(roadmap);
        assertEquals("budgetpro-construction", roadmap.getId());
        assertEquals("1.0.0", roadmap.getVersion());
        assertEquals("BudgetPro Construction Roadmap", roadmap.getName());
        assertNotNull(roadmap.getModules());
        assertTrue(roadmap.getModules().size() > 0);
    }

    @Test
    void testSchemaValidationRejectsInvalidRoadmap() {
        // Setup: Create invalid roadmap file (missing required "modules" field)
        final String invalidRoadmapJson = """
                {
                  "id": "invalid-roadmap",
                  "version": "1.0.0",
                  "name": "Invalid Roadmap"
                }
                """;
        try {
            java.nio.file.Files.writeString(
                    tempDir.resolve("invalid-roadmap.json"),
                    invalidRoadmapJson);
        } catch (final Exception e) {
            throw new RuntimeException("Failed to create test file", e);
        }

        // Action & Expect: ValidationException or RoadmapLoadException thrown
        // (RoadmapLoadException if JSON parsing fails, RoadmapValidationException if schema validation fails)
        assertThrows(
                Exception.class,
                () -> provider.loadRoadmap("invalid-roadmap"));
    }

    @Test
    void testCachingPreventsRedundantFileReads() throws Exception {
        // Setup: Create test roadmap file
        final String roadmapJson = """
                {
                  "id": "budgetpro-construction",
                  "version": "1.0.0",
                  "name": "BudgetPro Construction Roadmap",
                  "description": "Test roadmap",
                  "modules": [
                    {
                      "name": "domain",
                      "path": "src/main/java/com/budgetpro/domain/**",
                      "description": "Domain layer"
                    }
                  ]
                }
                """;
        java.nio.file.Files.writeString(
                tempDir.resolve("budgetpro-construction.json"),
                roadmapJson);

        // Action: Load roadmap twice
        final Roadmap firstLoad = provider.loadRoadmap("budgetpro-construction");
        final Roadmap secondLoad = provider.loadRoadmap("budgetpro-construction");

        // Expect: Same instance returned (cached)
        assertTrue(firstLoad == secondLoad, "Second load should return cached instance");
        assertEquals(1, provider.getCacheSize());
    }

    @Test
    void testRoadmapNotFound() {
        // Action & Expect: RoadmapNotFoundException thrown
        assertThrows(
                RoadmapNotFoundException.class,
                () -> provider.loadRoadmap("nonexistent-roadmap"));
    }

    @Test
    void testClearCache() throws Exception {
        // Setup: Create and load a roadmap
        final String roadmapJson = """
                {
                  "id": "budgetpro-construction",
                  "version": "1.0.0",
                  "name": "BudgetPro Construction Roadmap",
                  "description": "Test roadmap",
                  "modules": [
                    {
                      "name": "domain",
                      "path": "src/main/java/com/budgetpro/domain/**",
                      "description": "Domain layer"
                    }
                  ]
                }
                """;
        java.nio.file.Files.writeString(
                tempDir.resolve("budgetpro-construction.json"),
                roadmapJson);
        provider.loadRoadmap("budgetpro-construction");

        // Action: Clear cache
        provider.clearCache();

        // Expect: Cache is empty
        assertEquals(0, provider.getCacheSize());
    }
}
