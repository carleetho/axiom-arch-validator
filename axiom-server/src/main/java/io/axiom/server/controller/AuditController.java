package io.axiom.server.controller;

import io.axiom.core.report.AuditReport;
import io.axiom.server.service.AuditService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/audit")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @PostMapping("/execute")
    public ResponseEntity<AuditReport> execute(@RequestParam(required = false, defaultValue = "CURRENT_FOCUS") String scope) {
        return ResponseEntity.ok(auditService.executeAudit(scope));
    }
}
