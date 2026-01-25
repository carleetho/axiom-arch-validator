package io.axiom.core.exception;

/**
 * Base class for all AXIOM specific exceptions.
 */
public abstract class AxiomException extends RuntimeException {
    private final int exitCode;
    private final String suggestion;

    protected AxiomException(String message, int exitCode, String suggestion) {
        super(message);
        this.exitCode = exitCode;
        this.suggestion = suggestion;
    }

    protected AxiomException(String message, Throwable cause, int exitCode, String suggestion) {
        super(message, cause);
        this.exitCode = exitCode;
        this.suggestion = suggestion;
    }

    public int getExitCode() {
        return exitCode;
    }

    public String getSuggestion() {
        return suggestion;
    }
}
