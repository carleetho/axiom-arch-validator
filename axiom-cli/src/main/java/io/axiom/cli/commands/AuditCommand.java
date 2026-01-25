package io.axiom.cli.commands;

import io.axiom.core.bitacora.Bitacora;
import io.axiom.core.bitacora.BitacoraService;
import io.axiom.core.exception.AxiomException;
import io.axiom.core.logging.AxiomLogger;
import io.axiom.core.report.AuditReport;
import io.axiom.core.report.ReportGenerator;
import io.axiom.core.report.Violation;
import io.axiom.domain.loader.*;
import io.axiom.repo.BudgetProDetector;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;

@Command(name = "audit", description = "Run complete architectural audit of current focus")
public class AuditCommand implements Callable<Integer> {

    @Option(names = { "--format", "-f" }, description = "Output format (text, json)", defaultValue = "text")
    private String format;

    @Option(names = { "--module", "-m" }, description = "Specific module to audit")
    private String module;

    private static final AxiomLogger LOGGER = AxiomLogger.getLogger(AuditCommand.class);

    private final ScriptDiscovery discovery = new ScriptDiscovery();
    private final ScriptExecutor executor = new ScriptExecutor();
    private final OutputParser parser = new OutputParser();
    private final BitacoraService bitacoraService = new BitacoraService();
    private final ReportGenerator reportGenerator = new ReportGenerator();
    private final BudgetProDetector detector = new BudgetProDetector();
    private Path projectRoot;

    public AuditCommand() {
        this.projectRoot = Paths.get("").toAbsolutePath();
    }

    public AuditCommand(Path projectRoot) {
        this.projectRoot = projectRoot;
    }

    @Override
    public Integer call() {
        try {
            detector.validateBudgetProRepository(projectRoot);

            Bitacora bitacora = bitacoraService.loadBitacora(projectRoot);
            String targetModule = module != null ? module : bitacora.getCurrentFocus();

            LOGGER.info("Starting architectural audit...");
            if (targetModule != null) {
                LOGGER.info("Focus: {}", targetModule);
            }

            List<ValidationScript> scripts = new ArrayList<>(discovery.discoverScripts(projectRoot));
            scripts.sort(Comparator.comparingInt(this::getScriptPriority));

            List<ScriptResult> results = new ArrayList<>();
            List<String> scriptArgs = new ArrayList<>(List.of("--format", "json"));
            if (targetModule != null) {
                scriptArgs.addAll(List.of("--module", targetModule));
            }

            for (ValidationScript script : scripts) {
                if (script.exists() && script.isExecutable()) {
                    LOGGER.info("Running {}... ", script.scriptName());
                    ScriptResult result = executor.executeScript(script, projectRoot, scriptArgs);
                    results.add(result);
                    LOGGER.info("Status: {}", result.status());

                    if (result.exitCode() != 0) {
                        LOGGER.warn("Script {} failed with exit code {}", script.scriptName(), result.exitCode());
                    }
                }
            }

            AuditReport report = parser.parse(results);
            reportGenerator.generateSummary(report);
            Path reportPath = reportGenerator.saveReport(projectRoot, report);

            displaySummary(report, reportPath);
            updateState(bitacora);

            return 0;
        } catch (AxiomException e) {
            LOGGER.error("Audit failed: {}", e.getMessage());
            if (e.getSuggestion() != null) {
                System.out.println("\nSuggestion: " + e.getSuggestion());
            }
            return e.getExitCode();
        } catch (Exception e) {
            LOGGER.error("Audit failed due to unexpected error", e);
            return 0; // Observational mode
        }
    }

    private int getScriptPriority(ValidationScript script) {
        return switch (script.type()) {
            case DOMAIN_DISCOVERY -> 1;
            case STRUCTURAL_VALIDATION -> 2;
            case PURITY_VALIDATION -> 3;
            case AGGREGATE_COUPLING -> 4;
            case CONSOLIDATED_AUDIT -> 5;
        };
    }

    private void displaySummary(AuditReport report, Path reportPath) {
        System.out.println("\n=== AUDIT SUMMARY ===");

        long critical = ((Number) report.getSummary().getOrDefault("criticalViolationCount", 0)).longValue();
        long purity = ((Number) report.getSummary().getOrDefault("purityViolationCount", 0)).longValue();
        long coupling = ((Number) report.getSummary().getOrDefault("couplingViolationCount", 0)).longValue();
        long structural = ((Number) report.getSummary().getOrDefault("structuralIssueCount", 0)).longValue();

        System.out.printf("%s Critical Violations: %d%n", critical > 0 ? "⚠" : "✓", critical);
        System.out.printf("  Purity Violations:   %d%n", purity);
        System.out.printf("  Coupling Violations: %d%n", coupling);
        System.out.printf("  Structural Issues:   %d%n", structural);

        if (!"json".equalsIgnoreCase(format)) {
            if (purity > 0) {
                System.out.println("\nPurity Findings:");
                report.getPurityViolations().forEach(this::printViolation);
            }
            if (coupling > 0) {
                System.out.println("\nCoupling Findings:");
                report.getCouplingViolations().forEach(this::printViolation);
            }
        }

        System.out.println("\nFull report saved to: " + reportPath.toAbsolutePath());
    }

    private void printViolation(Violation v) {
        System.out.printf("[%s] %s: %s (%s)%n", v.severity(), v.location(), v.description(), v.type());
    }

    private void updateState(Bitacora bitacora) throws Exception {
        bitacora.setLastAction("audit");
        bitacora.setLastAudit(LocalDateTime.now());
        bitacoraService.saveBitacora(projectRoot, bitacora);
    }
}
