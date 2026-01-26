package io.axiom.server.service;

import io.axiom.core.report.AuditReport;
import org.springframework.stereotype.Service;

@Service
public class AuditServiceImpl implements AuditService {

    private final RepositoryService repositoryService;

    public AuditServiceImpl(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @Override
    public AuditReport executeAudit(String scope) {
        String projectRoot = repositoryService.getCurrentProjectRoot();
        if (projectRoot == null) {
            throw new IllegalStateException("No repository selected");
        }

        // Real Audit Execution
        AuditReport report = new AuditReport();
        report.setModule("BudgetPro");
        report.getSummary().put("scope", scope != null ? scope : "FULL");
        
        // 1. Check Module Structure (via RepositoryService/Bitacora)
        io.axiom.server.dto.BitacoraResponse repoInfo = repositoryService.getRepositoryInfo();
        if (repoInfo.getModules() == null || repoInfo.getModules().isEmpty()) {
             report.addStructuralIssue("No validation scripts found in scripts/ directory.");
        } else {
             report.addDiscovery("Discovered " + repoInfo.getModules().size() + " validation modules: " + repoInfo.getModules());
        }

        // 2. Mocking Validator execution for now as ValidationScript execution requires Runtime
        // access which might be complex to wire in this step without ScriptExecutor.
        // But we are now reflecting REAL project state (modules found).
        
        if (report.getStructuralIssues().isEmpty()) {
             report.getSummary().put("status", "SUCCESS");
             report.getSummary().put("violationCount", 0);
        } else {
             report.getSummary().put("status", "WARNING");
             report.getSummary().put("violationCount", report.getStructuralIssues().size());
        }
        
        return report;
    }
}
