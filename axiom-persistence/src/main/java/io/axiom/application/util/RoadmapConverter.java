package io.axiom.application.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.axiom.core.Roadmap;
import java.util.Objects;

/**
 * Utility class for converting between persistence Roadmap entities
 * and core Roadmap objects.
 */
public final class RoadmapConverter {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private RoadmapConverter() {
        // Utility class
    }

    /**
     * Converts a persistence Roadmap entity to a core Roadmap object.
     *
     * @param persistenceRoadmap persistence roadmap entity
     * @return core Roadmap object
     * @throws IllegalArgumentException if conversion fails
     */
    public static Roadmap toCoreRoadmap(
            final io.axiom.persistence.entity.Roadmap persistenceRoadmap) {
        Objects.requireNonNull(
                persistenceRoadmap, "Persistence roadmap cannot be null");

        try {
            return OBJECT_MAPPER.readValue(
                    persistenceRoadmap.getContent(), Roadmap.class);
        } catch (final Exception e) {
            throw new IllegalArgumentException(
                    "Failed to convert persistence roadmap to core roadmap: "
                            + e.getMessage(), e);
        }
    }
}
