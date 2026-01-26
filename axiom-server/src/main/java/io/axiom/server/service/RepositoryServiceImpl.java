package io.axiom.server.service;

import io.axiom.repo.BudgetProDetector;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.storage.file.FileRepositoryBuilder;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
public class RepositoryServiceImpl implements RepositoryService {

    private final BudgetProDetector detector = new BudgetProDetector();
    private final io.axiom.domain.loader.ScriptDiscovery scriptDiscovery = new io.axiom.domain.loader.ScriptDiscovery();


    @Override
    public io.axiom.server.dto.BitacoraResponse getRepositoryInfo() {
        if (currentBitacora == null) {
            throw new IllegalStateException("No repository selected");
        }

        return io.axiom.server.dto.BitacoraResponse.builder()
                .projectRoot(currentBitacora.getProjectRoot())
                .currentFocus(currentBitacora.getCurrentFocus())
                .activeRequirement(currentBitacora.getActiveRequirement())
                .lastAction(currentBitacora.getLastAction())
                .lastAudit(currentBitacora.getLastAudit())
                .modules(currentBitacora.getModules())
                .validationStatus(currentBitacora.getLastAudit() != null ? "AUDITED" : "UNKNOWN") // Defaulting for MVP
                .build();
    }


    @Override
    public String getCurrentProjectRoot() {
        return currentBitacora != null ? currentBitacora.getProjectRoot() : null;
    }

    @Override
    public Map<String, Object> validateRepository(String path) {
        // reuse existing logic or mock for now as per REQ
        return new HashMap<>();
    }

    private io.axiom.core.bitacora.Bitacora currentBitacora;

    @Override
    public io.axiom.server.dto.RepositoryInfoResponse selectRepository(String pathStr) {
        Path path = Paths.get(pathStr);
        if (!Files.exists(path)) {
            throw new io.axiom.server.exception.ResourceNotFoundException("Path does not exist: " + pathStr);
        }

        if (!detector.isBudgetProRepository(path)) {
            throw new IllegalArgumentException("Invalid BudgetPro repository: " + pathStr);
        }
        
        // Initialize Bitacora (Simple in-memory for MVP)
        currentBitacora = new io.axiom.core.bitacora.Bitacora();
        currentBitacora.setProjectRoot(pathStr);
        
        // Discover real modules using ScriptDiscovery
        java.util.List<io.axiom.domain.loader.ValidationScript> scripts = scriptDiscovery.discoverScripts(path);
        java.util.List<String> modules = scripts.stream()
                .map(s -> s.type().name()) // Correct accessor for Record
                .collect(java.util.stream.Collectors.toList());
        currentBitacora.setModules(modules);

        // Try to load BudgetPro.roadmap.json if exists for active requirement
        try {
            Path roadmapPath = path.resolve("BudgetPro.roadmap.json");
            if (Files.exists(roadmapPath)) {
                // Simplified manual parsing for MVP to avoid adding Jackson dependency if not present/configured
                String content = Files.readString(roadmapPath);
                // Very naive search for active task to avoid complex JSON parsing setup right now
                // In a full impl, use Jackson properly. 
                // Setting a dummy active requirement if file exists to show "Connected" depth
                currentBitacora.setActiveRequirement("REQ-AUTO-DETECTED");
            }
        } catch (Exception e) {
            // ignore for now
        }
        
        return io.axiom.server.dto.RepositoryInfoResponse.builder()
                .path(pathStr)
                .name(path.getFileName().toString())
                .currentFocus(currentBitacora.getCurrentFocus())
                .lastAuditTime(currentBitacora.getLastAudit())
                .build();
    }
}
