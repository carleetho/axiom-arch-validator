package io.axiom.repoconnector;

import java.nio.file.Path;
import java.util.List;

/**
 * Interface for repository connectors that fetch and provide access to
 * source code repositories.
 */
public interface RepositoryConnector {

    /**
     * Fetches a repository and returns the local path to the workspace.
     *
     * @param repositoryUrl URL or path to the repository
     * @param branch branch or commit to checkout (null for default branch)
     * @return path to the local repository workspace
     * @throws RepositoryException if repository cannot be fetched
     */
    Path fetchAndAnalyze(String repositoryUrl, String branch)
            throws RepositoryException;

    /**
     * Cleans up the workspace after validation is complete.
     *
     * @param workspacePath path to the workspace to clean up
     * @throws RepositoryException if cleanup fails
     */
    void cleanup(Path workspacePath) throws RepositoryException;

    /**
     * Lists all branches available in the remote repository.
     *
     * @param repositoryUrl URL to the repository
     * @return list of branch names
     * @throws RepositoryException if branches cannot be listed
     */
    List<String> listBranches(String repositoryUrl) throws RepositoryException;

    /**
     * Verifies that the repository is accessible and valid.
     *
     * @param repositoryUrl URL to the repository
     * @return true if repository is accessible, false otherwise
     */
    boolean verifyConnection(String repositoryUrl);
}
