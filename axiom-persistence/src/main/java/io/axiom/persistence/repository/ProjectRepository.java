package io.axiom.persistence.repository;

import io.axiom.persistence.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data repository for Project entities.
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /**
     * Finds a project by name.
     *
     * @param name project name
     * @return optional project
     */
    Optional<Project> findByName(String name);
}
