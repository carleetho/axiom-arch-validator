package io.axiom.application.exception;

/**
 * Exception thrown when a roadmap is not found.
 */
public final class RoadmapNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new RoadmapNotFoundException.
     *
     * @param message error message
     */
    public RoadmapNotFoundException(final String message) {
        super(message);
    }

    /**
     * Creates a new RoadmapNotFoundException.
     *
     * @param message error message
     * @param cause underlying cause
     */
    public RoadmapNotFoundException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
