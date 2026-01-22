package io.axiom.core.rules;

import io.axiom.core.CodebaseAnalysis;
import io.axiom.core.Roadmap;
import io.axiom.core.ValidationRule;
import io.axiom.core.Violation;
import java.util.ArrayList;
import java.util.List;

/**
 * Validation rule that checks if required entities exist in the codebase.
 */
public final class EntityExistsRule implements ValidationRule {

    /** Rule name identifier. */
    private static final String RULE_NAME = "entity_exists";

    @Override
    public String getName() {
        return RULE_NAME;
    }

    @Override
    public List<Violation> execute(
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        final List<Violation> violations = new ArrayList<>();
        final List<String> entities = analysis.getEntities();

        // For MVP: Check if module requires entities and if any exist
        // In full implementation, this would check against specific entity
        // requirements from roadmap configuration
        if (entities.isEmpty()) {
            violations.add(new Violation(
                    RULE_NAME,
                    module.getName(),
                    "No entities found in module: " + module.getName(),
                    null));
        }

        return violations;
    }
}
