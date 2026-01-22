package io.axiom.core;

import java.util.Objects;

/**
 * Configuration for code analysis.
 * Contains patterns and settings for analyzing a codebase.
 */
public final class AnalysisConfig {

    /** Detection patterns for code elements. */
    private final AnalysisPattern patterns;

    /** Language identifier (e.g., "java", "python", "typescript"). */
    private final String language;

    /**
     * Creates a new AnalysisConfig instance.
     *
     * @param patterns detection patterns for code elements
     * @param language language identifier
     */
    public AnalysisConfig(final AnalysisPattern patterns, final String language) {
        this.patterns = Objects.requireNonNull(
                patterns, "Patterns cannot be null");
        this.language = Objects.requireNonNull(
                language, "Language cannot be null");
    }

    /**
     * Gets the detection patterns.
     *
     * @return analysis patterns
     */
    public AnalysisPattern getPatterns() {
        return patterns;
    }

    /**
     * Gets the language identifier.
     *
     * @return language identifier
     */
    public String getLanguage() {
        return language;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final AnalysisConfig that = (AnalysisConfig) obj;
        return Objects.equals(patterns, that.patterns)
                && Objects.equals(language, that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patterns, language);
    }

    @Override
    public String toString() {
        return "AnalysisConfig{"
                + "patterns=" + patterns
                + ", language='" + language + '\''
                + '}';
    }
}
