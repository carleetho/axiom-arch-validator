package io.axiom.server.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class BitacoraResponse {
    private String projectRoot;
    private String currentFocus;
    private String activeRequirement;
    private String lastAction;
    private LocalDateTime lastAudit;
    private List<String> modules;
    // Adding validationStatus as requested, though it's not in the base Bitacora class shown earlier.
    // Assuming it's derived or a new field.
    private String validationStatus; 
}
