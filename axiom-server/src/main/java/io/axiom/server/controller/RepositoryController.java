package io.axiom.server.controller;

import io.axiom.server.service.RepositoryService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/repository")
public class RepositoryController {

    private final RepositoryService repositoryService;

    public RepositoryController(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping("/info")
    public io.axiom.server.dto.BitacoraResponse getInfo() {
        return repositoryService.getRepositoryInfo();
    }

    @PostMapping("/validate")
    public Map<String, Object> validate(@RequestBody Map<String, String> body) {
        String path = body.get("path");
        return repositoryService.validateRepository(path);
    }
    
    @PostMapping("/select")
    public org.springframework.http.ResponseEntity<io.axiom.server.dto.RepositoryInfoResponse> select(@RequestBody @jakarta.validation.Valid io.axiom.server.dto.SelectRepositoryRequest request) {
        return org.springframework.http.ResponseEntity.ok(repositoryService.selectRepository(request.getPath()));
    }

    @PostMapping("/select-folder")
    public Map<String, String> selectFolder() {
        // Keeps backward compatibility or for testing
        Map<String, String> response = new HashMap<>();
        response.put("path", System.getProperty("user.home")); 
        return response;
    }
}
