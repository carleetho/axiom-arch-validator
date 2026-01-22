package io.axiom.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Objects;

/**
 * JPA entity representing a validation violation.
 */
@Entity
@Table(name = "violations")
public class Violation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "validation_run_id", nullable = false)
    private ValidationRun validationRun;

    @Column(name = "rule_name", nullable = false, length = 255)
    private String ruleName;

    @Column(name = "module_name", nullable = false, length = 255)
    private String moduleName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(name = "file_path", length = 500)
    private String filePath;

    @Column(name = "line_number")
    private Integer lineNumber;

    @Column(nullable = false, length = 50)
    private String severity;

    @Column(nullable = false)
    private Boolean blocking;

    /**
     * Default constructor for JPA.
     */
    public Violation() {
        // JPA requires default constructor
        this.severity = "WARNING";
        this.blocking = false;
    }

    /**
     * Creates a new Violation.
     *
     * @param validationRun validation run
     * @param ruleName rule name
     * @param moduleName module name
     * @param message violation message
     * @param filePath file path
     * @param lineNumber line number
     * @param severity severity level
     * @param blocking whether violation is blocking
     */
    public Violation(
            final ValidationRun validationRun,
            final String ruleName,
            final String moduleName,
            final String message,
            final String filePath,
            final Integer lineNumber,
            final String severity,
            final Boolean blocking) {
        this.validationRun = validationRun;
        this.ruleName = ruleName;
        this.moduleName = moduleName;
        this.message = message;
        this.filePath = filePath;
        this.lineNumber = lineNumber;
        this.severity = severity;
        this.blocking = blocking;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public ValidationRun getValidationRun() {
        return validationRun;
    }

    public void setValidationRun(final ValidationRun validationRun) {
        this.validationRun = validationRun;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(final String ruleName) {
        this.ruleName = ruleName;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(final String moduleName) {
        this.moduleName = moduleName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(final String filePath) {
        this.filePath = filePath;
    }

    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(final Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(final String severity) {
        this.severity = severity;
    }

    public Boolean getBlocking() {
        return blocking;
    }

    public void setBlocking(final Boolean blocking) {
        this.blocking = blocking;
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
        return Objects.equals(id, violation.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
