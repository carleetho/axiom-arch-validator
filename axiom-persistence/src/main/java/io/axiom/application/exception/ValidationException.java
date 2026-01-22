package io.axiom.application.exception;

/**
 * Exception thrown when validation fails.
 */
public final class ValidationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new ValidationException.
     *
     * @param message error message
     */
    public ValidationException(final String message) {
        super(message);
    }

    /**
     * Creates a new ValidationException.
     *
     * @param message error message
     * @param cause underlying cause
     */
    public ValidationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
