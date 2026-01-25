package io.axiom.core.report;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Normalized audit report containing discoveries and architectural violations.
 */
public class AuditReport {
    private final Instant timestamp;
    private String module;
    private final Map<String, Object> summary = new HashMap<>();
    private final List<String> domainDiscovery = new ArrayList<>();
    private final List<Violation> purityViolations = new ArrayList<>();
    private final List<Violation> couplingViolations = new ArrayList<>();
    private final List<String> structuralIssues = new ArrayList<>();
    private final List<Object> scriptExecutions = new ArrayList<>(); // Using Object to avoid dependency on ScriptResult
                                                                     // if in core

    public AuditReport() {
        this.timestamp = Instant.now();
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public Map<String, Object> getSummary() {
        return summary;
    }

    public List<String> getDomainDiscovery() {
        return domainDiscovery;
    }

    public List<Violation> getPurityViolations() {
        return purityViolations;
    }

    public List<Violation> getCouplingViolations() {
        return couplingViolations;
    }

    public List<String> getStructuralIssues() {
        return structuralIssues;
    }

    public List<Object> getScriptExecutions() {
        return scriptExecutions;
    }

    public void addPurityViolation(Violation violation) {
        this.purityViolations.add(violation);
    }

    public void addCouplingViolation(Violation violation) {
        this.couplingViolations.add(violation);
    }

    public void addStructuralIssue(String issue) {
        this.structuralIssues.add(issue);
    }

    public void addDiscovery(String item) {
        this.domainDiscovery.add(item);
    }
}
