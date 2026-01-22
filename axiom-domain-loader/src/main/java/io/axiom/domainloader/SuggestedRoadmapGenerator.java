package io.axiom.domainloader;

import io.axiom.core.Roadmap;
import io.axiom.core.Roadmap.Module;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Generates suggested roadmaps from code structure analysis.
 */
public final class SuggestedRoadmapGenerator {

    /**
     * Generates a roadmap from code structure information.
     *
     * @param structureInfo analyzed code structure
     * @return generated roadmap
     */
    public Roadmap generateRoadmap(
            final CodeStructureAnalyzer.StructureInfo structureInfo) {
        
        final String roadmapId = generateRoadmapId(structureInfo);
        final String roadmapName = generateRoadmapName(structureInfo);
        final String description = generateDescription(structureInfo);

        final List<Module> modules = structureInfo.getModules().stream()
                .map(mi -> new Module(
                        capitalizeFirst(mi.getName()),
                        normalizePath(mi.getPath()),
                        mi.getDescription()))
                .collect(Collectors.toList());

        return new Roadmap(
                roadmapId,
                "1.0.0",
                roadmapName,
                description,
                modules
        );
    }

    /**
     * Generates a roadmap ID from structure info.
     */
    private String generateRoadmapId(final CodeStructureAnalyzer.StructureInfo structureInfo) {
        final Path workspacePath = structureInfo.getWorkspacePath();
        final String workspaceName = workspacePath.getFileName() != null
                ? workspacePath.getFileName().toString()
                : "project";
        
        return workspaceName.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "")
                + "-suggested";
    }

    /**
     * Generates a roadmap name from structure info.
     */
    private String generateRoadmapName(final CodeStructureAnalyzer.StructureInfo structureInfo) {
        final String pattern = structureInfo.getArchitecturalPattern();
        final String patternName = capitalizeFirst(pattern);
        
        return "Suggested " + patternName + " Roadmap";
    }

    /**
     * Generates a description from structure info.
     */
    private String generateDescription(final CodeStructureAnalyzer.StructureInfo structureInfo) {
        final String pattern = structureInfo.getArchitecturalPattern();
        final int moduleCount = structureInfo.getModules().size();
        
        return String.format(
                "Auto-generated roadmap from code structure analysis. " +
                "Detected %s architecture pattern with %d module(s). " +
                "This roadmap was inferred from the project's package structure.",
                pattern,
                moduleCount
        );
    }

    /**
     * Normalizes a path pattern.
     */
    private String normalizePath(final String path) {
        // Ensure path uses forward slashes and has ** at the end if it's a directory pattern
        String normalized = path.replace("\\", "/");
        
        // If it doesn't end with /** and doesn't have an extension, add /**
        if (!normalized.endsWith("/**") && !normalized.contains(".")) {
            if (!normalized.endsWith("/")) {
                normalized += "/";
            }
            normalized += "**";
        }
        
        return normalized;
    }

    /**
     * Capitalizes the first letter of a string.
     */
    private String capitalizeFirst(final String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1).toLowerCase();
    }
}
