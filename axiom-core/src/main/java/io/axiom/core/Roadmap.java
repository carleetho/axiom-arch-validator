package io.axiom.core;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Objects;

/**
 * Represents a roadmap that defines the architectural structure and modules
 * for domain validation.
 */
public final class Roadmap {

    /** Unique identifier for the roadmap. */
    private final String id;

    /** Version of the roadmap schema. */
    private final String version;

    /** Display name of the roadmap. */
    private final String name;

    /** Description of the roadmap purpose. */
    private final String description;

    /** List of modules defined in the roadmap. */
    private final List<Module> modules;

    /**
     * Creates a new Roadmap instance.
     *
     * @param id unique identifier for the roadmap
     * @param version version of the roadmap schema
     * @param name display name of the roadmap
     * @param description description of the roadmap purpose
     * @param modules list of modules defined in the roadmap
     */
    @JsonCreator
    // CHECKSTYLE:OFF: HiddenField - Parameter names must match JSON properties
    public Roadmap(
            @JsonProperty("id") final String id,
            @JsonProperty("version") final String version,
            @JsonProperty("name") final String name,
            @JsonProperty("description") final String description,
            @JsonProperty("modules") final List<Module> modules) {
        // CHECKSTYLE:ON: HiddenField
        this.id = Objects.requireNonNull(
                id, "Roadmap id cannot be null");
        this.version = Objects.requireNonNull(
                version, "Roadmap version cannot be null");
        this.name = Objects.requireNonNull(
                name, "Roadmap name cannot be null");
        this.description = description;
        this.modules = Objects.requireNonNull(
                modules, "Roadmap modules cannot be null");
    }

    /**
     * Gets the unique identifier of the roadmap.
     *
     * @return roadmap identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the version of the roadmap schema.
     *
     * @return roadmap version
     */
    public String getVersion() {
        return version;
    }

    /**
     * Gets the display name of the roadmap.
     *
     * @return roadmap name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the description of the roadmap.
     *
     * @return roadmap description, may be null
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the list of modules defined in the roadmap.
     *
     * @return list of modules
     */
    public List<Module> getModules() {
        return modules;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Roadmap roadmap = (Roadmap) obj;
        return Objects.equals(id, roadmap.id)
                && Objects.equals(version, roadmap.version)
                && Objects.equals(name, roadmap.name)
                && Objects.equals(description, roadmap.description)
                && Objects.equals(modules, roadmap.modules);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version, name, description, modules);
    }

    @Override
    public String toString() {
        return "Roadmap{"
                + "id='" + id + '\''
                + ", version='" + version + '\''
                + ", name='" + name + '\''
                + ", description='" + description + '\''
                + ", modules=" + modules
                + '}';
    }

    /**
     * Represents a module within a roadmap.
     */
    public static final class Module {

        /** Name of the module. */
        private final String name;

        /** Path pattern for the module. */
        private final String path;

        /** Description of the module. */
        private final String description;

        /**
         * Creates a new Module instance.
         *
         * @param name name of the module
         * @param path path pattern for the module
         * @param description description of the module
         */
        @JsonCreator
        // CHECKSTYLE:OFF: HiddenField - Parameter names must match JSON properties
        public Module(
                @JsonProperty("name") final String name,
                @JsonProperty("path") final String path,
                @JsonProperty("description") final String description) {
            // CHECKSTYLE:ON: HiddenField
            this.name = Objects.requireNonNull(
                    name, "Module name cannot be null");
            this.path = Objects.requireNonNull(
                    path, "Module path cannot be null");
            this.description = description;
        }

        /**
         * Gets the name of the module.
         *
         * @return module name
         */
        public String getName() {
            return name;
        }

        /**
         * Gets the path pattern for the module.
         *
         * @return module path
         */
        public String getPath() {
            return path;
        }

        /**
         * Gets the description of the module.
         *
         * @return module description, may be null
         */
        public String getDescription() {
            return description;
        }

        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            final Module module = (Module) obj;
            return Objects.equals(name, module.name)
                    && Objects.equals(path, module.path)
                    && Objects.equals(description, module.description);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, path, description);
        }

        @Override
        public String toString() {
            return "Module{"
                    + "name='" + name + '\''
                    + ", path='" + path + '\''
                    + ", description='" + description + '\''
                    + '}';
        }
    }
}
