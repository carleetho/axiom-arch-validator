package io.axiom.server.service;

import java.nio.file.Path;
import java.util.Map;

public interface RepositoryService {
    io.axiom.server.dto.BitacoraResponse getRepositoryInfo();
    Map<String, Object> validateRepository(String path);
    io.axiom.server.dto.RepositoryInfoResponse selectRepository(String path);
    String getCurrentProjectRoot();
}
