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
import jakarta.persistence.UniqueConstraint;
import java.util.Objects;

/**
 * JPA entity representing module status in a validation run.
 */
@Entity
@Table(
        name = "module_statuses",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"validation_run_id", "module_name"}))
public class ModuleStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "validation_run_id", nullable = false)
    private ValidationRun validationRun;

    @Column(name = "module_name", nullable = false, length = 255)
    private String moduleName;

    @Column(nullable = false, length = 50)
    private String status;

    @Column(name = "violations_count", nullable = false)
    private Integer violationsCount;

    /**
     * Default constructor for JPA.
     */
    public ModuleStatus() {
        // JPA requires default constructor
        this.violationsCount = 0;
    }

    /**
     * Creates a new ModuleStatus.
     *
     * @param validationRun validation run
     * @param moduleName module name
     * @param status module status
     * @param violationsCount violations count
     */
    public ModuleStatus(
            final ValidationRun validationRun,
            final String moduleName,
            final String status,
            final Integer violationsCount) {
        this.validationRun = validationRun;
        this.moduleName = moduleName;
        this.status = status;
        this.violationsCount = violationsCount;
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

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(final String moduleName) {
        this.moduleName = moduleName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public Integer getViolationsCount() {
        return violationsCount;
    }

    public void setViolationsCount(final Integer violationsCount) {
        this.violationsCount = violationsCount;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final ModuleStatus that = (ModuleStatus) obj;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
