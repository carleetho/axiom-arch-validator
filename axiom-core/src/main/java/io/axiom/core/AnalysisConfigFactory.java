package io.axiom.core;

import java.util.Arrays;
import java.util.List;

/**
 * Factory for creating default analysis configurations.
 */
public final class AnalysisConfigFactory {

    private AnalysisConfigFactory() {
        // Utility class
    }

    /**
     * Creates a default Java/Spring analysis configuration.
     * Uses standard Spring annotations for detection.
     *
     * @return default Java/Spring analysis configuration
     */
    public static AnalysisConfig createDefaultJavaSpringConfig() {
        final AnalysisPattern patterns = new AnalysisPattern(
                // Entity annotations
                Arrays.asList("Entity", "jakarta.persistence.Entity",
                        "javax.persistence.Entity"),
                // Service annotations
                Arrays.asList("Service", "org.springframework.stereotype.Service"),
                // State machine annotations
                Arrays.asList("StateMachine", "StateMachineConfig"),
                // Relationship annotations
                Arrays.asList("OneToMany", "ManyToOne", "OneToOne", "ManyToMany",
                        "jakarta.persistence.OneToMany",
                        "jakarta.persistence.ManyToOne",
                        "jakarta.persistence.OneToOne",
                        "jakarta.persistence.ManyToMany",
                        "javax.persistence.OneToMany",
                        "javax.persistence.ManyToOne",
                        "javax.persistence.OneToOne",
                        "javax.persistence.ManyToMany"),
                // Enum annotations (empty - all enums detected)
                Arrays.asList(),
                // Reference annotations
                Arrays.asList("Reference", "Id", "jakarta.persistence.Id",
                        "javax.persistence.Id"));

        return new AnalysisConfig(patterns, "java");
    }

    /**
     * Creates a custom Java analysis configuration with specified patterns.
     *
     * @param entityAnnotations list of entity annotation patterns
     * @param serviceAnnotations list of service annotation patterns
     * @return custom Java analysis configuration
     */
    public static AnalysisConfig createCustomJavaConfig(
            final List<String> entityAnnotations,
            final List<String> serviceAnnotations) {
        final AnalysisPattern patterns = new AnalysisPattern(
                entityAnnotations,
                serviceAnnotations,
                Arrays.asList(), // state machines
                Arrays.asList(), // relationships
                Arrays.asList(), // enums
                Arrays.asList()); // references

        return new AnalysisConfig(patterns, "java");
    }
}
