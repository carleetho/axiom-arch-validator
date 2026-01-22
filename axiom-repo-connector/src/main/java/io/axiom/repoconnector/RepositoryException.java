package io.axiom.repoconnector;

/**
 * Exception thrown when repository operations fail.
 */
public final class RepositoryException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new RepositoryException.
     *
     * @param message error message
     */
    public RepositoryException(final String message) {
        super(message);
    }

    /**
     * Creates a new RepositoryException.
     *
     * @param message error message
     * @param cause underlying cause
     */
    public RepositoryException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
