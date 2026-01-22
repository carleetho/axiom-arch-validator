package io.axiom.core.rules;

import io.axiom.core.CodebaseAnalysis;
import io.axiom.core.Roadmap;
import io.axiom.core.ValidationRule;
import io.axiom.core.Violation;
import java.util.ArrayList;
import java.util.List;

/**
 * Validation rule that checks if required relationships exist in the
 * codebase.
 */
public final class RelationshipExistsRule implements ValidationRule {

    /** Rule name identifier. */
    private static final String RULE_NAME = "relationship_exists";

    @Override
    public String getName() {
        return RULE_NAME;
    }

    @Override
    public List<Violation> execute(
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        final List<Violation> violations = new ArrayList<>();
        final List<String> relationships = analysis.getRelationships();

        // For MVP: Check if module requires relationships and if any exist
        if (relationships.isEmpty()) {
            violations.add(new Violation(
                    RULE_NAME,
                    module.getName(),
                    "No relationships found in module: " + module.getName(),
                    null));
        }

        return violations;
    }
}
