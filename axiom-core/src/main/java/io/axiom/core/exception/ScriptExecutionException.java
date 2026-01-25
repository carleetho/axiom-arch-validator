package io.axiom.core.exception;

public class ScriptExecutionException extends AxiomException {
    public ScriptExecutionException(String scriptName, int exitCode) {
        super("Script execution failed: " + scriptName + " (exit code: " + exitCode + ")", 0,
                "Check .axiom/logs/ for detailed script output");
    }
}
