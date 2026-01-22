package io.axiom.core;

/**
 * Exception thrown when a requested roadmap cannot be found.
 */
public final class RoadmapNotFoundException extends Exception {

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
    public RoadmapNotFoundException(
            final String message, final Throwable cause) {
        super(message, cause);
    }
}
