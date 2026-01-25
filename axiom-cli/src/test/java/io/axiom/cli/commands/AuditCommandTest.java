package io.axiom.cli.commands;

import io.axiom.core.bitacora.Bitacora;
import io.axiom.core.bitacora.BitacoraService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AuditCommandTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;
    private final BitacoraService bitacoraService = new BitacoraService();

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() throws IOException {
        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
        Files.createDirectories(tempDir.resolve("scripts"));
        // Setup BudgetPro marker for detector
        Files.createFile(tempDir.resolve("BudgetPro.roadmap.json"));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @Test
    void testAuditOutsideRepository() throws IOException {
        // Remove marker created in setUp
        Files.deleteIfExists(tempDir.resolve("BudgetPro.roadmap.json"));

        AuditCommand command = new AuditCommand(tempDir);
        Integer exitCode = command.call();

        assertEquals(1, exitCode, "Should return exit code 1 when outside repository");
        String fullOutput = outContent.toString() + errContent.toString();
        assertTrue(fullOutput.contains("Not a BudgetPro repository"),
                "Should log error message. Actual: " + fullOutput);
        assertTrue(fullOutput.contains("Suggestion:"),
                "Should provide a recovery suggestion. Actual: " + fullOutput);
    }

    @Test
    void testAuditOrchestration() throws IOException {
        // Ensure marker exists (it should from setUp)
        if (!Files.exists(tempDir.resolve("BudgetPro.roadmap.json"))) {
            Files.createFile(tempDir.resolve("BudgetPro.roadmap.json"));
        }
        createMockScript("purity-validation.sh", "#!/bin/bash\necho '{\"purityViolations\": []}'");
        createMockScript("structural-validation.sh", "#!/bin/bash\necho '{\"structuralIssues\": []}'");

        AuditCommand command = new AuditCommand(tempDir);
        Integer exitCode = command.call();
        String output = outContent.toString();
        String errorOutput = errContent.toString();
        String fullDetails = "\nSTDOUT:\n" + output + "\nSTDERR:\n" + errorOutput;

        assertEquals(0, exitCode, "Exit code should be 0." + fullDetails);
        assertTrue(output.contains("Starting architectural audit..."),
                "Should contain starting message." + fullDetails);
        assertTrue(output.contains("Running purity-validation.sh..."), "Should contain purity message." + fullDetails);
        assertTrue(output.contains("Status: SUCCESS"), "Should contain status message." + fullDetails);
        assertTrue(output.contains("Running structural-validation.sh..."),
                "Should contain structural message." + fullDetails);

        Bitacora state = bitacoraService.loadBitacora(tempDir);
        assertEquals("audit", state.getLastAction(), "Last action should be 'audit'." + fullDetails);
    }

    private void createMockScript(String name, String content) throws IOException {
        Path scriptPath = tempDir.resolve("scripts").resolve(name);
        Files.writeString(scriptPath, content, StandardCharsets.UTF_8);
        try {
            Set<PosixFilePermission> perms = Files.getPosixFilePermissions(scriptPath);
            perms.add(PosixFilePermission.OWNER_EXECUTE);
            Files.setPosixFilePermissions(scriptPath, perms);
        } catch (UnsupportedOperationException e) {
            scriptPath.toFile().setExecutable(true);
        }
    }
}
