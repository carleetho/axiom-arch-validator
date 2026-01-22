package io.axiom.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parser and evaluator for logical expressions.
 * Supports IF-THEN, AND, OR, NOT, ==, != operators.
 */
public final class LogicalExpression {

    private static final Pattern IF_THEN_PATTERN = Pattern.compile(
            "IF\\s+(.+?)\\s+THEN\\s+(.+)", Pattern.CASE_INSENSITIVE);
    private static final Pattern AND_PATTERN = Pattern.compile(
            "\\s+AND\\s+", Pattern.CASE_INSENSITIVE);
    private static final Pattern OR_PATTERN = Pattern.compile(
            "\\s+OR\\s+", Pattern.CASE_INSENSITIVE);
    private static final Pattern NOT_PATTERN = Pattern.compile(
            "NOT\\s+", Pattern.CASE_INSENSITIVE);
    private static final Pattern EQUALITY_PATTERN = Pattern.compile(
            "(.+?)\\s*===\\s*(.+)");
    private static final Pattern INEQUALITY_PATTERN = Pattern.compile(
            "(.+?)\\s*!==\\s*(.+)");

    private final String expression;

    /**
     * Creates a new LogicalExpression.
     *
     * @param expression logical expression string
     */
    public LogicalExpression(final String expression) {
        this.expression = Objects.requireNonNull(
                expression, "Expression cannot be null");
    }

    /**
     * Evaluates the logical expression against a context.
     *
     * @param context context containing variable values
     * @return evaluation result
     * @throws ExpressionException if expression cannot be evaluated
     */
    public boolean evaluate(final Map<String, Object> context)
            throws ExpressionException {
        return evaluateExpression(expression.trim(), context);
    }

    private boolean evaluateExpression(
            final String expr,
            final Map<String, Object> context) throws ExpressionException {
        final String trimmed = expr.trim();

        // Handle IF-THEN
        final Matcher ifThenMatcher = IF_THEN_PATTERN.matcher(trimmed);
        if (ifThenMatcher.matches()) {
            final String condition = ifThenMatcher.group(1).trim();
            final String consequence = ifThenMatcher.group(2).trim();
            final boolean conditionResult = evaluateExpression(
                    condition, context);
            if (conditionResult) {
                return evaluateExpression(consequence, context);
            }
            return true; // IF condition false, THEN is vacuously true
        }

        // Handle parentheses (simple case)
        if (trimmed.startsWith("(") && trimmed.endsWith(")")) {
            return evaluateExpression(
                    trimmed.substring(1, trimmed.length() - 1), context);
        }

        // Handle NOT
        final Matcher notMatcher = NOT_PATTERN.matcher(trimmed);
        if (notMatcher.find()) {
            final String innerExpr = trimmed.substring(
                    notMatcher.end()).trim();
            return !evaluateExpression(innerExpr, context);
        }

        // Handle AND (higher precedence)
        final String[] andParts = AND_PATTERN.split(trimmed);
        if (andParts.length > 1) {
            boolean result = true;
            for (final String part : andParts) {
                result = result && evaluateExpression(part.trim(), context);
            }
            return result;
        }

        // Handle OR
        final String[] orParts = OR_PATTERN.split(trimmed);
        if (orParts.length > 1) {
            boolean result = false;
            for (final String part : orParts) {
                result = result || evaluateExpression(part.trim(), context);
            }
            return result;
        }

        // Handle equality (===)
        final Matcher eqMatcher = EQUALITY_PATTERN.matcher(trimmed);
        if (eqMatcher.matches()) {
            final String left = eqMatcher.group(1).trim();
            final String right = eqMatcher.group(2).trim();
            return evaluateEquality(left, right, context);
        }

        // Handle inequality (!==)
        final Matcher neqMatcher = INEQUALITY_PATTERN.matcher(trimmed);
        if (neqMatcher.matches()) {
            final String left = neqMatcher.group(1).trim();
            final String right = neqMatcher.group(2).trim();
            return !evaluateEquality(left, right, context);
        }

        // Handle boolean literals first
        if ("true".equalsIgnoreCase(trimmed)) {
            return true;
        }
        if ("false".equalsIgnoreCase(trimmed)) {
            return false;
        }

        // Handle simple variable lookup
        final Object value = context.get(trimmed);
        if (value instanceof Boolean) {
            return (Boolean) value;
        }
        if (value != null) {
            return true; // Non-null value is truthy
        }

        throw new ExpressionException(
                "Cannot evaluate expression: " + trimmed);
    }

    private boolean evaluateEquality(
            final String left,
            final String right,
            final Map<String, Object> context) throws ExpressionException {
        final Object leftValue = resolveValue(left, context);
        final Object rightValue = resolveValue(right, context);
        return Objects.equals(leftValue, rightValue);
    }

    private Object resolveValue(
            final String expr,
            final Map<String, Object> context) throws ExpressionException {
        final String trimmed = expr.trim();

        // Check if it's a quoted string
        if ((trimmed.startsWith("\"") && trimmed.endsWith("\""))
                || (trimmed.startsWith("'") && trimmed.endsWith("'"))) {
            return trimmed.substring(1, trimmed.length() - 1);
        }

        // Check if it's a boolean literal
        if ("true".equalsIgnoreCase(trimmed)) {
            return true;
        }
        if ("false".equalsIgnoreCase(trimmed)) {
            return false;
        }

        // Check context
        if (context.containsKey(trimmed)) {
            return context.get(trimmed);
        }

        // Try to parse as property path (e.g., "Budget.state.value")
        final String[] parts = trimmed.split("\\.");
        if (parts.length >= 2) {
            final String objectName = parts[0];
            Object currentValue = context.get(objectName);
            
            // Navigate through nested properties
            for (int i = 1; i < parts.length; i++) {
                if (currentValue instanceof Map) {
                    @SuppressWarnings("unchecked")
                    final Map<String, Object> map =
                            (Map<String, Object>) currentValue;
                    currentValue = map.get(parts[i]);
                    if (currentValue == null) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            if (currentValue != null) {
                return currentValue;
            }
        }

        // Return as string if nothing else matches
        return trimmed;
    }

    /**
     * Exception thrown when expression evaluation fails.
     */
    public static final class ExpressionException extends Exception {

        private static final long serialVersionUID = 1L;

        /**
         * Creates a new ExpressionException.
         *
         * @param message error message
         */
        public ExpressionException(final String message) {
            super(message);
        }
    }
}
