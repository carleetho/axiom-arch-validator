package io.axiom.core.rules;

import io.axiom.core.CodebaseAnalysis;
import io.axiom.core.Roadmap;
import io.axiom.core.ValidationRule;
import io.axiom.core.Violation;
import java.util.ArrayList;
import java.util.List;

/**
 * Validation rule that checks if required services exist in the codebase.
 */
public final class ServiceExistsRule implements ValidationRule {

    /** Rule name identifier. */
    private static final String RULE_NAME = "service_exists";

    @Override
    public String getName() {
        return RULE_NAME;
    }

    @Override
    public List<Violation> execute(
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        final List<Violation> violations = new ArrayList<>();
        final List<String> services = analysis.getServices();

        // For MVP: Check if module requires services and if any exist
        if (services.isEmpty()) {
            violations.add(new Violation(
                    RULE_NAME,
                    module.getName(),
                    "No services found in module: " + module.getName(),
                    null));
        }

        return violations;
    }
}
