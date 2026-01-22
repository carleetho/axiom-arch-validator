package io.axiom.repoconnector;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for LocalRepositoryConnector.
 */
final class LocalRepositoryConnectorTest {

    @TempDir
    Path tempDir;

    private LocalRepositoryConnector connector;

    @BeforeEach
    void setUp() {
        connector = new LocalRepositoryConnector();
    }

    @Test
    void testFetchAndAnalyzeExistingDirectory() throws Exception {
        // Setup: Create a test directory
        final Path testDir = tempDir.resolve("test-repo");
        Files.createDirectory(testDir);
        Files.writeString(testDir.resolve("file.txt"), "content");

        // Action: Fetch local repository
        final Path result = connector.fetchAndAnalyze(
                testDir.toString(), null);

        // Expect: Same path returned
        assertNotNull(result);
        assertEquals(testDir, result);
        assertTrue(Files.exists(result));
    }

    @Test
    void testFetchAndAnalyzeNonExistentPath() {
        // Action & Expect: RepositoryException thrown
        assertThrows(
                RepositoryException.class,
                () -> connector.fetchAndAnalyze(
                        tempDir.resolve("non-existent").toString(), null));
    }

    @Test
    void testFetchAndAnalyzeFileNotDirectory() throws IOException {
        // Setup: Create a file (not directory)
        final Path testFile = tempDir.resolve("test-file.txt");
        Files.writeString(testFile, "content");

        // Action & Expect: RepositoryException thrown
        assertThrows(
                RepositoryException.class,
                () -> connector.fetchAndAnalyze(testFile.toString(), null));
    }

    @Test
    void testCleanupDoesNothing() throws Exception {
        // Setup: Create a test directory
        final Path testDir = tempDir.resolve("test-repo");
        Files.createDirectory(testDir);

        // Action: Cleanup (should do nothing for local repos)
        connector.cleanup(testDir);

        // Expect: Directory still exists
        assertTrue(Files.exists(testDir));
    }
}
