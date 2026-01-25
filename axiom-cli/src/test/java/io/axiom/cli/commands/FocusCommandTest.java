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
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FocusCommandTest {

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

        // Setup BudgetPro marker
        Files.createFile(tempDir.resolve("BudgetPro.roadmap.json"));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @Test
    void testFocusValidModule() throws IOException {
        // Setup mock module directory
        Files.createDirectories(tempDir.resolve("axiom-inventario"));

        FocusCommand command = new FocusCommand(tempDir);
        // Using reflection or constructor to set moduleId if needed,
        // but here we can just use the command as is if we had a way to inject params.
        // For simplicity in this test, I'll use a subclass to set the fields.
        TestFocusCommand testCommand = new TestFocusCommand(tempDir, "inventario", "REQ-123");

        Integer exitCode = testCommand.call();

        assertEquals(0, exitCode);
        assertTrue(outContent.toString().contains("✓ Context updated: inventario / REQ-123"));

        Bitacora state = bitacoraService.loadBitacora(tempDir);
        assertEquals("inventario", state.getCurrentFocus());
        assertEquals("REQ-123", state.getActiveRequirement());
    }

    @Test
    void testFocusInvalidModule() {
        FocusCommand command = new TestFocusCommand(tempDir, "invalid", null);
        Integer exitCode = command.call();

        assertEquals(1, exitCode);
        assertTrue(errContent.toString().contains("Module 'invalid' not found"));
    }

    @Test
    void testListModules() {
        FocusCommand command = new TestFocusCommand(tempDir, null, null);
        Integer exitCode = command.call();

        assertEquals(0, exitCode);
        assertTrue(outContent.toString().contains("Available modules:"));
        assertTrue(outContent.toString().contains("- inventario"));
    }

    @Test
    void testInvalidRequirementFormat() throws IOException {
        Files.createDirectories(tempDir.resolve("axiom-rrhh"));

        FocusCommand command = new TestFocusCommand(tempDir, "rrhh", "BAD-REQ");
        command.call();

        assertTrue(errContent.toString().contains("Warning: Requirement ID 'BAD-REQ' does not match expected format"));
    }

    // Helper class to inject parameters for testing
    private static class TestFocusCommand extends FocusCommand {
        public TestFocusCommand(Path root, String module, String req) {
            super(root);
            try {
                java.lang.reflect.Field moduleField = FocusCommand.class.getDeclaredField("moduleId");
                moduleField.setAccessible(true);
                moduleField.set(this, module);

                java.lang.reflect.Field reqField = FocusCommand.class.getDeclaredField("requirementId");
                reqField.setAccessible(true);
                reqField.set(this, req);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
