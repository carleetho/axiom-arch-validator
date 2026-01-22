package io.axiom.core.analyzer;

import io.axiom.core.AnalysisConfig;
import io.axiom.core.AnalysisConfigFactory;
import io.axiom.core.AnalysisException;
import io.axiom.core.AnalysisPattern;
import io.axiom.core.CodebaseAnalysis;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for JavaSpringAnalyzer.
 */
final class JavaSpringAnalyzerTest {

    @TempDir
    Path tempDir;

    private JavaSpringAnalyzer analyzer;
    private Path srcMainJava;

    @BeforeEach
    void setUp() throws IOException {
        analyzer = new JavaSpringAnalyzer();
        srcMainJava = tempDir.resolve("src/main/java/com/budgetpro/domain");
        Files.createDirectories(srcMainJava);
    }

    @Test
    void testJavaSpringAnalyzerDetectsEntitiesWithEntityAnnotation()
            throws Exception {
        // Setup: Create Budget.java with @Entity annotation
        final String budgetJava = """
                package com.budgetpro.domain;

                import jakarta.persistence.Entity;
                import jakarta.persistence.Id;

                @Entity
                public class Budget {
                    @Id
                    private Long id;
                    private String name;
                }
                """;
        Files.writeString(srcMainJava.resolve("Budget.java"), budgetJava);

        // Action: Execute JavaSpringAnalyzer.analyze()
        final AnalysisConfig config = AnalysisConfigFactory
                .createDefaultJavaSpringConfig();
        final CodebaseAnalysis analysis = analyzer.analyze(tempDir, config);

        // Expect: Budget entity detected in CodebaseAnalysis result
        assertNotNull(analysis);
        assertFalse(analysis.getEntities().isEmpty(),
                "Should detect Budget entity");
        assertTrue(analysis.getEntities().contains("Budget"),
                "Should contain Budget entity");
    }

    @Test
    void testCustomAnnotationPatternsSupported() throws Exception {
        // Setup: Configure custom annotation pattern @DomainEntity
        final String domainEntityJava = """
                package com.budgetpro.domain;

                @DomainEntity
                public class Project {
                    private Long id;
                }
                """;
        Files.writeString(srcMainJava.resolve("Project.java"), domainEntityJava);

        // Create custom config with @DomainEntity pattern
        final AnalysisPattern customPattern = new AnalysisPattern(
                Arrays.asList("DomainEntity"), // entity annotations
                Arrays.asList(), // service annotations
                Arrays.asList(), // state machines
                Arrays.asList(), // relationships
                Arrays.asList(), // enums
                Arrays.asList()); // references
        final AnalysisConfig customConfig = new AnalysisConfig(
                customPattern, "java");

        // Action: Analyze codebase with @DomainEntity annotations
        final CodebaseAnalysis analysis = analyzer.analyze(
                tempDir, customConfig);

        // Expect: Entities detected using custom pattern
        assertNotNull(analysis);
        assertTrue(analysis.getEntities().contains("Project"),
                "Should detect Project entity with custom @DomainEntity annotation");
    }

    @Test
    void testNormalizedResultStructureLanguageAgnostic() throws Exception {
        // Setup: Create Java file with various elements
        final String serviceJava = """
                package com.budgetpro.domain;

                import org.springframework.stereotype.Service;

                @Service
                public class BudgetService {
                    public void process() {}
                }
                """;
        Files.writeString(srcMainJava.resolve("BudgetService.java"), serviceJava);

        // Action: Verify result structure
        final AnalysisConfig config = AnalysisConfigFactory
                .createDefaultJavaSpringConfig();
        final CodebaseAnalysis analysis = analyzer.analyze(tempDir, config);

        // Expect: No Java-specific types in result, only normalized
        // entities/services/endpoints
        assertNotNull(analysis);
        // Result should contain normalized lists, not Java-specific types
        assertTrue(analysis.getServices().contains("BudgetService"),
                "Should detect service in normalized format");
        // Verify structure is language-agnostic (just lists of strings)
        assertTrue(analysis.getServices() instanceof List,
                "Services should be a List");
    }

    @Test
    void testAnalyzeNonExistentPath() {
        // Action & Expect: AnalysisException thrown
        final AnalysisConfig config = AnalysisConfigFactory
                .createDefaultJavaSpringConfig();
        assertThrows(
                AnalysisException.class,
                () -> analyzer.analyze(
                        tempDir.resolve("nonexistent"), config));
    }

    @Test
    void testAnalyzeWrongLanguage() {
        // Setup: Create config with wrong language
        final AnalysisConfig wrongLangConfig = new AnalysisConfig(
                AnalysisConfigFactory.createDefaultJavaSpringConfig()
                        .getPatterns(),
                "python");

        // Action & Expect: AnalysisException thrown
        assertThrows(
                AnalysisException.class,
                () -> analyzer.analyze(tempDir, wrongLangConfig));
    }

    @Test
    void testGetSupportedLanguage() {
        // Expect: Returns "java"
        assertEquals("java", analyzer.getSupportedLanguage());
    }

    @Test
    void testDetectsServices() throws Exception {
        // Setup: Create service class
        final String serviceJava = """
                package com.budgetpro.domain;

                import org.springframework.stereotype.Service;

                @Service
                public class ProjectService {
                }
                """;
        Files.writeString(srcMainJava.resolve("ProjectService.java"), serviceJava);

        // Action: Analyze
        final AnalysisConfig config = AnalysisConfigFactory
                .createDefaultJavaSpringConfig();
        final CodebaseAnalysis analysis = analyzer.analyze(tempDir, config);

        // Expect: Service detected
        assertTrue(analysis.getServices().contains("ProjectService"));
    }

    @Test
    void testDetectsEnums() throws Exception {
        // Setup: Create enum
        final String enumJava = """
                package com.budgetpro.domain;

                public enum Status {
                    ACTIVE, INACTIVE
                }
                """;
        Files.writeString(srcMainJava.resolve("Status.java"), enumJava);

        // Action: Analyze
        final AnalysisConfig config = AnalysisConfigFactory
                .createDefaultJavaSpringConfig();
        final CodebaseAnalysis analysis = analyzer.analyze(tempDir, config);

        // Expect: Enum detected
        assertTrue(analysis.getEnums().contains("Status"));
    }
}
