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
import java.nio.file.Path;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

class StatusCommandTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final BitacoraService bitacoraService = new BitacoraService();

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testStatusWithNoState() {
        StatusCommand command = new StatusCommand(tempDir);
        command.call();

        String output = outContent.toString();
        assertTrue(output.contains("No active context"), "Should show welcome message when no state exists");
    }

    @Test
    void testStatusWithExistingContext() throws IOException {
        Bitacora bitacora = new Bitacora();
        bitacora.setCurrentFocus("axiom-core");
        bitacora.setActiveRequirement("REQ-123");
        bitacora.setLastAction("focus");
        bitacora.setLastAudit(LocalDateTime.now().minusHours(5));

        bitacoraService.saveBitacora(tempDir, bitacora);

        StatusCommand command = new StatusCommand(tempDir);
        command.call();

        String output = outContent.toString();
        assertTrue(output.contains("Active Module       : axiom-core"));
        assertTrue(output.contains("Active Requirement  : REQ-123"));
        assertTrue(output.contains("Last Action         : focus"));
        assertTrue(output.contains("5 hours ago"));
        assertTrue(output.contains("Suggestions:"));
    }

    @Test
    void testSuggestionsLogic() throws IOException {
        Bitacora bitacora = new Bitacora();
        bitacora.setCurrentFocus("axiom-core");
        bitacora.setLastAction("focus");
        // No last audit

        bitacoraService.saveBitacora(tempDir, bitacora);

        StatusCommand command = new StatusCommand(tempDir);
        command.call();

        String output = outContent.toString();
        assertTrue(output.contains("establish an architectural baseline"), "Should suggest establish baseline");
        assertTrue(output.contains("Run 'axiom audit'"), "Should suggest running audit after focus");
        assertTrue(output.contains("No active requirement set"), "Should suggest setting requirement");
    }
}
