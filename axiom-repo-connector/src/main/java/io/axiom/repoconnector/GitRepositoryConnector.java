package io.axiom.repoconnector;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.ListBranchCommand;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.lib.ProgressMonitor;
import org.eclipse.jgit.lib.Ref;
import org.eclipse.jgit.transport.CredentialsProvider;
import org.eclipse.jgit.transport.UsernamePasswordCredentialsProvider;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Git repository connector implementation using JGit.
 * Supports GitHub, GitLab, Bitbucket and other Git hosting services.
 */
public final class GitRepositoryConnector implements RepositoryConnector {

    private final RepositoryWorkspaceManager workspaceManager;
    private final CredentialsProvider credentialsProvider;

    /**
     * Creates a new GitRepositoryConnector with no authentication.
     */
    public GitRepositoryConnector() {
        this(new RepositoryWorkspaceManager(), null);
    }

    /**
     * Creates a new GitRepositoryConnector with authentication.
     *
     * @param username username or token for authentication
     * @param password password or token (if username is token, can be empty)
     */
    public GitRepositoryConnector(final String username, final String password) {
        this(new RepositoryWorkspaceManager(),
                new UsernamePasswordCredentialsProvider(
                        username, password != null ? password : ""));
    }

    /**
     * Creates a new GitRepositoryConnector with custom workspace manager.
     *
     * @param workspaceManager workspace manager for temporary directories
     * @param credentialsProvider credentials provider for authentication
     */
    public GitRepositoryConnector(
            final RepositoryWorkspaceManager workspaceManager,
            final CredentialsProvider credentialsProvider) {
        this.workspaceManager = Objects.requireNonNull(
                workspaceManager, "Workspace manager cannot be null");
        this.credentialsProvider = credentialsProvider;
    }

    @Override
    public Path fetchAndAnalyze(
            final String repositoryUrl,
            final String branch) throws RepositoryException {
        Objects.requireNonNull(repositoryUrl, "Repository URL cannot be null");

        final Path workspace = workspaceManager.createWorkspace();
        final File workspaceFile = workspace.toFile();

        try {
            final Git git = Git.cloneRepository()
                    .setURI(repositoryUrl)
                    .setDirectory(workspaceFile)
                    .setCredentialsProvider(credentialsProvider)
                    .setProgressMonitor(new SilentProgressMonitor())
                    .call();

            // Checkout specific branch if provided
            if (branch != null && !branch.isEmpty()) {
                try {
                    git.checkout()
                            .setName(branch)
                            .call();
                } catch (final GitAPIException e) {
                    // If branch doesn't exist, try as commit SHA
                    try {
                        git.checkout()
                                .setName(branch)
                                .call();
                    } catch (final GitAPIException e2) {
                        throw new RepositoryException(
                                "Failed to checkout branch/commit: " + branch
                                        + " - " + e2.getMessage(), e2);
                    }
                }
            }

            git.close();
            return workspace;
        } catch (final GitAPIException e) {
            // Clean up workspace on failure
            try {
                workspaceManager.deleteWorkspace(workspace);
            } catch (final RepositoryException cleanupException) {
                // Log but don't throw - original exception is more important
            }
            throw new RepositoryException(
                    "Failed to clone repository: " + e.getMessage(), e);
        }
    }

    @Override
    public void cleanup(final Path workspacePath) throws RepositoryException {
        workspaceManager.deleteWorkspace(workspacePath);
    }

    @Override
    public List<String> listBranches(final String repositoryUrl)
            throws RepositoryException {
        Objects.requireNonNull(repositoryUrl, "Repository URL cannot be null");

        final Path workspace = workspaceManager.createWorkspace();
        final File workspaceFile = workspace.toFile();

        try {
            // Clone repository (shallow, no checkout)
            final Git git = Git.cloneRepository()
                    .setURI(repositoryUrl)
                    .setDirectory(workspaceFile)
                    .setCredentialsProvider(credentialsProvider)
                    .setProgressMonitor(new SilentProgressMonitor())
                    .setCloneSubmodules(false)
                    .call();

            // Fetch all remote branches
            git.fetch()
                    .setCredentialsProvider(credentialsProvider)
                    .setProgressMonitor(new SilentProgressMonitor())
                    .call();

            // List all remote branches
            final List<Ref> branches = git.branchList()
                    .setListMode(ListBranchCommand.ListMode.ALL)
                    .call();

            final List<String> branchNames = new ArrayList<>();
            
            // Add remote branches
            branches.stream()
                    .map(Ref::getName)
                    .filter(name -> name.startsWith("refs/remotes/origin/"))
                    .map(name -> name.replace("refs/remotes/origin/", ""))
                    .filter(name -> !name.equals("HEAD"))
                    .forEach(branchNames::add);

            // Add local branches (including default branch)
            branches.stream()
                    .map(Ref::getName)
                    .filter(name -> name.startsWith("refs/heads/"))
                    .map(name -> name.replace("refs/heads/", ""))
                    .forEach(name -> {
                        if (!branchNames.contains(name)) {
                            branchNames.add(name);
                        }
                    });

            git.close();
            workspaceManager.deleteWorkspace(workspace);

            return branchNames.stream()
                    .sorted()
                    .collect(Collectors.toList());

        } catch (final GitAPIException e) {
            // Clean up workspace on failure
            try {
                workspaceManager.deleteWorkspace(workspace);
            } catch (final RepositoryException cleanupException) {
                // Log but don't throw
            }
            throw new RepositoryException(
                    "Failed to list branches: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean verifyConnection(final String repositoryUrl) {
        Objects.requireNonNull(repositoryUrl, "Repository URL cannot be null");

        Path workspace = null;
        try {
            workspace = workspaceManager.createWorkspace();
            final File workspaceFile = workspace.toFile();

            // Try to clone repository (shallow, minimal)
            final Git git = Git.cloneRepository()
                    .setURI(repositoryUrl)
                    .setDirectory(workspaceFile)
                    .setCredentialsProvider(credentialsProvider)
                    .setProgressMonitor(new SilentProgressMonitor())
                    .setDepth(1) // Shallow clone for faster verification
                    .setCloneSubmodules(false)
                    .call();

            git.close();
            workspaceManager.deleteWorkspace(workspace);

            return true;
        } catch (final Exception e) {
            // Clean up workspace on failure
            if (workspace != null) {
                try {
                    workspaceManager.deleteWorkspace(workspace);
                } catch (final RepositoryException cleanupException) {
                    // Ignore cleanup errors
                }
            }
            return false;
        }
    }

    /**
     * Silent progress monitor for Git operations.
     */
    private static final class SilentProgressMonitor
            implements ProgressMonitor {

        @Override
        public void start(final int totalTasks) {
            // Silent
        }

        @Override
        public void beginTask(final String title, final int totalWork) {
            // Silent
        }

        @Override
        public void update(final int completed) {
            // Silent
        }

        @Override
        public void endTask() {
            // Silent
        }

        @Override
        public boolean isCancelled() {
            return false;
        }

        @Override
        public void showDuration(final boolean enabled) {
            // Silent
        }
    }
}
