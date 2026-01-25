package io.axiom.core.report;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Map;

/**
 * Consolidates audit findings and persists reports.
 */
public class ReportGenerator {
    private final ObjectMapper mapper;

    public ReportGenerator() {
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new JavaTimeModule());
    }

    /**
     * Finalizes the report by calculating summaries and statistics.
     * 
     * @param report the report to finalize
     */
    public void generateSummary(AuditReport report) {
        Map<String, Object> summary = report.getSummary();
        summary.put("timestamp", report.getTimestamp());
        summary.put("purityViolationCount", report.getPurityViolations().size());
        summary.put("couplingViolationCount", report.getCouplingViolations().size());
        summary.put("structuralIssueCount", report.getStructuralIssues().size());

        long criticalCount = report.getPurityViolations().stream()
                .filter(v -> "HIGH".equalsIgnoreCase(v.severity()))
                .count();
        summary.put("criticalViolationCount", criticalCount);

        summary.put("status", criticalCount > 0 ? "FAILURE" : "SUCCESS");
    }

    /**
     * Saves the report to the .axiom directory in the project root.
     * 
     * @param projectRoot the root directory of the project
     * @param report      the report to save
     * @return the path to the saved report
     * @throws IOException if saving fails
     */
    public Path saveReport(Path projectRoot, AuditReport report) throws IOException {
        Path axiomDir = projectRoot.resolve(".axiom");
        Files.createDirectories(axiomDir);

        String filename = String.format("audit-%s.json", Instant.now().toString().replace(":", "-"));
        Path reportPath = axiomDir.resolve(filename);

        mapper.writerWithDefaultPrettyPrinter().writeValue(reportPath.toFile(), report);
        return reportPath;
    }
}
