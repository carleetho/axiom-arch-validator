package io.axiom.core;

import java.util.Objects;

/**
 * Represents a validation violation found during code analysis.
 */
public final class Violation {

    /** Rule name that generated this violation. */
    private final String ruleName;

    /** Module where the violation was found. */
    private final String moduleName;

    /** Description of the violation. */
    private final String message;

    /** File path where the violation occurred. */
    private final String filePath;

    /** Line number where the violation occurred (optional). */
    private final Integer lineNumber;

    /**
     * Creates a new Violation instance.
     *
     * @param ruleName rule name that generated this violation
     * @param moduleName module where the violation was found
     * @param message description of the violation
     * @param filePath file path where the violation occurred
     * @param lineNumber line number where the violation occurred
     */
    public Violation(
            final String ruleName,
            final String moduleName,
            final String message,
            final String filePath,
            final Integer lineNumber) {
        this.ruleName = Objects.requireNonNull(
                ruleName, "Rule name cannot be null");
        this.moduleName = Objects.requireNonNull(
                moduleName, "Module name cannot be null");
        this.message = Objects.requireNonNull(
                message, "Message cannot be null");
        this.filePath = filePath;
        this.lineNumber = lineNumber;
    }

    /**
     * Creates a new Violation instance without line number.
     *
     * @param ruleName rule name that generated this violation
     * @param moduleName module where the violation was found
     * @param message description of the violation
     * @param filePath file path where the violation occurred
     */
    public Violation(
            final String ruleName,
            final String moduleName,
            final String message,
            final String filePath) {
        this(ruleName, moduleName, message, filePath, null);
    }

    /**
     * Gets the rule name that generated this violation.
     *
     * @return rule name
     */
    public String getRuleName() {
        return ruleName;
    }

    /**
     * Gets the module name where the violation was found.
     *
     * @return module name
     */
    public String getModuleName() {
        return moduleName;
    }

    /**
     * Gets the violation message.
     *
     * @return violation message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Gets the file path where the violation occurred.
     *
     * @return file path, may be null
     */
    public String getFilePath() {
        return filePath;
    }

    /**
     * Gets the line number where the violation occurred.
     *
     * @return line number, may be null
     */
    public Integer getLineNumber() {
        return lineNumber;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Violation violation = (Violation) obj;
        return Objects.equals(ruleName, violation.ruleName)
                && Objects.equals(moduleName, violation.moduleName)
                && Objects.equals(message, violation.message)
                && Objects.equals(filePath, violation.filePath)
                && Objects.equals(lineNumber, violation.lineNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ruleName, moduleName, message, filePath, lineNumber);
    }

    @Override
    public String toString() {
        return "Violation{"
                + "ruleName='" + ruleName + '\''
                + ", moduleName='" + moduleName + '\''
                + ", message='" + message + '\''
                + ", filePath='" + filePath + '\''
                + ", lineNumber=" + lineNumber
                + '}';
    }
}
