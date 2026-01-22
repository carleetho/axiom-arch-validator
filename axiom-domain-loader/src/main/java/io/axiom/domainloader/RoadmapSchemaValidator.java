package io.axiom.domainloader;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import io.axiom.core.Roadmap;
import io.axiom.core.RoadmapValidationException;
import java.io.InputStream;
import java.util.Set;

/**
 * Validates roadmap instances against a JSON Schema.
 */
public final class RoadmapSchemaValidator {

    private static final String SCHEMA_RESOURCE = "/roadmap-schema.json";
    private final JsonSchema schema;
    private final ObjectMapper objectMapper;

    /**
     * Creates a new RoadmapSchemaValidator.
     *
     * @throws IllegalStateException if the schema resource cannot be loaded
     */
    public RoadmapSchemaValidator() {
        this.objectMapper = new ObjectMapper();
        this.schema = loadSchema();
    }

    /**
     * Validates a roadmap against the schema.
     *
     * @param roadmap roadmap to validate
     * @throws RoadmapValidationException if validation fails
     */
    public void validate(final Roadmap roadmap) throws RoadmapValidationException {
        try {
            final JsonNode roadmapNode = objectMapper.valueToTree(roadmap);
            final Set<ValidationMessage> errors = schema.validate(roadmapNode);

            if (!errors.isEmpty()) {
                final StringBuilder errorMessage = new StringBuilder(
                        "Roadmap validation failed with " + errors.size() + " error(s):");
                for (final ValidationMessage error : errors) {
                    errorMessage.append("\n  - ").append(error.getMessage())
                            .append(" (path: ").append(error.getPath()).append(")");
                }
                throw new RoadmapValidationException(errorMessage.toString());
            }
        } catch (final RoadmapValidationException e) {
            throw e;
        } catch (final Exception e) {
            throw new RoadmapValidationException(
                    "Failed to validate roadmap: " + e.getMessage(), e);
        }
    }

    private JsonSchema loadSchema() {
        try {
            final InputStream schemaStream = getClass().getResourceAsStream(SCHEMA_RESOURCE);
            if (schemaStream == null) {
                throw new IllegalStateException(
                        "Roadmap schema resource not found: " + SCHEMA_RESOURCE);
            }

            final JsonSchemaFactory factory = JsonSchemaFactory.getInstance(
                    SpecVersion.VersionFlag.V7);
            return factory.getSchema(schemaStream);
        } catch (final Exception e) {
            throw new IllegalStateException(
                    "Failed to load roadmap schema: " + e.getMessage(), e);
        }
    }
}
