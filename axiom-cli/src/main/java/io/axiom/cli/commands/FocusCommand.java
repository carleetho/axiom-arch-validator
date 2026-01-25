package io.axiom.cli.commands;

import io.axiom.core.bitacora.Bitacora;
import io.axiom.core.bitacora.BitacoraService;
import io.axiom.core.exception.AxiomException;
import io.axiom.core.logging.AxiomLogger;
import io.axiom.repo.BudgetProDetector;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;

@Command(name = "focus", description = "Set or switch development focus to a specific module")
public class FocusCommand implements Callable<Integer> {

    @Parameters(index = "0", description = "Module ID to focus on", arity = "0..1")
    private String moduleId;

    @Parameters(index = "1", description = "Optional requirement ID (format REQ-123)", arity = "0..1")
    private String requirementId;

    private static final AxiomLogger LOGGER = AxiomLogger.getLogger(FocusCommand.class);
    private static final Pattern REQ_PATTERN = Pattern.compile("REQ-\\d+");
    private static final List<String> KNOWN_MODULES = List.of("inventario", "rrhh", "compras", "shared");

    private final BitacoraService bitacoraService = new BitacoraService();
    private final BudgetProDetector detector = new BudgetProDetector();
    private Path projectRoot;

    public FocusCommand() {
        this.projectRoot = Paths.get("").toAbsolutePath();
    }

    public FocusCommand(Path projectRoot) {
        this.projectRoot = projectRoot;
    }

    @Override
    public Integer call() {
        try {
            detector.validateBudgetProRepository(projectRoot);

            if (moduleId == null) {
                LOGGER.info("Available modules:");
                KNOWN_MODULES.forEach(m -> System.out.println("- " + m));
                return 0;
            }

            if (!validateModule(moduleId)) {
                LOGGER.error("Module '{}' not found in BudgetPro structure.", moduleId);
                System.out.println("Available modules: " + String.join(", ", KNOWN_MODULES));
                return 1;
            }

            if (requirementId != null && !REQ_PATTERN.matcher(requirementId).matches()) {
                LOGGER.warn("Requirement ID '{}' does not match expected format REQ-\\d+.", requirementId);
            }

            Bitacora bitacora = bitacoraService.loadBitacora(projectRoot);
            bitacora.setCurrentFocus(moduleId);
            bitacora.setActiveRequirement(requirementId);
            bitacora.setLastAction("focus");

            bitacoraService.saveBitacora(projectRoot, bitacora);

            LOGGER.info("✓ Context updated: {}{}", moduleId,
                    (requirementId != null ? " / " + requirementId : ""));

            return 0;
        } catch (AxiomException e) {
            LOGGER.error("Focus switch failed: {}", e.getMessage());
            if (e.getSuggestion() != null) {
                System.out.println("\nSuggestion: " + e.getSuggestion());
            }
            return e.getExitCode();
        } catch (Exception e) {
            LOGGER.error("Error updating focus", e);
            return 1;
        }
    }

    private boolean validateModule(String moduleId) {
        // Module directories are expected in src/main/java/com/budgetpro/
        Path modulePath = projectRoot.resolve("src/main/java/com/budgetpro/").resolve(moduleId);
        if (Files.exists(modulePath) && Files.isDirectory(modulePath)) {
            return true;
        }

        // Fallback for mock structures or different layouts
        Path altPath = projectRoot.resolve("axiom-" + moduleId);
        return Files.exists(altPath) && Files.isDirectory(altPath);
    }
}
