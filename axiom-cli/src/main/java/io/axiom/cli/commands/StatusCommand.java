package io.axiom.cli.commands;

import io.axiom.core.bitacora.Bitacora;
import io.axiom.core.bitacora.BitacoraService;
import io.axiom.core.exception.AxiomException;
import io.axiom.core.logging.AxiomLogger;
import io.axiom.repo.BudgetProDetector;
import picocli.CommandLine.Command;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.Callable;

@Command(name = "status", description = "Show current development context and status")
public class StatusCommand implements Callable<Integer> {

    private static final AxiomLogger LOGGER = AxiomLogger.getLogger(StatusCommand.class);
    private final BitacoraService bitacoraService = new BitacoraService();
    private final BudgetProDetector detector = new BudgetProDetector();
    private Path projectRoot;

    public StatusCommand() {
        this.projectRoot = Paths.get("").toAbsolutePath();
    }

    public StatusCommand(Path projectRoot) {
        this.projectRoot = projectRoot;
    }

    @Override
    public Integer call() {
        try {
            detector.validateBudgetProRepository(projectRoot);

            Bitacora bitacora = bitacoraService.loadBitacora(projectRoot);

            if (bitacora.getCurrentFocus() == null && bitacora.getLastAction() == null) {
                LOGGER.info("No active context. Use 'axiom focus <module>' to begin.");
                return 0;
            }

            printHeader("AXIOM STATUS");
            printField("Active Module", bitacora.getCurrentFocus());
            printField("Active Requirement", bitacora.getActiveRequirement());
            printField("Last Action", bitacora.getLastAction());
            printField("Last Updated", formatRelativeTime(bitacora.getLastAudit()));

            System.out.println();
            printSuggestions(bitacora);

            return 0;
        } catch (AxiomException e) {
            LOGGER.error("Status check failed: {}", e.getMessage());
            if (e.getSuggestion() != null) {
                System.out.println("\nSuggestion: " + e.getSuggestion());
            }
            return e.getExitCode();
        } catch (Exception e) {
            LOGGER.error("Error reading status", e);
            return 0; // Observational mode
        }
    }

    private void printHeader(String title) {
        System.out.println("=== " + title + " ===");
    }

    private void printField(String label, String value) {
        System.out.printf("%-20s: %s%n", label, (value != null ? value : "None"));
    }

    private String formatRelativeTime(LocalDateTime lastAudit) {
        if (lastAudit == null)
            return "Never";

        LocalDateTime now = LocalDateTime.now();
        Duration duration = Duration.between(lastAudit, now);

        long seconds = duration.getSeconds();
        if (seconds < 60)
            return "just now";
        if (seconds < 3600)
            return (seconds / 60) + " minutes ago";
        if (seconds < 86400)
            return (seconds / 3600) + " hours ago";
        return (seconds / 86400) + " days ago";
    }

    private void printSuggestions(Bitacora bitacora) {
        System.out.println("Suggestions:");
        if (bitacora.getLastAudit() == null) {
            System.out.println("- Run an audit to establish an architectural baseline.");
        } else if (Duration.between(bitacora.getLastAudit(), LocalDateTime.now()).toHours() > 24) {
            System.out.println("- Last audit was more than 24 hours ago. Consider running a fresh audit.");
        }

        if (bitacora.getCurrentFocus() != null && "focus".equals(bitacora.getLastAction())) {
            System.out.println("- You recently focused on '" + bitacora.getCurrentFocus()
                    + "'. Run 'axiom audit' to check for violations.");
        }

        if (bitacora.getActiveRequirement() == null) {
            System.out.println("- No active requirement set. Use 'axiom focus --requirement <id>' to track progress.");
        }
    }
}
