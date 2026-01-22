package io.axiom.core.rules;

import io.axiom.core.CodebaseAnalysis;
import io.axiom.core.Roadmap;
import io.axiom.core.ValidationRule;
import io.axiom.core.Violation;
import java.util.ArrayList;
import java.util.List;

/**
 * Validation rule that checks if required state machines exist in the
 * codebase.
 */
public final class StateMachineExistsRule implements ValidationRule {

    /** Rule name identifier. */
    private static final String RULE_NAME = "state_machine_exists";

    @Override
    public String getName() {
        return RULE_NAME;
    }

    @Override
    public List<Violation> execute(
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        final List<Violation> violations = new ArrayList<>();
        final List<String> stateMachines = analysis.getStateMachines();

        // For MVP: Check if module requires state machines and if any exist
        if (stateMachines.isEmpty()) {
            violations.add(new Violation(
                    RULE_NAME,
                    module.getName(),
                    "No state machines found in module: " + module.getName(),
                    null));
        }

        return violations;
    }
}
