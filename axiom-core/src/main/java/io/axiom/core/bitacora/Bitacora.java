package io.axiom.core.bitacora;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * State model for AXIOM sessions, tracked in a .axiom/bitacora.json file.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Bitacora {

    private String currentFocus;
    private String activeRequirement;
    private String lastAction;
    private LocalDateTime lastAudit;
    private List<String> modules = new ArrayList<>();
    private String projectRoot;

    // Getters and Setters
    public String getCurrentFocus() {
        return currentFocus;
    }

    public void setCurrentFocus(String currentFocus) {
        this.currentFocus = currentFocus;
    }

    public String getActiveRequirement() {
        return activeRequirement;
    }

    public void setActiveRequirement(String activeRequirement) {
        this.activeRequirement = activeRequirement;
    }

    public String getLastAction() {
        return lastAction;
    }

    public void setLastAction(String lastAction) {
        this.lastAction = lastAction;
    }

    public LocalDateTime getLastAudit() {
        return lastAudit;
    }

    public void setLastAudit(LocalDateTime lastAudit) {
        this.lastAudit = lastAudit;
    }

    public List<String> getModules() {
        return modules;
    }

    public void setModules(List<String> modules) {
        this.modules = modules;
    }

    public String getProjectRoot() {
        return projectRoot;
    }

    public void setProjectRoot(String projectRoot) {
        this.projectRoot = projectRoot;
    }
}
