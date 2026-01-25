package io.axiom.core.report;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReportGeneratorTest {

    @TempDir
    Path tempDir;

    @Test
    void testGenerateSummary() {
        AuditReport report = new AuditReport();
        report.addPurityViolation(new Violation("PURITY", "ClassA", "Description", "HIGH"));
        report.addPurityViolation(new Violation("PURITY", "ClassB", "Description", "LOW"));
        report.addCouplingViolation(new Violation("COUPLING", "PkgA", "Description", "MEDIUM"));
        report.addStructuralIssue("Missing README");

        ReportGenerator generator = new ReportGenerator();
        generator.generateSummary(report);

        assertEquals(2, report.getSummary().get("purityViolationCount"));
        assertEquals(1, report.getSummary().get("couplingViolationCount"));
        assertEquals(1, report.getSummary().get("structuralIssueCount"));
        assertEquals(1L, report.getSummary().get("criticalViolationCount"));
        assertEquals("FAILURE", report.getSummary().get("status"));
    }

    @Test
    void testSaveReport() throws IOException {
        AuditReport report = new AuditReport();

        ReportGenerator generator = new ReportGenerator();
        Path reportPath = generator.saveReport(tempDir, report);

        assertTrue(Files.exists(reportPath));
        assertTrue(reportPath.getFileName().toString().startsWith("audit-"));
        assertTrue(Files.exists(tempDir.resolve(".axiom")));
    }
}
