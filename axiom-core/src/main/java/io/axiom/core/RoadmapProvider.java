package io.axiom.core;

/**
 * Provider interface for loading roadmaps from various sources.
 * Enables domain-agnostic validation by treating roadmaps as input parameters
 * rather than hardcoded logic.
 */
public interface RoadmapProvider {

    /**
     * Loads a roadmap by its identifier.
     *
     * @param roadmapId unique identifier of the roadmap to load
     * @return loaded roadmap instance
     * @throws RoadmapNotFoundException if the roadmap with the given ID
     *         cannot be found
     * @throws RoadmapValidationException if the roadmap fails schema
     *         validation
     * @throws RoadmapLoadException if an error occurs while loading the
     *         roadmap
     */
    Roadmap loadRoadmap(String roadmapId) throws RoadmapNotFoundException,
            RoadmapValidationException, RoadmapLoadException;

    /**
     * Validates a roadmap against its schema.
     *
     * @param roadmap roadmap to validate
     * @throws RoadmapValidationException if the roadmap fails validation
     */
    void validateSchema(Roadmap roadmap) throws RoadmapValidationException;
}
