package io.axiom.domainloader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Analyzes code structure to detect architectural patterns and modules.
 */
public final class CodeStructureAnalyzer {

    // Common source directories
    private static final String[] SOURCE_DIRS = {
        "src/main/java",
        "src/main/kotlin",
        "src",
        "app/src/main/java"
    };

    // Common architectural patterns and their module names
    private static final Map<String, List<String>> ARCHITECTURAL_PATTERNS = new HashMap<>();
    
    static {
        // Domain-Driven Design
        ARCHITECTURAL_PATTERNS.put("ddd", List.of(
            "domain", "entity", "valueobject", "aggregate", "repository",
            "application", "service", "usecase", "command", "query",
            "infrastructure", "persistence", "adapter",
            "presentation", "controller", "api", "rest", "web"
        ));

        // Clean Architecture
        ARCHITECTURAL_PATTERNS.put("clean", List.of(
            "entities", "entity", "domain",
            "usecases", "usecase", "interactors", "application",
            "interfaces", "interface", "adapters", "presentation",
            "frameworks", "infrastructure"
        ));

        // Hexagonal Architecture
        ARCHITECTURAL_PATTERNS.put("hexagonal", List.of(
            "domain", "core", "business",
            "ports", "port", "inbound", "outbound",
            "adapters", "adapter", "infrastructure", "primary", "secondary"
        ));

        // Layered Architecture
        ARCHITECTURAL_PATTERNS.put("layered", List.of(
            "domain", "model", "entity",
            "service", "business", "application",
            "repository", "dao", "persistence", "infrastructure",
            "controller", "web", "api", "presentation", "rest"
        ));
    }

    /**
     * Analyzes the code structure and detects modules.
     *
     * @param workspacePath path to the repository workspace
     * @return detected structure information
     */
    public StructureInfo analyzeStructure(final Path workspacePath) {
        final Path sourceRoot = findSourceRoot(workspacePath);
        
        if (sourceRoot == null) {
            return new StructureInfo(workspacePath, new ArrayList<>(), "unknown");
        }

        final List<ModuleInfo> modules = detectModules(sourceRoot);
        final String pattern = detectArchitecturalPattern(modules);

        return new StructureInfo(workspacePath, modules, pattern);
    }

    /**
     * Finds the source root directory.
     */
    private Path findSourceRoot(final Path workspacePath) {
        for (final String sourceDir : SOURCE_DIRS) {
            final Path candidate = workspacePath.resolve(sourceDir);
            if (Files.exists(candidate) && Files.isDirectory(candidate)) {
                return candidate;
            }
        }
        return null;
    }

    /**
     * Detects modules by analyzing package structure.
     */
    private List<ModuleInfo> detectModules(final Path sourceRoot) {
        final Map<String, ModuleInfo> modules = new HashMap<>();

        try (Stream<Path> paths = Files.walk(sourceRoot, 3)) {
            paths.filter(Files::isDirectory)
                    .forEach(dir -> {
                        final String relativePath = sourceRoot.relativize(dir).toString();
                        final String[] parts = relativePath.split("/");
                        
                        if (parts.length > 0 && !parts[0].isEmpty()) {
                            final String moduleName = normalizeModuleName(parts[0]);
                            
                            if (isValidModuleName(moduleName)) {
                                modules.computeIfAbsent(moduleName, name -> {
                                    final String pathPattern = buildPathPattern(sourceRoot, name);
                                    final String description = inferDescription(name);
                                    return new ModuleInfo(name, pathPattern, description);
                                });
                            }
                        }
                    });
        } catch (final IOException e) {
            // Ignore IO errors
        }

        return new ArrayList<>(modules.values());
    }

    /**
     * Normalizes a module name.
     */
    private String normalizeModuleName(final String name) {
        return name.toLowerCase()
                .replaceAll("[^a-z0-9]", "")
                .replaceAll("(module|layer|package|component)$", "");
    }

    /**
     * Checks if a name represents a valid module.
     */
    private boolean isValidModuleName(final String name) {
        if (name.isEmpty() || name.length() < 2) {
            return false;
        }

        // Check against known patterns
        for (final List<String> patternModules : ARCHITECTURAL_PATTERNS.values()) {
            for (final String patternModule : patternModules) {
                if (name.contains(patternModule) || patternModule.contains(name)) {
                    return true;
                }
            }
        }

        // Common module names
        final List<String> commonModules = List.of(
            "domain", "model", "entity", "business",
            "application", "app", "service", "usecase",
            "infrastructure", "infra", "persistence", "repository",
            "presentation", "web", "api", "rest", "controller",
            "adapter", "port", "interface"
        );

        return commonModules.stream().anyMatch(m -> name.contains(m) || m.contains(name));
    }

    /**
     * Builds a path pattern for a module.
     */
    private String buildPathPattern(final Path sourceRoot, final String moduleName) {
        final String relativeSource = sourceRoot.toString()
                .replace(sourceRoot.getRoot().toString(), "")
                .replace("\\", "/");
        
        // Try to find the actual module directory
        try (Stream<Path> paths = Files.walk(sourceRoot, 2)) {
            final String found = paths
                    .filter(Files::isDirectory)
                    .map(p -> sourceRoot.relativize(p).toString())
                    .filter(p -> normalizeModuleName(p).equals(moduleName))
                    .findFirst()
                    .orElse(null);

            if (found != null) {
                return relativeSource + "/" + found + "/**";
            }
        } catch (final IOException e) {
            // Ignore
        }

        // Fallback: generic pattern
        return relativeSource + "/**/" + moduleName + "/**";
    }

    /**
     * Infers a description for a module based on its name.
     */
    private String inferDescription(final String moduleName) {
        final String lower = moduleName.toLowerCase();

        if (lower.contains("domain") || lower.contains("entity") || lower.contains("model")) {
            return "Domain layer containing business logic and entities";
        } else if (lower.contains("application") || lower.contains("app") || 
                   lower.contains("usecase") || lower.contains("service")) {
            return "Application layer for use cases and business services";
        } else if (lower.contains("infrastructure") || lower.contains("infra") || 
                   lower.contains("persistence") || lower.contains("repository")) {
            return "Infrastructure layer for external integrations and persistence";
        } else if (lower.contains("presentation") || lower.contains("web") || 
                   lower.contains("api") || lower.contains("rest") || lower.contains("controller")) {
            return "Presentation layer for user interface and API";
        } else if (lower.contains("adapter") || lower.contains("port")) {
            return "Adapter layer for external interfaces";
        } else {
            return "Module: " + moduleName;
        }
    }

    /**
     * Detects the architectural pattern based on found modules.
     */
    private String detectArchitecturalPattern(final List<ModuleInfo> modules) {
        final Map<String, Integer> patternScores = new HashMap<>();

        for (final Map.Entry<String, List<String>> pattern : ARCHITECTURAL_PATTERNS.entrySet()) {
            int score = 0;
            for (final ModuleInfo module : modules) {
                final String moduleName = module.getName().toLowerCase();
                for (final String patternModule : pattern.getValue()) {
                    if (moduleName.contains(patternModule) || patternModule.contains(moduleName)) {
                        score++;
                        break;
                    }
                }
            }
            patternScores.put(pattern.getKey(), score);
        }

        // Find pattern with highest score
        return patternScores.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .filter(e -> e.getValue() > 0)
                .map(Map.Entry::getKey)
                .orElse("layered"); // Default to layered
    }

    /**
     * Represents detected code structure information.
     */
    public static final class StructureInfo {
        private final Path workspacePath;
        private final List<ModuleInfo> modules;
        private final String architecturalPattern;

        public StructureInfo(
                final Path workspacePath,
                final List<ModuleInfo> modules,
                final String architecturalPattern) {
            this.workspacePath = workspacePath;
            this.modules = modules;
            this.architecturalPattern = architecturalPattern;
        }

        public Path getWorkspacePath() {
            return workspacePath;
        }

        public List<ModuleInfo> getModules() {
            return modules;
        }

        public String getArchitecturalPattern() {
            return architecturalPattern;
        }
    }

    /**
     * Represents a detected module.
     */
    public static final class ModuleInfo {
        private final String name;
        private final String path;
        private final String description;

        public ModuleInfo(final String name, final String path, final String description) {
            this.name = name;
            this.path = path;
            this.description = description;
        }

        public String getName() {
            return name;
        }

        public String getPath() {
            return path;
        }

        public String getDescription() {
            return description;
        }
    }
}
