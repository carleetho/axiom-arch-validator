package io.axiom.domain.loader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Service to discover and validate BudgetPro validation scripts.
 */
public class ScriptDiscovery {
    private static final Logger LOGGER = Logger.getLogger(ScriptDiscovery.class.getName());
    private static final String SCRIPTS_DIR = "scripts";

    private final List<ValidationScript> discoveredScripts = new ArrayList<>();

    /**
     * Discovers all expected scripts relative to the repository root.
     * 
     * @param repoRoot Path to the repository root
     * @return List of discovered (and potentially missing) scripts
     */
    public List<ValidationScript> discoverScripts(Path repoRoot) {
        discoveredScripts.clear();
        Path scriptsPath = repoRoot.resolve(SCRIPTS_DIR);

        for (ScriptType type : ScriptType.values()) {
            Path scriptFile = scriptsPath.resolve(type.getFileName());
            discoveredScripts.add(validateScript(type, scriptFile));
        }

        return getAvailableScripts();
    }

    /**
     * Validates if a script exists and is executable.
     * 
     * @param type       The script type
     * @param scriptPath The expected path to the script
     * @return ValidationScript metadata
     */
    public ValidationScript validateScript(ScriptType type, Path scriptPath) {
        if (!Files.exists(scriptPath)) {
            LOGGER.fine("Script not found: " + scriptPath);
            return ValidationScript.missing(type, scriptPath);
        }

        boolean isExecutable = Files.isExecutable(scriptPath);
        if (!isExecutable) {
            LOGGER.warning("Script is not executable: " + scriptPath);
        }

        return ValidationScript.found(type, scriptPath, isExecutable);
    }

    /**
     * Returns the list of discovered scripts from the last discovery run.
     * 
     * @return List of ValidationScript
     */
    public List<ValidationScript> getAvailableScripts() {
        return List.copyOf(discoveredScripts);
    }
}
