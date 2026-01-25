package io.axiom.core.bitacora;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Service to manage the Bitacora state file.
 */
public class BitacoraService {

    private static final String BITACORA_FILE = ".axiom/bitacora.json";
    private final ObjectMapper objectMapper;

    public BitacoraService() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    /**
     * Loads the bitacora from the given project root.
     * 
     * @param projectRoot The root directory of the project
     * @return The Bitacora object, or a new one if not found
     * @throws IOException If file access fails
     */
    public Bitacora loadBitacora(Path projectRoot) throws IOException {
        Path bitacoraPath = projectRoot.resolve(BITACORA_FILE);
        if (Files.exists(bitacoraPath)) {
            return objectMapper.readValue(bitacoraPath.toFile(), Bitacora.class);
        }
        Bitacora bitacora = new Bitacora();
        bitacora.setProjectRoot(projectRoot.toAbsolutePath().toString());
        return bitacora;
    }

    /**
     * Saves the bitacora to the given project root.
     * 
     * @param projectRoot The root directory of the project
     * @param bitacora    The bitacora to save
     * @throws IOException If file access fails
     */
    public void saveBitacora(Path projectRoot, Bitacora bitacora) throws IOException {
        Path bitacoraPath = projectRoot.resolve(BITACORA_FILE);
        Files.createDirectories(bitacoraPath.getParent());
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(bitacoraPath.toFile(), bitacora);
    }
}
