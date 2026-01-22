package io.axiom.core;

import io.axiom.core.rules.EntityExistsRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for ValidationEngine.
 */
final class ValidationEngineTest {

    private ValidationEngine engine;
    private Roadmap testRoadmap;
    private CodebaseAnalysis testAnalysis;

    @BeforeEach
    void setUp() {
        engine = new ValidationEngine();

        final Roadmap.Module module = new Roadmap.Module(
                "domain",
                "src/main/java/com/budgetpro/domain/**",
                "Domain layer");

        testRoadmap = new Roadmap(
                "test-roadmap",
                "1.0.0",
                "Test Roadmap",
                "Test description",
                List.of(module));

        testAnalysis = new CodebaseAnalysis(
                Collections.emptyMap(),
                List.of("Budget"),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList());
    }

    @Test
    void testValidateRoadmap() {
        // Action: Validate roadmap
        final List<Violation> violations = engine.validate(
                testRoadmap,
                testAnalysis);

        // Expect: Validation completes
        assertNotNull(violations);
    }

    @Test
    void testValidateModule() {
        // Action: Validate single module
        final Roadmap.Module module = testRoadmap.getModules().get(0);
        final List<Violation> violations = engine.validateModule(
                module,
                testAnalysis);

        // Expect: Validation completes
        assertNotNull(violations);
    }

    @Test
    void testValidationEngineRegistersBuiltInRules() {
        // Expect: Built-in rules are registered
        final ValidationRuleRegistry registry = engine.getRegistry();
        assertTrue(registry.isRegistered("entity_exists"));
        assertTrue(registry.isRegistered("service_exists"));
        assertTrue(registry.isRegistered("state_machine_exists"));
        assertTrue(registry.isRegistered("relationship_exists"));
        assertTrue(registry.isRegistered("enum_exists"));
        assertTrue(registry.isRegistered("reference_exists"));
        assertEquals(6, registry.getRuleCount());
    }

    @Test
    void testValidationEngineWithCustomRegistry() {
        // Setup: Create custom registry
        final ValidationRuleRegistry customRegistry = new ValidationRuleRegistry();
        customRegistry.register("custom_rule", new EntityExistsRule());

        // Action: Create engine with custom registry
        final ValidationEngine customEngine = new ValidationEngine(customRegistry);

        // Expect: Uses custom registry
        assertEquals(1, customEngine.getRegistry().getRuleCount());
        assertTrue(customEngine.getRegistry().isRegistered("custom_rule"));
    }
}
