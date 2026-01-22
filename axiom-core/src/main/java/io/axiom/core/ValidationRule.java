package io.axiom.core;

import java.util.List;

/**
 * Interface for validation rules that check codebase against architectural
 * constraints.
 * Rules must be stateless and thread-safe.
 */
public interface ValidationRule {

    /**
     * Executes the validation rule against a module and codebase analysis.
     *
     * @param module module to validate
     * @param analysis codebase analysis results
     * @return list of violations found, empty list if no violations
     */
    List<Violation> execute(Roadmap.Module module, CodebaseAnalysis analysis);

    /**
     * Gets the name of this validation rule.
     *
     * @return rule name
     */
    String getName();
}
