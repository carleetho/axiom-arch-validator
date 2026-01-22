package io.axiom.core;

/**
 * Exception thrown when a roadmap fails schema validation.
 */
public final class RoadmapValidationException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new RoadmapValidationException.
     *
     * @param message error message
     */
    public RoadmapValidationException(final String message) {
        super(message);
    }

    /**
     * Creates a new RoadmapValidationException.
     *
     * @param message error message
     * @param cause underlying cause
     */
    public RoadmapValidationException(
            final String message, final Throwable cause) {
        super(message, cause);
    }
}
