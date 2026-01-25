package io.axiom.core.exception;

public class NotBudgetProRepositoryException extends AxiomException {
    public NotBudgetProRepositoryException(String path) {
        super("Not a BudgetPro repository: " + path, 1,
                "Run AXIOM from the root of a BudgetPro repository (containing BudgetPro.roadmap.json)");
    }
}
