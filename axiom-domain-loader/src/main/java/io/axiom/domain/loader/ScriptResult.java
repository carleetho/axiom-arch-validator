package io.axiom.domain.loader;

import java.time.Instant;

/**
 * Metadata and output from a script execution.
 */
public record ScriptResult(
        String scriptName,
        int exitCode,
        String stdout,
        String stderr,
        long durationMs,
        ScriptStatus status,
        Instant timestamp) {
    public static ScriptResult success(String name, String stdout, String stderr, long duration) {
        return new ScriptResult(name, 0, stdout, stderr, duration, ScriptStatus.SUCCESS, Instant.now());
    }

    public static ScriptResult failure(String name, int exitCode, String stdout, String stderr, long duration) {
        return new ScriptResult(name, exitCode, stdout, stderr, duration, ScriptStatus.FAILED, Instant.now());
    }

    public static ScriptResult timeout(String name, long duration) {
        return new ScriptResult(name, -1, "", "Execution timed out after " + duration + "ms", duration,
                ScriptStatus.TIMEOUT, Instant.now());
    }

    public static ScriptResult error(String name, String errorMessage) {
        return new ScriptResult(name, -1, "", errorMessage, 0, ScriptStatus.ERROR, Instant.now());
    }
}
