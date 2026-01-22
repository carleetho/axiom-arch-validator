package io.axiom.repoconnector;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.lib.Ref;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Local file system repository connector for backward compatibility.
 * Provides access to local file system paths without cloning.
 */
public final class LocalRepositoryConnector implements RepositoryConnector {

    @Override
    public Path fetchAndAnalyze(
            final String repositoryUrl,
            final String branch) throws RepositoryException {
        Objects.requireNonNull(repositoryUrl, "Repository path cannot be null");

        final Path localPath = Paths.get(repositoryUrl);

        if (!Files.exists(localPath)) {
            throw new RepositoryException(
                    "Local path does not exist: " + repositoryUrl);
        }

        if (!Files.isDirectory(localPath)) {
            throw new RepositoryException(
                    "Local path is not a directory: " + repositoryUrl);
        }

        // Branch parameter is ignored for local repositories
        return localPath;
    }

    @Override
    public void cleanup(final Path workspacePath) throws RepositoryException {
        // No cleanup needed for local repositories
        // They are not temporary workspaces
    }

    @Override
    public List<String> listBranches(final String repositoryUrl)
            throws RepositoryException {
        // For local repositories, list branches from the local Git repo
        final Path repoPath = Paths.get(repositoryUrl);
        if (!Files.exists(repoPath.resolve(".git"))) {
            throw new RepositoryException(
                    "Not a valid Git repository: " + repositoryUrl);
        }

        try (final Git git = Git.open(repoPath.toFile())) {
            final List<Ref> branches = git.branchList().call();
            return branches.stream()
                    .map(Ref::getName)
                    .map(name -> name.replace("refs/heads/", ""))
                    .sorted()
                    .collect(Collectors.toList());
        } catch (final Exception e) {
            throw new RepositoryException(
                    "Failed to list branches: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean verifyConnection(final String repositoryUrl) {
        final Path repoPath = Paths.get(repositoryUrl);
        return Files.exists(repoPath) && Files.exists(repoPath.resolve(".git"));
    }
}
