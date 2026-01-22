package io.axiom.application.exception;

/**
 * Exception thrown when a project is not found.
 */
public final class ProjectNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new ProjectNotFoundException.
     *
     * @param message error message
     */
    public ProjectNotFoundException(final String message) {
        super(message);
    }

    /**
     * Creates a new ProjectNotFoundException.
     *
     * @param message error message
     * @param cause underlying cause
     */
    public ProjectNotFoundException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
