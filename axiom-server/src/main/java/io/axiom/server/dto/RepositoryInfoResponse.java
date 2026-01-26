package io.axiom.server.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class RepositoryInfoResponse {
    private String path;
    private String name;
    private String currentFocus;
    private LocalDateTime lastAuditTime;
}
