package io.axiom.core;

import com.github.javaparser.ast.CompilationUnit;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Represents the analysis result of a codebase.
 * Contains parsed compilation units and extracted code elements.
 */
public final class CodebaseAnalysis {

    /** Map of file paths to parsed compilation units. */
    private final Map<String, CompilationUnit> compilationUnits;

    /** List of detected entity class names. */
    private final List<String> entities;

    /** List of detected service class names. */
    private final List<String> services;

    /** List of detected state machine class names. */
    private final List<String> stateMachines;

    /** List of detected relationship class names. */
    private final List<String> relationships;

    /** List of detected enum class names. */
    private final List<String> enums;

    /** List of detected reference class names. */
    private final List<String> references;

    /**
     * Creates a new CodebaseAnalysis instance.
     *
     * @param compilationUnits map of file paths to compilation units
     * @param entities list of entity class names
     * @param services list of service class names
     * @param stateMachines list of state machine class names
     * @param relationships list of relationship class names
     * @param enums list of enum class names
     * @param references list of reference class names
     */
    public CodebaseAnalysis(
            final Map<String, CompilationUnit> compilationUnits,
            final List<String> entities,
            final List<String> services,
            final List<String> stateMachines,
            final List<String> relationships,
            final List<String> enums,
            final List<String> references) {
        this.compilationUnits = new ConcurrentHashMap<>(
                Objects.requireNonNull(compilationUnits, "Compilation units cannot be null"));
        this.entities = Collections.unmodifiableList(
                Objects.requireNonNull(entities, "Entities cannot be null"));
        this.services = Collections.unmodifiableList(
                Objects.requireNonNull(services, "Services cannot be null"));
        this.stateMachines = Collections.unmodifiableList(
                Objects.requireNonNull(stateMachines, "State machines cannot be null"));
        this.relationships = Collections.unmodifiableList(
                Objects.requireNonNull(relationships, "Relationships cannot be null"));
        this.enums = Collections.unmodifiableList(
                Objects.requireNonNull(enums, "Enums cannot be null"));
        this.references = Collections.unmodifiableList(
                Objects.requireNonNull(references, "References cannot be null"));
    }

    /**
     * Gets the compilation units map.
     *
     * @return map of file paths to compilation units
     */
    public Map<String, CompilationUnit> getCompilationUnits() {
        return compilationUnits;
    }

    /**
     * Gets the list of entity class names.
     *
     * @return list of entity names
     */
    public List<String> getEntities() {
        return entities;
    }

    /**
     * Gets the list of service class names.
     *
     * @return list of service names
     */
    public List<String> getServices() {
        return services;
    }

    /**
     * Gets the list of state machine class names.
     *
     * @return list of state machine names
     */
    public List<String> getStateMachines() {
        return stateMachines;
    }

    /**
     * Gets the list of relationship class names.
     *
     * @return list of relationship names
     */
    public List<String> getRelationships() {
        return relationships;
    }

    /**
     * Gets the list of enum class names.
     *
     * @return list of enum names
     */
    public List<String> getEnums() {
        return enums;
    }

    /**
     * Gets the list of reference class names.
     *
     * @return list of reference names
     */
    public List<String> getReferences() {
        return references;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final CodebaseAnalysis that = (CodebaseAnalysis) obj;
        return Objects.equals(compilationUnits, that.compilationUnits)
                && Objects.equals(entities, that.entities)
                && Objects.equals(services, that.services)
                && Objects.equals(stateMachines, that.stateMachines)
                && Objects.equals(relationships, that.relationships)
                && Objects.equals(enums, that.enums)
                && Objects.equals(references, that.references);
    }

    @Override
    public int hashCode() {
        return Objects.hash(compilationUnits, entities, services, stateMachines,
                relationships, enums, references);
    }

    @Override
    public String toString() {
        return "CodebaseAnalysis{"
                + "entities=" + entities.size()
                + ", services=" + services.size()
                + ", stateMachines=" + stateMachines.size()
                + ", relationships=" + relationships.size()
                + ", enums=" + enums.size()
                + ", references=" + references.size()
                + ", compilationUnits=" + compilationUnits.size()
                + '}';
    }
}
