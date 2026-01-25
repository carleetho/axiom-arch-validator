package io.axiom.repo;

import io.axiom.core.exception.NotBudgetProRepositoryException;
import io.axiom.core.logging.AxiomLogger;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Logic to identify if a directory is a BudgetPro repository.
 */
public class BudgetProDetector {

    private static final String ROADMAP_MARKER = "BudgetPro.roadmap.json";
    private static final String AXIOM_MARKER = ".axiom";
    private static final AxiomLogger LOGGER = AxiomLogger.getLogger(BudgetProDetector.class);

    /**
     * Checks if the given path contains BudgetPro repository markers.
     * 
     * @param rootPath The root directory to check
     * @return true if markers are found
     */
    public boolean isBudgetProRepository(Path rootPath) {
        if (rootPath == null || !Files.isDirectory(rootPath)) {
            return false;
        }

        boolean found = Files.exists(rootPath.resolve(ROADMAP_MARKER)) ||
                Files.exists(rootPath.resolve(AXIOM_MARKER));

        if (found) {
            LOGGER.debug("Target directory is a BudgetPro repository: {}", rootPath);
        } else {
            LOGGER.debug("Target directory is NOT a BudgetPro repository: {}", rootPath);
        }

        return found;
    }

    /**
     * Validates that the path is a BudgetPro repository or throws an exception.
     * 
     * @param rootPath The root directory to check
     * @throws NotBudgetProRepositoryException if markers are not found
     */
    public void validateBudgetProRepository(Path rootPath) {
        if (!isBudgetProRepository(rootPath)) {
            throw new NotBudgetProRepositoryException(rootPath != null ? rootPath.toString() : "null");
        }
    }
}
