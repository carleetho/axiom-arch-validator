package io.axiom.core;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Represents a domain-specific principle that defines architectural
 * constraints.
 */
public final class DomainPrinciple {

    /** Unique identifier for the principle. */
    private final String id;

    /** Logical expression defining the principle constraint. */
    private final String expression;

    /** Severity level (e.g., "CRITICAL", "WARNING", "INFO"). */
    private final String severity;

    /** Whether violations of this principle are blocking. */
    private final boolean blocking;

    /** Human-readable message describing the principle. */
    private final String message;

    /**
     * Creates a new DomainPrinciple instance.
     *
     * @param id unique identifier for the principle
     * @param expression logical expression defining the constraint
     * @param severity severity level
     * @param blocking whether violations are blocking
     * @param message human-readable message
     */
    @JsonCreator
    // CHECKSTYLE:OFF: HiddenField - Parameter names must match JSON properties
    public DomainPrinciple(
            @JsonProperty("id") final String id,
            @JsonProperty("expression") final String expression,
            @JsonProperty("severity") final String severity,
            @JsonProperty("blocking") final boolean blocking,
            @JsonProperty("message") final String message) {
        // CHECKSTYLE:ON: HiddenField
        this.id = Objects.requireNonNull(
                id, "Principle id cannot be null");
        this.expression = Objects.requireNonNull(
                expression, "Expression cannot be null");
        this.severity = Objects.requireNonNull(
                severity, "Severity cannot be null");
        this.blocking = blocking;
        this.message = message;
    }

    /**
     * Gets the unique identifier of the principle.
     *
     * @return principle identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the logical expression defining the constraint.
     *
     * @return logical expression
     */
    public String getExpression() {
        return expression;
    }

    /**
     * Gets the severity level.
     *
     * @return severity level
     */
    public String getSeverity() {
        return severity;
    }

    /**
     * Checks if violations of this principle are blocking.
     *
     * @return true if blocking, false otherwise
     */
    public boolean isBlocking() {
        return blocking;
    }

    /**
     * Gets the human-readable message.
     *
     * @return message, may be null
     */
    public String getMessage() {
        return message;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final DomainPrinciple that = (DomainPrinciple) obj;
        return blocking == that.blocking
                && Objects.equals(id, that.id)
                && Objects.equals(expression, that.expression)
                && Objects.equals(severity, that.severity)
                && Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, expression, severity, blocking, message);
    }

    @Override
    public String toString() {
        return "DomainPrinciple{"
                + "id='" + id + '\''
                + ", expression='" + expression + '\''
                + ", severity='" + severity + '\''
                + ", blocking=" + blocking
                + ", message='" + message + '\''
                + '}';
    }
}
