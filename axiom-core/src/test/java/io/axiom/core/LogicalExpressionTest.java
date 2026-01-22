package io.axiom.core;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for LogicalExpression parser and evaluator.
 */
final class LogicalExpressionTest {

    @Test
    void testIfThenExpression() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "IF true THEN true");
        final Map<String, Object> context = new HashMap<>();

        assertTrue(expr.evaluate(context));
    }

    @Test
    void testIfThenWithFalseCondition() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "IF false THEN true");
        final Map<String, Object> context = new HashMap<>();

        // IF condition false, THEN is vacuously true
        assertTrue(expr.evaluate(context));
    }

    @Test
    void testEqualityOperator() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "\"FROZEN\" === \"FROZEN\"");
        final Map<String, Object> context = new HashMap<>();

        assertTrue(expr.evaluate(context));
    }

    @Test
    void testInequalityOperator() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "\"FROZEN\" !== \"ACTIVE\"");
        final Map<String, Object> context = new HashMap<>();

        assertTrue(expr.evaluate(context));
    }

    @Test
    void testAndOperator() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "true AND true");
        final Map<String, Object> context = new HashMap<>();

        assertTrue(expr.evaluate(context));
    }

    @Test
    void testAndOperatorWithFalse() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "true AND false");
        final Map<String, Object> context = new HashMap<>();

        assertFalse(expr.evaluate(context));
    }

    @Test
    void testOrOperator() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "true OR false");
        final Map<String, Object> context = new HashMap<>();

        assertTrue(expr.evaluate(context));
    }

    @Test
    void testNotOperator() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "NOT false");
        final Map<String, Object> context = new HashMap<>();

        assertTrue(expr.evaluate(context));
    }

    @Test
    void testComplexExpression() throws Exception {
        final LogicalExpression expr = new LogicalExpression(
                "IF (true AND true) THEN (false OR true)");
        final Map<String, Object> context = new HashMap<>();

        assertTrue(expr.evaluate(context));
    }

    @Test
    void testPropertyPathResolution() throws Exception {
        final Map<String, Object> context = new HashMap<>();
        final Map<String, Object> budgetState = new HashMap<>();
        budgetState.put("value", "FROZEN");
        final Map<String, Object> budget = new HashMap<>();
        budget.put("state", budgetState);
        context.put("Budget", budget);

        final LogicalExpression expr = new LogicalExpression(
                "Budget.state.value === \"FROZEN\"");
        assertTrue(expr.evaluate(context));
    }

    @Test
    void testInvalidExpression() {
        final LogicalExpression expr = new LogicalExpression(
                "invalid expression");
        final Map<String, Object> context = new HashMap<>();

        assertThrows(
                LogicalExpression.ExpressionException.class,
                () -> expr.evaluate(context));
    }
}
