package io.axiom.repoconnector;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.UUID;

/**
 * Manages temporary workspaces for repository operations.
 */
public final class RepositoryWorkspaceManager {

    private static final String TEMP_DIR_PREFIX = "axiom-repo-";
    private final Path baseTempDir;

    /**
     * Creates a new RepositoryWorkspaceManager with default temp directory.
     */
    public RepositoryWorkspaceManager() {
        this(Paths.get(System.getProperty("java.io.tmpdir")));
    }

    /**
     * Creates a new RepositoryWorkspaceManager with custom base directory.
     *
     * @param baseTempDir base directory for temporary workspaces
     */
    public RepositoryWorkspaceManager(final Path baseTempDir) {
        this.baseTempDir = Objects.requireNonNull(
                baseTempDir, "Base temp directory cannot be null");
    }

    /**
     * Creates a new temporary workspace directory.
     *
     * @return path to the created workspace
     * @throws RepositoryException if workspace cannot be created
     */
    public Path createWorkspace() throws RepositoryException {
        try {
            final String workspaceName = TEMP_DIR_PREFIX + UUID.randomUUID();
            final Path workspace = baseTempDir.resolve(workspaceName);
            Files.createDirectories(workspace);
            return workspace;
        } catch (final IOException e) {
            throw new RepositoryException(
                    "Failed to create workspace: " + e.getMessage(), e);
        }
    }

    /**
     * Deletes a workspace directory and all its contents.
     *
     * @param workspacePath path to the workspace to delete
     * @throws RepositoryException if workspace cannot be deleted
     */
    public void deleteWorkspace(final Path workspacePath)
            throws RepositoryException {
        if (workspacePath == null) {
            return;
        }

        if (!Files.exists(workspacePath)) {
            return; // Already deleted
        }

        try {
            deleteRecursively(workspacePath);
        } catch (final IOException e) {
            throw new RepositoryException(
                    "Failed to delete workspace: " + e.getMessage(), e);
        }
    }

    private void deleteRecursively(final Path path) throws IOException {
        if (Files.isDirectory(path)) {
            try (var stream = Files.newDirectoryStream(path)) {
                for (final Path entry : stream) {
                    deleteRecursively(entry);
                }
            }
        }
        Files.delete(path);
    }
}
