package io.axiom.domain.loader;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.axiom.core.report.AuditReport;
import io.axiom.core.report.Violation;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Parses script outputs into a unified AuditReport.
 */
public class OutputParser {
    private static final Logger LOGGER = Logger.getLogger(OutputParser.class.getName());
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Parses a list of script results into a single AuditReport.
     * 
     * @param results List of execution results
     * @return Normalized audit report
     */
    public AuditReport parse(List<ScriptResult> results) {
        AuditReport report = new AuditReport();

        for (ScriptResult result : results) {
            report.getScriptExecutions().add(result);

            if (result.status() != ScriptStatus.SUCCESS) {
                report.addStructuralIssue("Script " + result.scriptName() + " failed with status " + result.status());
                continue;
            }

            try {
                parseResult(result, report);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Failed to parse output for script: " + result.scriptName(), e);
                report.addStructuralIssue("Parse Error in " + result.scriptName() + ": " + e.getMessage());
                report.addStructuralIssue("Raw Output: " + result.stdout());
            }
        }

        return report;
    }

    private void parseResult(ScriptResult result, AuditReport report) throws Exception {
        ScriptType type = ScriptType.fromFileName(result.scriptName());
        if (type == null) {
            report.addStructuralIssue("Unknown script type: " + result.scriptName());
            return;
        }

        JsonNode root;
        try {
            root = objectMapper.readTree(result.stdout());
        } catch (Exception e) {
            // Fallback: treat as plain text lines for discovery
            if (type == ScriptType.DOMAIN_DISCOVERY) {
                String[] lines = result.stdout().split("\\r?\\n");
                for (String line : lines) {
                    if (!line.trim().isEmpty()) {
                        report.addDiscovery(line.trim());
                    }
                }
                return;
            }
            throw e;
        }

        switch (type) {
            case DOMAIN_DISCOVERY:
                parseDiscovery(root, report);
                break;
            case PURITY_VALIDATION:
                parseViolations(root, report, true);
                break;
            case AGGREGATE_COUPLING:
                parseViolations(root, report, false);
                break;
            case STRUCTURAL_VALIDATION:
                parseStructuralIssues(root, report);
                break;
            case CONSOLIDATED_AUDIT:
                // Consolidated audit might contain everything or just summaries
                // For now, treat it as a summary provider
                if (root.has("summary")) {
                    root.get("summary").fields()
                            .forEachRemaining(entry -> report.getSummary().put(entry.getKey(), entry.getValue()));
                }
                break;
        }
    }

    private void parseDiscovery(JsonNode root, AuditReport report) {
        if (root.isArray()) {
            root.forEach(node -> report.addDiscovery(node.asText()));
        } else if (root.has("modules")) {
            root.get("modules").forEach(node -> report.addDiscovery(node.asText()));
        }
    }

    private void parseViolations(JsonNode root, AuditReport report, boolean isPurity) {
        JsonNode violations = root.isArray() ? root : root.get("violations");
        if (violations != null && violations.isArray()) {
            violations.forEach(v -> {
                Violation violation = new Violation(
                        v.path("type").asText("ARCHITECTURAL"),
                        v.path("location").asText("unknown"),
                        v.path("description").asText("No description provided"),
                        v.path("severity").asText("MEDIUM"));
                if (isPurity) {
                    report.addPurityViolation(violation);
                } else {
                    report.addCouplingViolation(violation);
                }
            });
        }
    }

    private void parseStructuralIssues(JsonNode root, AuditReport report) {
        JsonNode issues = root.isArray() ? root : root.get("issues");
        if (issues != null && issues.isArray()) {
            issues.forEach(issue -> report.addStructuralIssue(issue.asText()));
        }
    }
}
