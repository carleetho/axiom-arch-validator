package io.axiom.core;

/**
 * Exception thrown when an error occurs while loading a roadmap.
 */
public final class RoadmapLoadException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new RoadmapLoadException.
     *
     * @param message error message
     */
    public RoadmapLoadException(final String message) {
        super(message);
    }

    /**
     * Creates a new RoadmapLoadException.
     *
     * @param message error message
     * @param cause underlying cause
     */
    public RoadmapLoadException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
