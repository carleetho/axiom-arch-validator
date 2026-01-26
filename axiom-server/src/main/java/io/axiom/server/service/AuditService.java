package io.axiom.server.service;

import io.axiom.core.report.AuditReport;

public interface AuditService {
    AuditReport executeAudit(String scope);
}
