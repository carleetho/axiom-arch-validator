package io.axiom.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Engine for evaluating domain-specific principles against codebase analysis.
 */
public final class PrincipleEngine {

    /**
     * Evaluates domain principles against codebase analysis.
     *
     * @param principles list of domain principles to evaluate
     * @param analysis codebase analysis results
     * @return list of violations found
     */
    public List<Violation> evaluate(
            final List<DomainPrinciple> principles,
            final CodebaseAnalysis analysis) {
        return evaluate(principles, analysis, null);
    }

    /**
     * Evaluates domain principles against codebase analysis with optional
     * state overrides for testing.
     *
     * @param principles list of domain principles to evaluate
     * @param analysis codebase analysis results
     * @param stateOverrides optional map of entity names to state values
     * @return list of violations found
     */
    public List<Violation> evaluate(
            final List<DomainPrinciple> principles,
            final CodebaseAnalysis analysis,
            final Map<String, String> stateOverrides) {
        final List<Violation> violations = new ArrayList<>();

        if (principles == null || principles.isEmpty()) {
            return violations;
        }

        // Build context from analysis for expression evaluation
        final Map<String, Object> context = buildContext(analysis);
        
        // Apply state overrides if provided (for testing)
        if (stateOverrides != null) {
            applyStateOverrides(context, stateOverrides);
        }

        for (final DomainPrinciple principle : principles) {
            try {
                final LogicalExpression expression = new LogicalExpression(
                        principle.getExpression());
                final boolean result = expression.evaluate(context);

                if (!result) {
                    // Principle violated - generate violation
                    final Violation violation = createViolation(
                            principle, analysis, context);
                    violations.add(violation);
                }
            } catch (final LogicalExpression.ExpressionException e) {
                // Log error and continue with other principles
                // Generate a violation for the expression error
                violations.add(new Violation(
                        "principle_engine",
                        "unknown",
                        "Failed to evaluate principle '" + principle.getId()
                                + "': " + e.getMessage(),
                        null));
            }
        }

        return violations;
    }

    /**
     * Builds evaluation context from codebase analysis.
     * Protected for testing purposes.
     *
     * @param analysis codebase analysis
     * @return evaluation context
     */
    protected Map<String, Object> buildContext(
            final CodebaseAnalysis analysis) {
        final Map<String, Object> context = new HashMap<>();

        // Add entities as context variables
        for (final String entity : analysis.getEntities()) {
            context.put(entity, createEntityContext(entity, analysis));
        }

        // Add services as context variables
        for (final String service : analysis.getServices()) {
            context.put(service, createServiceContext(service, analysis));
        }

        // Add state machines as context variables
        for (final String stateMachine : analysis.getStateMachines()) {
            context.put(stateMachine,
                    createStateMachineContext(stateMachine, analysis));
        }

        return context;
    }

    private Map<String, Object> createEntityContext(
            final String entityName,
            final CodebaseAnalysis analysis) {
        final Map<String, Object> entityContext = new HashMap<>();
        entityContext.put("exists", true);
        entityContext.put("name", entityName);
        // For MVP: Extract state from compilation units if available
        // In full implementation, would parse state from code
        final Map<String, Object> state = new HashMap<>();
        state.put("value", "UNKNOWN"); // Default state
        entityContext.put("state", state);
        return entityContext;
    }

    private Map<String, Object> createServiceContext(
            final String serviceName,
            final CodebaseAnalysis analysis) {
        final Map<String, Object> serviceContext = new HashMap<>();
        serviceContext.put("exists", true);
        serviceContext.put("name", serviceName);
        return serviceContext;
    }

    private Map<String, Object> createStateMachineContext(
            final String stateMachineName,
            final CodebaseAnalysis analysis) {
        final Map<String, Object> smContext = new HashMap<>();
        smContext.put("exists", true);
        smContext.put("name", stateMachineName);
        return smContext;
    }

    private Violation createViolation(
            final DomainPrinciple principle,
            final CodebaseAnalysis analysis,
            final Map<String, Object> context) {
        final String message = principle.getMessage() != null
                ? principle.getMessage()
                : "Principle violation: " + principle.getExpression();

        // Build dependency chain description
        final String dependencyChain = buildDependencyChain(
                principle, context);

        final String fullMessage = dependencyChain != null
                ? message + " (" + dependencyChain + ")"
                : message;

        return new Violation(
                "principle_" + principle.getId(),
                "unknown", // Module name - would be determined from roadmap
                fullMessage,
                null);
    }

    private String buildDependencyChain(
            final DomainPrinciple principle,
            final Map<String, Object> context) {
        // For MVP: Simple dependency chain extraction
        // In full implementation, would parse expression to extract
        // dependency relationships
        final String expression = principle.getExpression();
        if (expression.contains("THEN")) {
            // Extract entities/objects mentioned in expression
            final List<String> mentioned = extractMentionedEntities(
                    expression, context);
            if (mentioned.size() >= 2) {
                return String.join(" → ", mentioned);
            }
        }
        return null;
    }

    private List<String> extractMentionedEntities(
            final String expression,
            final Map<String, Object> context) {
        final List<String> mentioned = new ArrayList<>();
        for (final String key : context.keySet()) {
            if (expression.contains(key)) {
                mentioned.add(key);
            }
        }
        return mentioned;
    }

    private void applyStateOverrides(
            final Map<String, Object> context,
            final Map<String, String> stateOverrides) {
        for (final Map.Entry<String, String> entry :
                stateOverrides.entrySet()) {
            final Object entityObj = context.get(entry.getKey());
            if (entityObj instanceof Map) {
                @SuppressWarnings("unchecked")
                final Map<String, Object> entityMap =
                        (Map<String, Object>) entityObj;
                final Map<String, Object> state = new HashMap<>();
                state.put("value", entry.getValue());
                entityMap.put("state", state);
            }
        }
    }
}
