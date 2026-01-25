package io.axiom.core.report;

/**
 * Represents a single architectural violation found during audit.
 */
public record Violation(
        String type,
        String location,
        String description,
        String severity) {
}
