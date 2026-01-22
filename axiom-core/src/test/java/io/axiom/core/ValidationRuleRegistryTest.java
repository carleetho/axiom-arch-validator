package io.axiom.core;

import io.axiom.core.rules.EntityExistsRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for ValidationRuleRegistry.
 */
final class ValidationRuleRegistryTest {

    private ValidationRuleRegistry registry;
    private Roadmap.Module testModule;
    private CodebaseAnalysis emptyAnalysis;
    private CodebaseAnalysis analysisWithEntities;

    @BeforeEach
    void setUp() {
        registry = new ValidationRuleRegistry();
        testModule = new Roadmap.Module(
                "domain",
                "src/main/java/com/budgetpro/domain/**",
                "Domain layer");

        emptyAnalysis = new CodebaseAnalysis(
                Collections.emptyMap(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList());

        analysisWithEntities = new CodebaseAnalysis(
                Collections.emptyMap(),
                List.of("Budget", "Project"),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList());
    }

    @Test
    void testExecuteEntityExistsRuleSuccessfully() {
        // Setup: Register entity_exists rule
        registry.register("entity_exists", new EntityExistsRule());

        // Action: Execute rule with analysis containing entities
        final List<Violation> violations = registry.execute(
                "entity_exists",
                testModule,
                analysisWithEntities);

        // Expect: No violations returned
        assertNotNull(violations);
        assertTrue(violations.isEmpty(),
                "Should have no violations when entities exist");
    }

    @Test
    void testExecuteEntityExistsRuleWithNoEntities() {
        // Setup: Register entity_exists rule
        registry.register("entity_exists", new EntityExistsRule());

        // Action: Execute rule with empty analysis
        final List<Violation> violations = registry.execute(
                "entity_exists",
                testModule,
                emptyAnalysis);

        // Expect: Violations returned
        assertNotNull(violations);
        assertFalse(violations.isEmpty(),
                "Should have violations when no entities exist");
        assertEquals(1, violations.size());
        assertEquals("entity_exists", violations.get(0).getRuleName());
    }

    @Test
    void testRuleFailureIsolation() {
        // Setup: Register rule that throws RuntimeException
        final ValidationRule failingRule = new ValidationRule() {
            @Override
            public List<Violation> execute(
                    final Roadmap.Module module,
                    final CodebaseAnalysis analysis) {
                throw new RuntimeException("Test exception");
            }

            @Override
            public String getName() {
                return "failing_rule";
            }
        };

        registry.register("failing_rule", failingRule);
        registry.register("entity_exists", new EntityExistsRule());

        // Action: Execute all rules
        final List<Violation> violations = registry.executeAll(
                testModule,
                analysisWithEntities);

        // Expect: Other rules execute successfully, failing rule doesn't crash
        assertNotNull(violations);
        // EntityExistsRule should execute successfully (no violations)
        assertTrue(violations.isEmpty(),
                "Non-failing rules should execute successfully");
    }

    @Test
    void testRegistrySupportsCustomRuleRegistration() {
        // Setup: Create custom ValidationRule implementation
        final ValidationRule customRule = new ValidationRule() {
            @Override
            public List<Violation> execute(
                    final Roadmap.Module module,
                    final CodebaseAnalysis analysis) {
                return List.of(new Violation(
                        "custom_rule",
                        module.getName(),
                        "Custom rule violation",
                        null));
            }

            @Override
            public String getName() {
                return "custom_rule";
            }
        };

        // Action: Register custom rule, execute via registry
        registry.register("custom_rule", customRule);
        final List<Violation> violations = registry.execute(
                "custom_rule",
                testModule,
                emptyAnalysis);

        // Expect: Custom rule executes successfully
        assertNotNull(violations);
        assertEquals(1, violations.size());
        assertEquals("custom_rule", violations.get(0).getRuleName());
        assertEquals("Custom rule violation", violations.get(0).getMessage());
    }

    @Test
    void testExecuteNonExistentRule() {
        // Action: Execute rule that doesn't exist
        final List<Violation> violations = registry.execute(
                "nonexistent_rule",
                testModule,
                emptyAnalysis);

        // Expect: Empty list returned
        assertNotNull(violations);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testGetRuleCount() {
        // Setup: Register multiple rules
        registry.register("rule1", new EntityExistsRule());
        registry.register("rule2", new EntityExistsRule());

        // Expect: Correct count
        assertEquals(2, registry.getRuleCount());
    }

    @Test
    void testIsRegistered() {
        // Setup: Register a rule
        registry.register("test_rule", new EntityExistsRule());

        // Expect: Rule is registered
        assertTrue(registry.isRegistered("test_rule"));
        assertFalse(registry.isRegistered("nonexistent_rule"));
    }

    @Test
    void testGetRegisteredRuleNames() {
        // Setup: Register multiple rules
        registry.register("rule1", new EntityExistsRule());
        registry.register("rule2", new EntityExistsRule());

        // Action: Get registered rule names
        final List<String> ruleNames = registry.getRegisteredRuleNames();

        // Expect: All rule names returned
        assertEquals(2, ruleNames.size());
        assertTrue(ruleNames.contains("rule1"));
        assertTrue(ruleNames.contains("rule2"));
    }
}
