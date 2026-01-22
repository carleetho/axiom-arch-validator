package io.axiom.core;

import io.axiom.core.rules.EntityExistsRule;
import io.axiom.core.rules.EnumExistsRule;
import io.axiom.core.rules.ReferenceExistsRule;
import io.axiom.core.rules.RelationshipExistsRule;
import io.axiom.core.rules.ServiceExistsRule;
import io.axiom.core.rules.StateMachineExistsRule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Validation engine that executes validation rules against a roadmap and
 * codebase analysis.
 */
public final class ValidationEngine {

    private final ValidationRuleRegistry registry;
    private final PrincipleEngine principleEngine;

    /**
     * Creates a new ValidationEngine with built-in rules registered.
     */
    public ValidationEngine() {
        this.registry = new ValidationRuleRegistry();
        this.principleEngine = new PrincipleEngine();
        registerBuiltInRules();
    }

    /**
     * Creates a new ValidationEngine with a custom registry.
     *
     * @param registry validation rule registry
     */
    public ValidationEngine(final ValidationRuleRegistry registry) {
        this.registry = registry;
        this.principleEngine = new PrincipleEngine();
    }

    /**
     * Validates a roadmap against codebase analysis.
     *
     * @param roadmap roadmap to validate against
     * @param analysis codebase analysis results
     * @return list of all violations found
     */
    public List<Violation> validate(
            final Roadmap roadmap,
            final CodebaseAnalysis analysis) {
        return validate(roadmap, analysis, Collections.emptyList());
    }

    /**
     * Validates a roadmap against codebase analysis with domain principles.
     *
     * @param roadmap roadmap to validate against
     * @param analysis codebase analysis results
     * @param principles list of domain principles to evaluate
     * @return list of all violations found
     */
    public List<Violation> validate(
            final Roadmap roadmap,
            final CodebaseAnalysis analysis,
            final List<DomainPrinciple> principles) {
        final List<Violation> allViolations = new ArrayList<>();

        // Validate modules using rules
        for (final Roadmap.Module module : roadmap.getModules()) {
            final List<Violation> moduleViolations = validateModule(
                    module, analysis);
            allViolations.addAll(moduleViolations);
        }

        // Evaluate domain principles
        if (principles != null && !principles.isEmpty()) {
            final List<Violation> principleViolations = principleEngine.evaluate(
                    principles, analysis);
            allViolations.addAll(principleViolations);
        }

        return allViolations;
    }

    /**
     * Validates a single module against codebase analysis.
     *
     * @param module module to validate
     * @param analysis codebase analysis results
     * @return list of violations found for this module
     */
    public List<Violation> validateModule(
            final Roadmap.Module module,
            final CodebaseAnalysis analysis) {
        // Execute all registered rules for this module
        return registry.executeAll(module, analysis);
    }

    /**
     * Gets the validation rule registry.
     *
     * @return validation rule registry
     */
    public ValidationRuleRegistry getRegistry() {
        return registry;
    }

    /**
     * Gets the principle engine.
     *
     * @return principle engine
     */
    public PrincipleEngine getPrincipleEngine() {
        return principleEngine;
    }

    private void registerBuiltInRules() {
        registry.register("entity_exists", new EntityExistsRule());
        registry.register("service_exists", new ServiceExistsRule());
        registry.register("state_machine_exists", new StateMachineExistsRule());
        registry.register("relationship_exists", new RelationshipExistsRule());
        registry.register("enum_exists", new EnumExistsRule());
        registry.register("reference_exists", new ReferenceExistsRule());
    }
}
