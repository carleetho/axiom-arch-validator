package io.axiom.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScriptDiscoveryServiceTest {

    @TempDir
    Path tempDir;

    private final ScriptDiscoveryService service = new ScriptDiscoveryService();

    @Test
    void shouldDiscoverScriptsInScriptsDir() throws IOException {
        Path scriptsDir = tempDir.resolve("scripts");
        Files.createDirectory(scriptsDir);

        Files.createFile(scriptsDir.resolve("script1.sh"));
        Files.createFile(scriptsDir.resolve("script2.py"));
        Files.createFile(scriptsDir.resolve("not-a-script.txt"));

        List<Path> scripts = service.discoverScripts(tempDir);

        assertEquals(2, scripts.size());
        assertTrue(scripts.stream().anyMatch(p -> p.getFileName().toString().equals("script1.sh")));
        assertTrue(scripts.stream().anyMatch(p -> p.getFileName().toString().equals("script2.py")));
    }

    @Test
    void shouldReturnEmptyListIfScriptsDirNotFound() throws IOException {
        List<Path> scripts = service.discoverScripts(tempDir);
        assertTrue(scripts.isEmpty());
    }
}
