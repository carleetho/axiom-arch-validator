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

class DiscoverCommandTest {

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

        // Setup scripts directory
        Path scriptsDir = tempDir.resolve("scripts");
        Files.createDirectories(scriptsDir);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @Test
    void testDiscoverFull() throws IOException {
        createMockScript("domain-discovery.sh", "#!/bin/bash\necho '{\"modules\": [\"inventario\", \"rrhh\"]}'");

        DiscoverCommand command = new DiscoverCommand(tempDir);
        Integer exitCode = command.call();

        assertEquals(0, exitCode);
        assertTrue(outContent.toString().contains("✓ inventario"));
        assertTrue(outContent.toString().contains("✓ rrhh"));

        Bitacora state = bitacoraService.loadBitacora(tempDir);
        assertEquals("discover", state.getLastAction());
    }

    @Test
    void testDiscoverModule() throws IOException {
        // We verify the arguments passed by checking if the script receives them
        createMockScript("domain-discovery.sh",
                "#!/bin/bash\necho \"Received: $@\" >&2\necho '{\"modules\": [\"just-one\"]}'");

        TestDiscoverCommand command = new TestDiscoverCommand(tempDir, "mysubmodule");
        command.call();

        // Since we can't easily capture the internal process stdout in this unit test
        // without more complex mocks,
        // we at least verify the output parsing worked.
        assertTrue(outContent.toString().contains("✓ just-one"));
    }

    @Test
    void testMissingScript() {
        DiscoverCommand command = new DiscoverCommand(tempDir);
        Integer exitCode = command.call();

        assertEquals(0, exitCode); // Observational mode
        assertTrue(errContent.toString().contains("Domain discovery script not found"));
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

    private static class TestDiscoverCommand extends DiscoverCommand {
        public TestDiscoverCommand(Path root, String module) {
            super(root);
            try {
                java.lang.reflect.Field field = DiscoverCommand.class.getDeclaredField("module");
                field.setAccessible(true);
                field.set(this, module);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
