package io.axiom.persistence.repository;

import io.axiom.persistence.entity.Project;
import io.axiom.persistence.entity.User;
import io.axiom.persistence.entity.ValidationRun;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for foreign key constraints.
 */
@DataJpaTest
@ActiveProfiles("test")
final class ForeignKeyConstraintTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ValidationRunRepository validationRunRepository;

    private Project testProject;
    private User testUser;

    @BeforeEach
    void setUp() {
        testProject = new Project(
                "Test Project",
                "Test Description",
                "https://github.com/test/repo",
                "budgetpro-construction");
        testProject = projectRepository.save(testProject);

        testUser = new User("testuser", "test@example.com");
        testUser = userRepository.save(testUser);
    }

    @Test
    void testForeignKeyConstraintsEnforced() {
        // Setup: Attempt to save ValidationRun with invalid project_id
        final Project invalidProject = new Project();
        invalidProject.setId(99999L); // Non-existent ID

        final ValidationRun run = new ValidationRun(
                invalidProject,
                testUser,
                null,
                "COMPLETED",
                0,
                0);

        // Action & Expect: ConstraintViolationException or PersistenceException
        // thrown when trying to persist
        assertThrows(
                PersistenceException.class,
                () -> {
                    entityManager.persist(run);
                    entityManager.flush();
                });
    }

    @Test
    void testValidForeignKeySucceeds() {
        // Setup: Create validation run with valid foreign keys
        final ValidationRun run = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                0,
                0);

        // Action: Save via repository
        final ValidationRun saved = validationRunRepository.save(run);

        // Expect: Successfully saved
        assertNotNull(saved);
        assertNotNull(saved.getId());
    }
}
