package io.axiom.repoconnector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for RepositoryWorkspaceManager.
 */
final class RepositoryWorkspaceManagerTest {

    @TempDir
    Path tempDir;

    @Test
    void testCreateWorkspace() throws Exception {
        final RepositoryWorkspaceManager manager =
                new RepositoryWorkspaceManager(tempDir);

        final Path workspace = manager.createWorkspace();

        assertNotNull(workspace);
        assertTrue(Files.exists(workspace));
        assertTrue(Files.isDirectory(workspace));
        assertTrue(workspace.toString().contains("axiom-repo-"));
    }

    @Test
    void testDeleteWorkspace() throws Exception {
        final RepositoryWorkspaceManager manager =
                new RepositoryWorkspaceManager(tempDir);

        final Path workspace = manager.createWorkspace();
        assertTrue(Files.exists(workspace));

        // Create a file in workspace
        Files.writeString(workspace.resolve("test.txt"), "test");

        manager.deleteWorkspace(workspace);

        assertFalse(Files.exists(workspace));
    }

    @Test
    void testDeleteNonExistentWorkspace() throws Exception {
        final RepositoryWorkspaceManager manager =
                new RepositoryWorkspaceManager(tempDir);

        final Path nonExistent = tempDir.resolve("non-existent");
        // Should not throw exception
        manager.deleteWorkspace(nonExistent);
    }

    @Test
    void testDeleteNullWorkspace() throws Exception {
        final RepositoryWorkspaceManager manager =
                new RepositoryWorkspaceManager(tempDir);

        // Should not throw exception
        manager.deleteWorkspace(null);
    }
}
