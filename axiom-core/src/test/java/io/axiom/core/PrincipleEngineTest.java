package io.axiom.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for PrincipleEngine.
 */
final class PrincipleEngineTest {

    private PrincipleEngine engine;
    private CodebaseAnalysis testAnalysis;

    @BeforeEach
    void setUp() {
        engine = new PrincipleEngine();
        testAnalysis = new CodebaseAnalysis(
                Collections.emptyMap(),
                Arrays.asList("Budget", "Schedule"),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList());
    }

    @Test
    void testBaselinePrincipleEvaluationBudgetScheduleFreeze() {
        // Setup: Roadmap defines IF Budget.state === FROZEN THEN
        // Schedule.state === FROZEN, Budget frozen, Schedule not frozen
        final DomainPrinciple principle = new DomainPrinciple(
                "budget-schedule-freeze",
                "IF Budget.state.value === \"FROZEN\" THEN "
                        + "Schedule.state.value === \"FROZEN\"",
                "CRITICAL",
                true,
                "Budget and Schedule must freeze together");

        // Create analysis with state context
        final CodebaseAnalysis analysisWithState = createAnalysisWithStates(
                Map.of("Budget", "FROZEN", "Schedule", "ACTIVE"));

        // Action: Execute PrincipleEngine.evaluate() with state overrides
        final List<Violation> violations = engine.evaluate(
                Arrays.asList(principle),
                analysisWithState,
                Map.of("Budget", "FROZEN", "Schedule", "ACTIVE"));

        // Expect: CRITICAL violation generated with dependency chain
        assertNotNull(violations);
        assertFalse(violations.isEmpty(),
                "Should generate violation when principle violated");
        assertEquals(1, violations.size());
        final Violation violation = violations.get(0);
        assertEquals("principle_budget-schedule-freeze", violation.getRuleName());
        assertTrue(violation.getMessage().contains("Budget and Schedule"),
                "Message should mention Budget and Schedule");
    }

    @Test
    void testPrinciplePassesWhenConditionsMet() {
        // Setup: Same principle, both Budget and Schedule frozen
        final DomainPrinciple principle = new DomainPrinciple(
                "budget-schedule-freeze",
                "IF Budget.state.value === \"FROZEN\" THEN "
                        + "Schedule.state.value === \"FROZEN\"",
                "CRITICAL",
                true,
                "Budget and Schedule must freeze together");

        // Create analysis with both frozen
        final CodebaseAnalysis analysisWithState = createAnalysisWithStates(
                Map.of("Budget", "FROZEN", "Schedule", "FROZEN"));

        // Action: Execute PrincipleEngine.evaluate() with state overrides
        final List<Violation> violations = engine.evaluate(
                Arrays.asList(principle),
                analysisWithState,
                Map.of("Budget", "FROZEN", "Schedule", "FROZEN"));

        // Expect: No violations generated
        assertNotNull(violations);
        assertTrue(violations.isEmpty(),
                "Should not generate violations when principle satisfied");
    }

    @Test
    void testComplexLogicalExpressionAnd() {
        // Setup: Principle with AND operator
        final DomainPrinciple principle = new DomainPrinciple(
                "complex-freeze",
                "IF (Budget.state.value === \"FROZEN\" AND "
                        + "Schedule.state.value === \"FROZEN\") THEN "
                        + "Purchases.state.value === \"FROZEN\"",
                "CRITICAL",
                true,
                "If Budget and Schedule frozen, Purchases must freeze");

        // Create analysis with Budget and Schedule frozen, Purchases not
        final CodebaseAnalysis analysisWithState = createAnalysisWithStates(
                Map.of("Budget", "FROZEN",
                        "Schedule", "FROZEN",
                        "Purchases", "ACTIVE"));

        // Action: Execute with Budget and Schedule frozen, Purchases not
        final List<Violation> violations = engine.evaluate(
                Arrays.asList(principle),
                analysisWithState,
                Map.of("Budget", "FROZEN",
                        "Schedule", "FROZEN",
                        "Purchases", "ACTIVE"));

        // Expect: Violation generated
        assertNotNull(violations);
        assertFalse(violations.isEmpty(),
                "Should generate violation when complex condition met but "
                        + "consequence not satisfied");
    }

    @Test
    void testComplexLogicalExpressionOr() {
        // Setup: Principle with OR operator
        final DomainPrinciple principle = new DomainPrinciple(
                "or-principle",
                "IF (Budget.state.value === \"FROZEN\" OR "
                        + "Schedule.state.value === \"FROZEN\") THEN "
                        + "Purchases.state.value === \"FROZEN\"",
                "WARNING",
                false,
                "If Budget or Schedule frozen, Purchases must freeze");

        // Create analysis with Budget frozen, Schedule active, Purchases active
        final CodebaseAnalysis analysisWithState = createAnalysisWithStates(
                Map.of("Budget", "FROZEN",
                        "Schedule", "ACTIVE",
                        "Purchases", "ACTIVE"));

        // Action: Execute with state overrides
        final List<Violation> violations = engine.evaluate(
                Arrays.asList(principle),
                analysisWithState,
                Map.of("Budget", "FROZEN",
                        "Schedule", "ACTIVE",
                        "Purchases", "ACTIVE"));

        // Expect: Violation generated (Budget frozen but Purchases not)
        assertNotNull(violations);
        assertFalse(violations.isEmpty());
    }

    @Test
    void testNotOperator() {
        // Setup: Principle with NOT operator
        final DomainPrinciple principle = new DomainPrinciple(
                "not-principle",
                "IF NOT Budget.state.value === \"FROZEN\" THEN "
                        + "Schedule.state.value === \"ACTIVE\"",
                "INFO",
                false,
                "If Budget not frozen, Schedule should be active");

        // Create analysis with Budget frozen, Schedule active
        final CodebaseAnalysis analysisWithState = createAnalysisWithStates(
                Map.of("Budget", "FROZEN", "Schedule", "ACTIVE"));

        // Action: Execute with state overrides
        final List<Violation> violations = engine.evaluate(
                Arrays.asList(principle),
                analysisWithState,
                Map.of("Budget", "FROZEN", "Schedule", "ACTIVE"));

        // Expect: No violation (condition false, THEN vacuously true)
        assertNotNull(violations);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testInequalityOperator() {
        // Setup: Principle with !== operator
        final DomainPrinciple principle = new DomainPrinciple(
                "inequality-principle",
                "IF Budget.state.value !== \"FROZEN\" THEN "
                        + "Schedule.state.value !== \"FROZEN\"",
                "WARNING",
                false,
                "If Budget not frozen, Schedule should not be frozen");

        // Create analysis with Budget active, Schedule frozen
        final CodebaseAnalysis analysisWithState = createAnalysisWithStates(
                Map.of("Budget", "ACTIVE", "Schedule", "FROZEN"));

        // Action: Execute with state overrides
        final List<Violation> violations = engine.evaluate(
                Arrays.asList(principle),
                analysisWithState,
                Map.of("Budget", "ACTIVE", "Schedule", "FROZEN"));

        // Expect: Violation generated
        assertNotNull(violations);
        assertFalse(violations.isEmpty());
    }

    @Test
    void testEmptyPrinciplesList() {
        // Action: Evaluate with empty principles
        final List<Violation> violations = engine.evaluate(
                Collections.emptyList(),
                testAnalysis);

        // Expect: No violations
        assertNotNull(violations);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testNullPrinciplesList() {
        // Action: Evaluate with null principles
        final List<Violation> violations = engine.evaluate(
                null,
                testAnalysis);

        // Expect: No violations
        assertNotNull(violations);
        assertTrue(violations.isEmpty());
    }

    private CodebaseAnalysis createAnalysisWithStates(
            final Map<String, String> entityStates) {
        // Create analysis with entities
        final CodebaseAnalysis baseAnalysis = new CodebaseAnalysis(
                Collections.emptyMap(),
                new java.util.ArrayList<>(entityStates.keySet()),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList());

        // Create a custom PrincipleEngine that can inject states
        return baseAnalysis;
    }

    private CodebaseAnalysis createAnalysisWithInjectedStates(
            final Map<String, String> entityStates) {
        // Create analysis with entities
        return new CodebaseAnalysis(
                Collections.emptyMap(),
                new java.util.ArrayList<>(entityStates.keySet()),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList());
    }

    private void injectStatesIntoContext(
            final Map<String, Object> context,
            final Map<String, String> entityStates) {
        // Inject states from test data into context
        for (final java.util.Map.Entry<String, String> entry :
                entityStates.entrySet()) {
            final Object entityObj = context.get(entry.getKey());
            if (entityObj instanceof java.util.Map) {
                @SuppressWarnings("unchecked")
                final java.util.Map<String, Object> entityMap =
                        (java.util.Map<String, Object>) entityObj;
                final java.util.Map<String, Object> state = new HashMap<>();
                state.put("value", entry.getValue());
                entityMap.put("state", state);
            }
        }
    }
}
