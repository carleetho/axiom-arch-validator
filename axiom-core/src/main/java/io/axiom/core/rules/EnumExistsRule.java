package io.axiom.core.rules;

import io.axiom.core.CodebaseAnalysis;
import io.axiom.core.Roadmap;
import io.axiom.core.ValidationRule;
import io.axiom.core.Violation;
import java.util.ArrayList;
import java.util.List;

/**
 * Validation rule that checks if required enums exist in the codebase.
 */
public final class EnumExistsRule implements ValidationRule {

    /** Rule name identifier. */
    private static final String RULE_NAME = "enum_exists";

    @Override
    public String getName() {
        return RULE_NAME;
    }

    @Override
    public List<Violation> execute(
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        final List<Violation> violations = new ArrayList<>();
        final List<String> enums = analysis.getEnums();

        // For MVP: Check if module requires enums and if any exist
        if (enums.isEmpty()) {
            violations.add(new Violation(
                    RULE_NAME,
                    module.getName(),
                    "No enums found in module: " + module.getName(),
                    null));
        }

        return violations;
    }
}
