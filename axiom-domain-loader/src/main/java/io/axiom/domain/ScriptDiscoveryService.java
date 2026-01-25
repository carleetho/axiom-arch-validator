package io.axiom.domain;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Service to discover deterministic scripts in the repository.
 */
public class ScriptDiscoveryService {

    private static final String SCRIPTS_DIR = "scripts";
    private static final List<String> SCRIPT_EXTENSIONS = List.of(".sh", ".py", ".js", ".rb");

    /**
     * Finds all executable scripts in the project's scripts directory.
     * 
     * @param projectRoot The root directory of the project
     * @return List of paths to scripts
     * @throws IOException If directory access fails
     */
    public List<Path> discoverScripts(Path projectRoot) throws IOException {
        Path scriptsPath = projectRoot.resolve(SCRIPTS_DIR);
        if (!Files.exists(scriptsPath) || !Files.isDirectory(scriptsPath)) {
            return Collections.emptyList();
        }

        try (Stream<Path> walk = Files.walk(scriptsPath)) {
            return walk.filter(Files::isRegularFile)
                    .filter(this::isScriptFile)
                    .collect(Collectors.toList());
        }
    }

    private boolean isScriptFile(Path path) {
        String fileName = path.getFileName().toString();
        return SCRIPT_EXTENSIONS.stream().anyMatch(fileName::endsWith);
    }
}
