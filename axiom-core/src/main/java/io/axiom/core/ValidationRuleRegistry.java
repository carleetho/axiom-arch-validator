package io.axiom.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Registry for validation rules that enables dynamic registration and
 * execution of validation rules.
 */
public final class ValidationRuleRegistry {

    private static final Logger LOGGER = Logger.getLogger(
            ValidationRuleRegistry.class.getName());

    /** Map of rule names to validation rule implementations. */
    private final Map<String, ValidationRule> rules;

    /**
     * Creates a new ValidationRuleRegistry.
     */
    public ValidationRuleRegistry() {
        this.rules = new ConcurrentHashMap<>();
    }

    /**
     * Registers a validation rule with the registry.
     *
     * @param ruleName name of the rule
     * @param rule validation rule implementation
     * @throws IllegalArgumentException if ruleName or rule is null
     */
    public void register(final String ruleName, final ValidationRule rule) {
        Objects.requireNonNull(ruleName, "Rule name cannot be null");
        Objects.requireNonNull(rule, "Rule cannot be null");
        rules.put(ruleName, rule);
        LOGGER.log(Level.FINE, "Registered validation rule: {0}", ruleName);
    }

    /**
     * Executes a validation rule by name.
     *
     * @param ruleName name of the rule to execute
     * @param module module to validate
     * @param analysis codebase analysis results
     * @return list of violations found, empty list if rule not found or
     *         execution fails
     */
    public List<Violation> execute(
            final String ruleName,
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        final ValidationRule rule = rules.get(ruleName);
        if (rule == null) {
            LOGGER.log(Level.WARNING,
                    "Validation rule not found: {0}", ruleName);
            return Collections.emptyList();
        }

        try {
            return rule.execute(module, analysis);
        } catch (final Exception e) {
            LOGGER.log(Level.SEVERE,
                    "Error executing validation rule: " + ruleName, e);
            return Collections.emptyList();
        }
    }

    /**
     * Executes all registered validation rules.
     *
     * @param module module to validate
     * @param analysis codebase analysis results
     * @return list of all violations found across all rules
     */
    public List<Violation> executeAll(
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        final List<Violation> allViolations = new ArrayList<>();
        for (final Map.Entry<String, ValidationRule> entry : rules.entrySet()) {
            final String ruleName = entry.getKey();
            final List<Violation> violations = execute(ruleName, module, analysis);
            allViolations.addAll(violations);
        }
        return allViolations;
    }

    /**
     * Gets the number of registered rules.
     *
     * @return number of registered rules
     */
    public int getRuleCount() {
        return rules.size();
    }

    /**
     * Checks if a rule is registered.
     *
     * @param ruleName name of the rule
     * @return true if rule is registered, false otherwise
     */
    public boolean isRegistered(final String ruleName) {
        return rules.containsKey(ruleName);
    }

    /**
     * Gets an unmodifiable view of all registered rule names.
     *
     * @return list of registered rule names
     */
    public List<String> getRegisteredRuleNames() {
        return List.copyOf(rules.keySet());
    }
}
