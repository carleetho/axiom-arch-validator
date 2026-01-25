package io.axiom.domain.loader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ScriptDiscoveryTest {

    @TempDir
    Path tempDir;

    @Test
    void testDiscoverAllScripts() throws IOException {
        Path scriptsDir = tempDir.resolve("scripts");
        Files.createDirectories(scriptsDir);

        for (ScriptType type : ScriptType.values()) {
            Path scriptFile = scriptsDir.resolve(type.getFileName());
            Files.createFile(scriptFile);
            setExecutable(scriptFile);
        }

        ScriptDiscovery discovery = new ScriptDiscovery();
        List<ValidationScript> results = discovery.discoverScripts(tempDir);

        assertEquals(5, results.size(), "Should discover all 5 scripts");
        assertTrue(results.stream().allMatch(ValidationScript::exists), "All scripts should exist");
        assertTrue(results.stream().allMatch(ValidationScript::isExecutable), "All scripts should be executable");
    }

    @Test
    void testDiscoverPartialScripts() throws IOException {
        Path scriptsDir = tempDir.resolve("scripts");
        Files.createDirectories(scriptsDir);

        // Create only 3 scripts
        ScriptType[] types = ScriptType.values();
        for (int i = 0; i < 3; i++) {
            Path scriptFile = scriptsDir.resolve(types[i].getFileName());
            Files.createFile(scriptFile);
        }

        ScriptDiscovery discovery = new ScriptDiscovery();
        List<ValidationScript> results = discovery.discoverScripts(tempDir);

        assertEquals(5, results.size(), "Result list should always contain all expected script slots");
        long existsCount = results.stream().filter(ValidationScript::exists).count();
        assertEquals(3, existsCount, "3 scripts should be marked as existing");

        long missingCount = results.stream().filter(s -> !s.exists()).count();
        assertEquals(2, missingCount, "2 scripts should be marked as missing");
    }

    @Test
    void testNonExecutableScript() throws IOException {
        Path scriptsDir = tempDir.resolve("scripts");
        Files.createDirectories(scriptsDir);

        Path scriptFile = scriptsDir.resolve(ScriptType.DOMAIN_DISCOVERY.getFileName());
        Files.createFile(scriptFile);
        // Do not set executable

        ScriptDiscovery discovery = new ScriptDiscovery();
        List<ValidationScript> results = discovery.discoverScripts(tempDir);

        ValidationScript script = results.stream()
                .filter(s -> s.type() == ScriptType.DOMAIN_DISCOVERY)
                .findFirst()
                .orElseThrow();

        assertTrue(script.exists(), "Script should exist");
        assertFalse(script.isExecutable(), "Script should not be executable");
    }

    private void setExecutable(Path path) throws IOException {
        try {
            Set<PosixFilePermission> perms = Files.getPosixFilePermissions(path);
            perms.add(PosixFilePermission.OWNER_EXECUTE);
            Files.setPosixFilePermissions(path, perms);
        } catch (UnsupportedOperationException e) {
            // Fallback for non-posix systems if any, though USER OS is linux
            path.toFile().setExecutable(true);
        }
    }
}
