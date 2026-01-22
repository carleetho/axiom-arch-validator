package io.axiom.core;

import java.nio.file.Path;

/**
 * Interface for code analyzers that support multiple programming languages
 * and frameworks.
 * Analyzers must return normalized, language-agnostic analysis results.
 */
public interface CodeAnalyzer {

    /**
     * Analyzes a codebase and returns normalized analysis results.
     *
     * @param repositoryPath path to the repository root
     * @param config analysis configuration with patterns and settings
     * @return normalized codebase analysis results
     * @throws AnalysisException if analysis fails
     */
    CodebaseAnalysis analyze(Path repositoryPath, AnalysisConfig config)
            throws AnalysisException;

    /**
     * Gets the language identifier this analyzer supports.
     *
     * @return language identifier (e.g., "java", "python", "typescript")
     */
    String getSupportedLanguage();
}
