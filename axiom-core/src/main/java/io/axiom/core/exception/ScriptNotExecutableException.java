package io.axiom.core.exception;

public class ScriptNotExecutableException extends AxiomException {
    public ScriptNotExecutableException(String scriptPath) {
        super("Script is not executable: " + scriptPath, 0, "Run 'chmod +x " + scriptPath + "'");
    }
}
