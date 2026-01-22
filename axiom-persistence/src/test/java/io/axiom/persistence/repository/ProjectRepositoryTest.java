package io.axiom.persistence.repository;

import io.axiom.persistence.entity.Project;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for ProjectRepository.
 */
@DataJpaTest
@ActiveProfiles("test")
final class ProjectRepositoryTest {

    @Autowired
    private ProjectRepository repository;

    @Test
    void testSaveAndFindProject() {
        // Setup: Create project
        final Project project = new Project(
                "Test Project",
                "Test Description",
                "https://github.com/test/repo",
                "budgetpro-construction");

        // Action: Save and find
        final Project saved = repository.save(project);
        final Optional<Project> found = repository.findById(saved.getId());

        // Expect: Project found
        assertTrue(found.isPresent());
        assertEquals("Test Project", found.get().getName());
        assertEquals("budgetpro-construction", found.get().getRoadmapId());
    }

    @Test
    void testFindByName() {
        // Setup: Create and save project
        final Project project = new Project(
                "Unique Project",
                "Description",
                "https://github.com/test/repo",
                "budgetpro-construction");
        repository.save(project);

        // Action: Find by name
        final Optional<Project> found = repository.findByName("Unique Project");

        // Expect: Project found
        assertTrue(found.isPresent());
        assertEquals("Unique Project", found.get().getName());
    }

    @Test
    void testFindByNameNotFound() {
        // Action: Find non-existent project
        final Optional<Project> found = repository.findByName("NonExistent");

        // Expect: Not found
        assertFalse(found.isPresent());
    }
}
