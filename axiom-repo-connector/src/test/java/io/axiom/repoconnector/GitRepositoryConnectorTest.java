package io.axiom.repoconnector;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for GitRepositoryConnector.
 * Note: These tests require network access and may be skipped in CI.
 */
final class GitRepositoryConnectorTest {

    @TempDir
    Path tempDir;

    private RepositoryWorkspaceManager workspaceManager;
    private GitRepositoryConnector connector;

    @BeforeEach
    void setUp() {
        workspaceManager = new RepositoryWorkspaceManager(tempDir);
        connector = new GitRepositoryConnector(workspaceManager, null);
    }

    @Test
    void testFetchAndAnalyzeInvalidUrl() {
        // Action & Expect: RepositoryException thrown
        assertThrows(
                RepositoryException.class,
                () -> connector.fetchAndAnalyze("invalid-url", null));
    }

    @Test
    void testCleanupWorkspace() throws Exception {
        // Setup: Create a temporary workspace
        final Path workspace = workspaceManager.createWorkspace();
        Files.writeString(workspace.resolve("test.txt"), "test");

        // Action: Cleanup
        connector.cleanup(workspace);

        // Expect: Workspace deleted
        assertFalse(Files.exists(workspace));
    }

    @Test
    void testCleanupNonExistentWorkspace() throws Exception {
        // Action: Should not throw exception (workspace manager handles it)
        final Path nonExistent = tempDir.resolve("non-existent");
        // WorkspaceManager.deleteWorkspace handles non-existent paths gracefully
        connector.cleanup(nonExistent);
    }

    @Test
    void testConstructorWithCredentials() {
        // Action: Create connector with credentials
        final GitRepositoryConnector connectorWithAuth =
                new GitRepositoryConnector("username", "token");

        // Expect: Connector created successfully
        assertNotNull(connectorWithAuth);
    }

    @Test
    void testConstructorWithNullPassword() {
        // Action: Create connector with null password
        final GitRepositoryConnector connectorWithAuth =
                new GitRepositoryConnector("token", null);

        // Expect: Connector created successfully
        assertNotNull(connectorWithAuth);
    }
}
