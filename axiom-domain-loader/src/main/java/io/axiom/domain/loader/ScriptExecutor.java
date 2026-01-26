package io.axiom.domain.loader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Orchestrates external validation script execution.
 */
public class ScriptExecutor {
    private static final Logger LOGGER = Logger.getLogger(ScriptExecutor.class.getName());
    private static final long DEFAULT_TIMEOUT_MINUTES = 5;
    private static final String LOGS_SUBDIR = ".axiom/logs";

    /**
     * Executes all provided scripts in sequence.
     * 
     * @param scripts  List of scripts to execute
     * @param repoRoot Root directory of the repository
     * @param args     Standardized arguments (e.g., "--format", "json")
     * @return List of execution results
     */
    public List<ScriptResult> executeAll(List<ValidationScript> scripts, Path repoRoot, List<String> args) {
        List<ScriptResult> results = new ArrayList<>();
        for (ValidationScript script : scripts) {
            results.add(executeScript(script, repoRoot, args));
        }
        return results;
    }

    /**
     * Executes a single script.
     * 
     * @param script   Metadata of the script to run
     * @param repoRoot Working directory
     * @param args     Arguments to pass
     * @return Result of the execution
     */
    public ScriptResult executeScript(ValidationScript script, Path repoRoot, List<String> args) {
        if (!script.exists() || !script.isExecutable()) {
            LOGGER.warning("Skipping execution: " + script.scriptName() + " (exists=" + script.exists()
                    + ", executable=" + script.isExecutable() + ")");
            return ScriptResult.error(script.scriptName(), "Script is missing or not executable");
        }

        List<String> command = new ArrayList<>();
        if (script.scriptName().endsWith(".sh")) {
            command.add("/bin/bash");
        }
        command.add(script.scriptPath().toAbsolutePath().toString());
        command.addAll(args);

        LOGGER.info("Executing script: " + String.join(" ", command));
        long startTime = System.currentTimeMillis();

        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.directory(repoRoot.toFile());

            Process process = pb.start();

            // Capture output streams
            String stdout = readStream(process.getInputStream());
            String stderr = readStream(process.getErrorStream());

            boolean completed = process.waitFor(DEFAULT_TIMEOUT_MINUTES, TimeUnit.MINUTES);
            long duration = System.currentTimeMillis() - startTime;

            if (!completed) {
                LOGGER.severe("Script timed out: " + script.scriptName());
                process.destroyForcibly();
                ScriptResult result = ScriptResult.timeout(script.scriptName(), duration);
                saveLog(repoRoot, result);
                return result;
            }

            int exitCode = process.exitValue();
            ScriptResult result;
            if (exitCode == 0) {
                result = ScriptResult.success(script.scriptName(), stdout, stderr, duration);
            } else {
                LOGGER.warning("Script failed with exit code " + exitCode + ": " + script.scriptName());
                result = ScriptResult.failure(script.scriptName(), exitCode, stdout, stderr, duration);
            }

            saveLog(repoRoot, result);
            return result;

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Unexpected error executing script: " + script.scriptName(), e);
            return ScriptResult.error(script.scriptName(), "Execution Error: " + e.getMessage());
        }
    }

    private String readStream(InputStream is) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            return reader.lines().collect(Collectors.joining(System.lineSeparator()));
        }
    }

    private void saveLog(Path repoRoot, ScriptResult result) {
        try {
            Path logsDir = repoRoot.resolve(LOGS_SUBDIR);
            Files.createDirectories(logsDir);

            String timestamp = result.timestamp().toString().replace(":", "-");
            String logFileName = String.format("script-output-%s-%s.log", result.scriptName(), timestamp);
            Path logFile = logsDir.resolve(logFileName);

            StringBuilder logContent = new StringBuilder();
            logContent.append("Script: ").append(result.scriptName()).append("\n");
            logContent.append("Status: ").append(result.status()).append("\n");
            logContent.append("Exit Code: ").append(result.exitCode()).append("\n");
            logContent.append("Duration: ").append(result.durationMs()).append("ms\n");
            logContent.append("\n--- STDOUT ---\n").append(result.stdout());
            logContent.append("\n--- STDERR ---\n").append(result.stderr());

            Files.writeString(logFile, logContent.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Failed to save script output log for " + result.scriptName(), e);
        }
    }
}
