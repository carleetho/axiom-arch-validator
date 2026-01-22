package io.axiom.core;

/**
 * Exception thrown when code analysis fails.
 */
public final class AnalysisException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new AnalysisException.
     *
     * @param message error message
     */
    public AnalysisException(final String message) {
        super(message);
    }

    /**
     * Creates a new AnalysisException.
     *
     * @param message error message
     * @param cause underlying cause
     */
    public AnalysisException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
