package io.axiom.domain.loader;

import io.axiom.core.report.AuditReport;
import io.axiom.core.report.Violation;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OutputParserTest {

    private final OutputParser parser = new OutputParser();

    @Test
    void testParseDiscovery() {
        String json = "{\"modules\": [\"domain-a\", \"domain-b\"]}";
        ScriptResult result = ScriptResult.success("domain-discovery.sh", json, "", 100);

        AuditReport report = parser.parse(List.of(result));

        assertEquals(2, report.getDomainDiscovery().size());
        assertTrue(report.getDomainDiscovery().contains("domain-a"));
        assertTrue(report.getDomainDiscovery().contains("domain-b"));
    }

    @Test
    void testParsePurityViolations() {
        String json = "{\"violations\": [" +
                "{\"type\": \"DEPENDENCY\", \"location\": \"CompA\", \"description\": \"bad dep\", \"severity\": \"HIGH\"}"
                +
                "]}";
        ScriptResult result = ScriptResult.success("purity-validation.sh", json, "", 100);

        AuditReport report = parser.parse(List.of(result));

        assertEquals(1, report.getPurityViolations().size());
        Violation v = report.getPurityViolations().get(0);
        assertEquals("DEPENDENCY", v.type());
        assertEquals("CompA", v.location());
        assertEquals("bad dep", v.description());
        assertEquals("HIGH", v.severity());
    }

    @Test
    void testParseStructuralIssues() {
        String json = "{\"issues\": [\"Missing README\", \"Invalid package structure\"]}";
        ScriptResult result = ScriptResult.success("structural-validation.sh", json, "", 100);

        AuditReport report = parser.parse(List.of(result));

        assertEquals(2, report.getStructuralIssues().size());
        assertTrue(report.getStructuralIssues().contains("Missing README"));
    }

    @Test
    void testFallbackOnMalformedJson() {
        String malformedJson = "{ invalid json }";
        ScriptResult result = ScriptResult.success("purity-validation.sh", malformedJson, "", 100);

        AuditReport report = parser.parse(List.of(result));

        // Should catch exception and add as structural issue
        assertFalse(report.getStructuralIssues().isEmpty());
        assertTrue(report.getStructuralIssues().stream().anyMatch(s -> s.contains("Parse Error")));
        assertTrue(report.getStructuralIssues().stream().anyMatch(s -> s.contains("{ invalid json }")));
    }

    @Test
    void testHandleFailedScript() {
        ScriptResult result = ScriptResult.failure("aggregate-coupling.sh", 1, "", "some error", 100);

        AuditReport report = parser.parse(List.of(result));

        assertTrue(report.getStructuralIssues().stream().anyMatch(s -> s.contains("failed with status FAILED")));
    }
}
