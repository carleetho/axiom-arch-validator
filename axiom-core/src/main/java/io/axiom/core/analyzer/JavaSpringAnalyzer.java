package io.axiom.core.analyzer;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.EnumDeclaration;
import com.github.javaparser.ast.expr.AnnotationExpr;
import com.github.javaparser.resolution.TypeSolver;
import com.github.javaparser.symbolsolver.JavaSymbolSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.CombinedTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.ReflectionTypeSolver;
import io.axiom.core.AnalysisConfig;
import io.axiom.core.AnalysisException;
import io.axiom.core.CodeAnalyzer;
import io.axiom.core.CodebaseAnalysis;
import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Java/Spring implementation of CodeAnalyzer.
 * Analyzes Java codebases using JavaParser and configurable annotation
 * patterns.
 */
public final class JavaSpringAnalyzer implements CodeAnalyzer {

    private static final String LANGUAGE = "java";
    private static final String JAVA_EXTENSION = ".java";

    private final JavaParser javaParser;

    /**
     * Creates a new JavaSpringAnalyzer.
     */
    public JavaSpringAnalyzer() {
        final TypeSolver typeSolver = new CombinedTypeSolver(
                new ReflectionTypeSolver());
        final ParserConfiguration config = new ParserConfiguration();
        config.setSymbolResolver(new JavaSymbolSolver(typeSolver));
        this.javaParser = new JavaParser(config);
    }

    @Override
    public String getSupportedLanguage() {
        return LANGUAGE;
    }

    @Override
    public CodebaseAnalysis analyze(
            final Path repositoryPath,
            final AnalysisConfig config) throws AnalysisException {
        if (!Files.exists(repositoryPath)) {
            throw new AnalysisException(
                    "Repository path does not exist: " + repositoryPath);
        }

        if (!LANGUAGE.equals(config.getLanguage())) {
            throw new AnalysisException(
                    "JavaSpringAnalyzer only supports Java, got: "
                            + config.getLanguage());
        }

        try {
            final Map<String, CompilationUnit> compilationUnits =
                    new HashMap<>();
            final List<String> entities = new ArrayList<>();
            final List<String> services = new ArrayList<>();
            final List<String> stateMachines = new ArrayList<>();
            final List<String> relationships = new ArrayList<>();
            final List<String> enums = new ArrayList<>();
            final List<String> references = new ArrayList<>();

            // Find and parse all Java files
            try (Stream<Path> paths = Files.walk(
                    repositoryPath, FileVisitOption.FOLLOW_LINKS)) {
                paths.filter(Files::isRegularFile)
                        .filter(p -> p.toString().endsWith(JAVA_EXTENSION))
                        .forEach(javaFile -> {
                            try {
                                final CompilationUnit cu = javaParser.parse(
                                        javaFile).getResult().orElse(null);
                                if (cu != null) {
                                    final String relativePath = repositoryPath
                                            .relativize(javaFile).toString();
                                    compilationUnits.put(relativePath, cu);

                                    // Analyze compilation unit
                                    analyzeCompilationUnit(
                                            cu,
                                            relativePath,
                                            config,
                                            entities,
                                            services,
                                            stateMachines,
                                            relationships,
                                            enums,
                                            references);
                                }
                            } catch (final Exception e) {
                                // Log and continue - don't fail entire analysis
                                // for single file parsing errors
                            }
                        });
            }

            return new CodebaseAnalysis(
                    compilationUnits,
                    entities,
                    services,
                    stateMachines,
                    relationships,
                    enums,
                    references);
        } catch (final IOException e) {
            throw new AnalysisException(
                    "Failed to analyze repository: " + e.getMessage(), e);
        }
    }

    private void analyzeCompilationUnit(
            final CompilationUnit cu,
            final String filePath,
            final AnalysisConfig config,
            final List<String> entities,
            final List<String> services,
            final List<String> stateMachines,
            final List<String> relationships,
            final List<String> enums,
            final List<String> references) {
        cu.findAll(ClassOrInterfaceDeclaration.class).forEach(classDecl -> {
            final String className = classDecl.getNameAsString();
            final List<AnnotationExpr> annotations = classDecl.getAnnotations();

            // Check for entity annotations
            if (matchesAnyAnnotation(annotations,
                    config.getPatterns().getEntityAnnotations())) {
                entities.add(className);
            }

            // Check for service annotations
            if (matchesAnyAnnotation(annotations,
                    config.getPatterns().getServiceAnnotations())) {
                services.add(className);
            }

            // Check for state machine annotations
            if (matchesAnyAnnotation(annotations,
                    config.getPatterns().getStateMachineAnnotations())) {
                stateMachines.add(className);
            }

            // Check for relationship annotations
            if (matchesAnyAnnotation(annotations,
                    config.getPatterns().getRelationshipAnnotations())) {
                relationships.add(className);
            }

            // Check for reference annotations
            if (matchesAnyAnnotation(annotations,
                    config.getPatterns().getReferenceAnnotations())) {
                references.add(className);
            }
        });

        // Check for enums
        cu.findAll(EnumDeclaration.class).forEach(enumDecl -> {
            final String enumName = enumDecl.getNameAsString();
            final List<AnnotationExpr> annotations = enumDecl.getAnnotations();

            if (matchesAnyAnnotation(annotations,
                    config.getPatterns().getEnumAnnotations())
                    || config.getPatterns().getEnumAnnotations().isEmpty()) {
                enums.add(enumName);
            }
        });
    }

    private boolean matchesAnyAnnotation(
            final List<AnnotationExpr> annotations,
            final List<String> patterns) {
        if (patterns.isEmpty()) {
            return false;
        }

        for (final AnnotationExpr annotation : annotations) {
            final String annotationName = annotation.getNameAsString();
            for (final String pattern : patterns) {
                if (annotationName.equals(pattern)
                        || annotationName.endsWith("." + pattern)) {
                    return true;
                }
            }
        }
        return false;
    }
}
