package io.axiom.domainloader;

import io.axiom.core.Roadmap;
import io.axiom.core.Roadmap.Module;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Generates Roadmap instances from architecture documentation.
 */
public final class ArchitectureRoadmapGenerator {

    /**
     * Generates a roadmap from architecture information.
     *
     * @param architectureInfo parsed architecture information
     * @return generated roadmap
     */
    public Roadmap generateRoadmap(
            final ArchitectureDocumentParser.ArchitectureInfo architectureInfo) {
        
        final String documentName = extractDocumentName(architectureInfo.getRelativePath());
        final String roadmapId = generateRoadmapId(documentName);
        
        final List<Module> modules = architectureInfo.getModules().stream()
                .map(mi -> new Module(
                        mi.getName(),
                        mi.getPath(),
                        mi.getDescription()))
                .collect(Collectors.toList());

        return new Roadmap(
                roadmapId,
                "1.0.0",
                "Roadmap from " + documentName,
                "Auto-generated roadmap from architecture documentation at " 
                        + architectureInfo.getRelativePath(),
                modules
        );
    }

    /**
     * Extracts a document name from the relative path.
     */
    private String extractDocumentName(final String relativePath) {
        final String name = relativePath
                .replaceAll("^.*/", "")
                .replaceAll("\\.md$", "")
                .replaceAll("[-_]", " ");
        
        return capitalizeWords(name);
    }

    /**
     * Generates a roadmap ID from document name.
     */
    private String generateRoadmapId(final String documentName) {
        return documentName.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "")
                + "-from-docs";
    }

    /**
     * Capitalizes words in a string.
     */
    private String capitalizeWords(final String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        
        final String[] words = str.split("\\s+");
        final StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            if (!words[i].isEmpty()) {
                result.append(Character.toUpperCase(words[i].charAt(0)))
                      .append(words[i].substring(1).toLowerCase());
            }
        }
        
        return result.toString();
    }
}
