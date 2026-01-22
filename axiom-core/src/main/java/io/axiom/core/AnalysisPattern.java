package io.axiom.core;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Configuration class for code analysis detection patterns.
 * Defines patterns for detecting entities, services, and other code elements.
 */
public final class AnalysisPattern {

    /** List of annotation patterns for entity detection. */
    private final List<String> entityAnnotations;

    /** List of annotation patterns for service detection. */
    private final List<String> serviceAnnotations;

    /** List of annotation patterns for state machine detection. */
    private final List<String> stateMachineAnnotations;

    /** List of annotation patterns for relationship detection. */
    private final List<String> relationshipAnnotations;

    /** List of annotation patterns for enum detection. */
    private final List<String> enumAnnotations;

    /** List of annotation patterns for reference detection. */
    private final List<String> referenceAnnotations;

    /**
     * Creates a new AnalysisPattern instance.
     *
     * @param entityAnnotations list of entity annotation patterns
     * @param serviceAnnotations list of service annotation patterns
     * @param stateMachineAnnotations list of state machine annotation
     *        patterns
     * @param relationshipAnnotations list of relationship annotation
     *        patterns
     * @param enumAnnotations list of enum annotation patterns
     * @param referenceAnnotations list of reference annotation patterns
     */
    public AnalysisPattern(
            final List<String> entityAnnotations,
            final List<String> serviceAnnotations,
            final List<String> stateMachineAnnotations,
            final List<String> relationshipAnnotations,
            final List<String> enumAnnotations,
            final List<String> referenceAnnotations) {
        this.entityAnnotations = Collections.unmodifiableList(
                Objects.requireNonNull(entityAnnotations,
                        "Entity annotations cannot be null"));
        this.serviceAnnotations = Collections.unmodifiableList(
                Objects.requireNonNull(serviceAnnotations,
                        "Service annotations cannot be null"));
        this.stateMachineAnnotations = Collections.unmodifiableList(
                Objects.requireNonNull(stateMachineAnnotations,
                        "State machine annotations cannot be null"));
        this.relationshipAnnotations = Collections.unmodifiableList(
                Objects.requireNonNull(relationshipAnnotations,
                        "Relationship annotations cannot be null"));
        this.enumAnnotations = Collections.unmodifiableList(
                Objects.requireNonNull(enumAnnotations,
                        "Enum annotations cannot be null"));
        this.referenceAnnotations = Collections.unmodifiableList(
                Objects.requireNonNull(referenceAnnotations,
                        "Reference annotations cannot be null"));
    }

    /**
     * Gets the list of entity annotation patterns.
     *
     * @return list of entity annotation patterns
     */
    public List<String> getEntityAnnotations() {
        return entityAnnotations;
    }

    /**
     * Gets the list of service annotation patterns.
     *
     * @return list of service annotation patterns
     */
    public List<String> getServiceAnnotations() {
        return serviceAnnotations;
    }

    /**
     * Gets the list of state machine annotation patterns.
     *
     * @return list of state machine annotation patterns
     */
    public List<String> getStateMachineAnnotations() {
        return stateMachineAnnotations;
    }

    /**
     * Gets the list of relationship annotation patterns.
     *
     * @return list of relationship annotation patterns
     */
    public List<String> getRelationshipAnnotations() {
        return relationshipAnnotations;
    }

    /**
     * Gets the list of enum annotation patterns.
     *
     * @return list of enum annotation patterns
     */
    public List<String> getEnumAnnotations() {
        return enumAnnotations;
    }

    /**
     * Gets the list of reference annotation patterns.
     *
     * @return list of reference annotation patterns
     */
    public List<String> getReferenceAnnotations() {
        return referenceAnnotations;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final AnalysisPattern that = (AnalysisPattern) obj;
        return Objects.equals(entityAnnotations, that.entityAnnotations)
                && Objects.equals(serviceAnnotations, that.serviceAnnotations)
                && Objects.equals(stateMachineAnnotations,
                        that.stateMachineAnnotations)
                && Objects.equals(relationshipAnnotations,
                        that.relationshipAnnotations)
                && Objects.equals(enumAnnotations, that.enumAnnotations)
                && Objects.equals(referenceAnnotations,
                        that.referenceAnnotations);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entityAnnotations, serviceAnnotations,
                stateMachineAnnotations, relationshipAnnotations,
                enumAnnotations, referenceAnnotations);
    }

    @Override
    public String toString() {
        return "AnalysisPattern{"
                + "entityAnnotations=" + entityAnnotations.size()
                + ", serviceAnnotations=" + serviceAnnotations.size()
                + ", stateMachineAnnotations=" + stateMachineAnnotations.size()
                + ", relationshipAnnotations=" + relationshipAnnotations.size()
                + ", enumAnnotations=" + enumAnnotations.size()
                + ", referenceAnnotations=" + referenceAnnotations.size()
                + '}';
    }
}
