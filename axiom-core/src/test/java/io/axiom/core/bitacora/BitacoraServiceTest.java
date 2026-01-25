package io.axiom.core.bitacora;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BitacoraServiceTest {

    @TempDir
    Path tempDir;

    private final BitacoraService service = new BitacoraService();

    @Test
    void shouldSaveAndLoadBitacora() throws IOException {
        Bitacora bitacora = new Bitacora();
        bitacora.setCurrentFocus("module-1");
        bitacora.setLastAudit(LocalDateTime.now());
        bitacora.getModules().add("module-1");
        bitacora.getModules().add("module-2");

        service.saveBitacora(tempDir, bitacora);

        Bitacora loaded = service.loadBitacora(tempDir);

        assertEquals("module-1", loaded.getCurrentFocus());
        assertEquals(2, loaded.getModules().size());
        assertNotNull(loaded.getLastAudit());
    }

    @Test
    void shouldReturnNewBitacoraIfNotFound() throws IOException {
        Bitacora bitacora = service.loadBitacora(tempDir);
        assertNotNull(bitacora);
        assertNull(bitacora.getCurrentFocus());
        assertTrue(bitacora.getModules().isEmpty());
    }
}
