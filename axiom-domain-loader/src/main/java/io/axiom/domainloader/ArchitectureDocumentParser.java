package io.axiom.domainloader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses architecture documentation files to extract module structure.
 * Supports Markdown files like ARCHITECTURE.md.
 */
public final class ArchitectureDocumentParser {

    private static final String[] ARCHITECTURE_FILE_NAMES = {
        "ARCHITECTURE.md",
        "docs/ARCHITECTURE.md",
        "docs/architecture.md",
        "docs/Architecture.md",
        ".axiom/ARCHITECTURE.md",
        "docs/architecture/ARCHITECTURE.md"
    };

    // Patterns to detect module definitions
    private static final Pattern MODULE_SECTION_PATTERN = Pattern.compile(
            "(?i)(?:^##?\\s+(?:Module|Layer|Package|Component):?\\s+(.+)$|" +
            "^##?\\s+(.+?)\\s+Module|" +
            "^###\\s+(.+?)\\s+(?:Layer|Package))",
            Pattern.MULTILINE);

    private static final Pattern PATH_PATTERN = Pattern.compile(
            "(?i)(?:path|location|directory|folder):?\\s*`?([^`\\n]+)`?",
            Pattern.MULTILINE);

    private static final Pattern DESCRIPTION_PATTERN = Pattern.compile(
            "(?i)(?:description|purpose|responsibility):?\\s*(.+?)(?:\n\n|$)",
            Pattern.MULTILINE | Pattern.DOTALL);

    /**
     * Finds architecture documentation files in the workspace.
     *
     * @param workspacePath path to the repository workspace
     * @return list of paths to architecture documentation files
     */
    public List<Path> findArchitectureDocuments(final Path workspacePath) {
        final List<Path> documents = new ArrayList<>();

        for (final String fileName : ARCHITECTURE_FILE_NAMES) {
            final Path docPath = workspacePath.resolve(fileName);
            if (Files.exists(docPath) && Files.isRegularFile(docPath)) {
                documents.add(docPath);
            }
        }

        // Also search in docs/ directory
        final Path docsDir = workspacePath.resolve("docs");
        if (Files.exists(docsDir) && Files.isDirectory(docsDir)) {
            try {
                Files.walk(docsDir, 2)
                        .filter(Files::isRegularFile)
                        .filter(p -> {
                            final String name = p.getFileName().toString().toLowerCase();
                            return name.contains("architecture") || 
                                   name.contains("arch") ||
                                   name.equals("structure.md") ||
                                   name.equals("modules.md");
                        })
                        .forEach(documents::add);
            } catch (final IOException e) {
                // Ignore IO errors
            }
        }

        return documents;
    }

    /**
     * Parses an architecture document to extract module information.
     *
     * @param documentPath path to the architecture document
     * @param workspacePath path to the workspace root (for relative paths)
     * @return parsed architecture information
     * @throws IOException if file cannot be read
     */
    public ArchitectureInfo parseArchitectureDocument(
            final Path documentPath,
            final Path workspacePath) throws IOException {
        final String content = Files.readString(documentPath);
        final List<ModuleInfo> modules = extractModules(content);
        
        return new ArchitectureInfo(
                documentPath,
                workspacePath.relativize(documentPath).toString(),
                modules
        );
    }

    /**
     * Extracts module information from document content.
     *
     * @param content document content
     * @return list of extracted modules
     */
    private List<ModuleInfo> extractModules(final String content) {
        final List<ModuleInfo> modules = new ArrayList<>();

        // Try to find module sections
        final Matcher moduleMatcher = MODULE_SECTION_PATTERN.matcher(content);
        
        while (moduleMatcher.find()) {
            String moduleName = null;
            for (int i = 1; i <= moduleMatcher.groupCount(); i++) {
                if (moduleMatcher.group(i) != null) {
                    moduleName = moduleMatcher.group(i).trim();
                    break;
                }
            }

            if (moduleName == null || moduleName.isEmpty()) {
                continue;
            }

            // Extract path
            final int sectionStart = moduleMatcher.end();
            final int nextSection = findNextSection(content, sectionStart);
            final String sectionContent = content.substring(sectionStart, nextSection);

            String path = extractPath(sectionContent, moduleName);
            final String description = extractDescription(sectionContent);

            modules.add(new ModuleInfo(moduleName, path, description));
        }

        // If no modules found with patterns, try to infer from common structures
        if (modules.isEmpty()) {
            modules.addAll(inferModulesFromContent(content));
        }

        return modules;
    }

    /**
     * Extracts path pattern from section content.
     */
    private String extractPath(final String content, final String moduleName) {
        final Matcher pathMatcher = PATH_PATTERN.matcher(content);
        if (pathMatcher.find()) {
            return pathMatcher.group(1).trim();
        }

        // Try to infer path from module name
        return inferPathFromModuleName(moduleName);
    }

    /**
     * Extracts description from section content.
     */
    private String extractDescription(final String content) {
        final Matcher descMatcher = DESCRIPTION_PATTERN.matcher(content);
        if (descMatcher.find()) {
            return descMatcher.group(1).trim();
        }
        return null;
    }

    /**
     * Infers path pattern from module name.
     */
    private String inferPathFromModuleName(final String moduleName) {
        final String normalized = moduleName.toLowerCase()
                .replaceAll("[^a-z0-9]+", "")
                .replaceAll("module|layer|package|component", "");

        // Common patterns
        if (normalized.contains("domain")) {
            return "src/main/java/**/domain/**";
        } else if (normalized.contains("application") || normalized.contains("app")) {
            return "src/main/java/**/application/**";
        } else if (normalized.contains("infrastructure") || normalized.contains("infra")) {
            return "src/main/java/**/infrastructure/**";
        } else if (normalized.contains("presentation") || normalized.contains("web") || normalized.contains("api")) {
            return "src/main/java/**/presentation/**";
        } else {
            return "src/main/java/**/" + normalized + "/**";
        }
    }

    /**
     * Infers modules from document content when explicit sections are not found.
     */
    private List<ModuleInfo> inferModulesFromContent(final String content) {
        final List<ModuleInfo> modules = new ArrayList<>();

        // Look for common architectural patterns mentioned in text
        final String lowerContent = content.toLowerCase();

        if (lowerContent.contains("domain") || lowerContent.contains("business logic")) {
            modules.add(new ModuleInfo("domain", "src/main/java/**/domain/**", 
                    "Domain layer containing business logic"));
        }

        if (lowerContent.contains("application") || lowerContent.contains("use case")) {
            modules.add(new ModuleInfo("application", "src/main/java/**/application/**",
                    "Application layer for use cases"));
        }

        if (lowerContent.contains("infrastructure") || lowerContent.contains("persistence")) {
            modules.add(new ModuleInfo("infrastructure", "src/main/java/**/infrastructure/**",
                    "Infrastructure layer for external integrations"));
        }

        if (lowerContent.contains("presentation") || lowerContent.contains("controller") || 
            lowerContent.contains("rest") || lowerContent.contains("api")) {
            modules.add(new ModuleInfo("presentation", "src/main/java/**/presentation/**",
                    "Presentation layer for user interface"));
        }

        return modules;
    }

    /**
     * Finds the start of the next section.
     */
    private int findNextSection(final String content, final int start) {
        final Pattern nextSectionPattern = Pattern.compile("^##+\\s+", Pattern.MULTILINE);
        final Matcher matcher = nextSectionPattern.matcher(content);
        
        if (matcher.find(start)) {
            return matcher.start();
        }
        return content.length();
    }

    /**
     * Represents parsed architecture information.
     */
    public static final class ArchitectureInfo {
        private final Path documentPath;
        private final String relativePath;
        private final List<ModuleInfo> modules;

        public ArchitectureInfo(
                final Path documentPath,
                final String relativePath,
                final List<ModuleInfo> modules) {
            this.documentPath = documentPath;
            this.relativePath = relativePath;
            this.modules = modules;
        }

        public Path getDocumentPath() {
            return documentPath;
        }

        public String getRelativePath() {
            return relativePath;
        }

        public List<ModuleInfo> getModules() {
            return modules;
        }
    }

    /**
     * Represents a module extracted from architecture documentation.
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
