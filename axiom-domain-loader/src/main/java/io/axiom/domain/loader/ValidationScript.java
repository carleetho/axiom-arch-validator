package io.axiom.domain.loader;

import java.nio.file.Path;

/**
 * Represents a discovered validation script and its status.
 */
public record ValidationScript(
        String scriptName,
        Path scriptPath,
        boolean isExecutable,
        boolean exists,
        ScriptType type) {
    public static ValidationScript missing(ScriptType type, Path expectedPath) {
        return new ValidationScript(type.getFileName(), expectedPath, false, false, type);
    }

    public static ValidationScript found(ScriptType type, Path path, boolean isExecutable) {
        return new ValidationScript(type.getFileName(), path, isExecutable, true, type);
    }
}
