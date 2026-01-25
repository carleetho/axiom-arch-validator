package io.axiom.domain.loader;

/**
 * Categorization of validation scripts in BudgetPro.
 */
public enum ScriptType {
    /** Locates domain boundaries and modules. */
    DOMAIN_DISCOVERY("domain-discovery.sh"),

    /** Validates domain purity and dependency rules. */
    PURITY_VALIDATION("purity-validation.sh"),

    /** Validates structural integrity and package layouts. */
    STRUCTURAL_VALIDATION("structural-validation.sh"),

    /** Analyzes coupling between aggregates. */
    AGGREGATE_COUPLING("aggregate-coupling.sh"),

    /** Generates a consolidated audit report. */
    CONSOLIDATED_AUDIT("consolidated-audit.sh");

    private final String fileName;

    ScriptType(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public static ScriptType fromFileName(String fileName) {
        for (ScriptType type : values()) {
            if (type.fileName.equals(fileName)) {
                return type;
            }
        }
        return null;
    }
}
