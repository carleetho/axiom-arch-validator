package io.axiom.persistence.repository;

import io.axiom.persistence.entity.Project;
import io.axiom.persistence.entity.User;
import io.axiom.persistence.entity.ValidationRun;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for ValidationRunRepository.
 */
@DataJpaTest
@ActiveProfiles("test")
final class ValidationRunRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ValidationRunRepository repository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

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
    void testSaveValidationRunSuccessfully() {
        // Setup: Create validation run
        final ValidationRun run = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                5,
                2);
        run.setCompletedAt(LocalDateTime.now());

        // Action: Save via repository
        final ValidationRun saved = repository.save(run);

        // Expect: Record persisted with all violations and module statuses
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("COMPLETED", saved.getStatus());
        assertEquals(5, saved.getTotalViolations());
        assertEquals(2, saved.getBlockingViolations());
        assertEquals(testProject.getId(), saved.getProject().getId());
        assertEquals(testUser.getId(), saved.getUser().getId());
    }

    @Test
    void testQueryValidationRunsByProject() {
        // Setup: Create multiple validation runs for different projects
        Project project2 = new Project(
                "Project 2",
                "Description 2",
                "https://github.com/test/repo2",
                "budgetpro-construction");
        project2 = projectRepository.save(project2);

        final ValidationRun run1 = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                3,
                1);
        repository.save(run1);

        final ValidationRun run2 = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                2,
                0);
        repository.save(run2);

        final ValidationRun run3 = new ValidationRun(
                project2,
                testUser,
                null,
                "COMPLETED",
                1,
                0);
        repository.save(run3);

        // Action: Call findByProjectId
        final List<ValidationRun> runs = repository.findByProjectId(
                testProject.getId());

        // Expect: Only validation runs for specified project returned
        assertNotNull(runs);
        assertEquals(2, runs.size());
        assertTrue(runs.stream().allMatch(
                r -> r.getProject().getId().equals(testProject.getId())));
    }

    @Test
    void testRetentionPolicyCleanup() {
        // Setup: Create validation runs older than retention period
        final ValidationRun oldRun = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                1,
                0);
        oldRun.setStartedAt(LocalDateTime.now().minusDays(31));
        repository.save(oldRun);

        final ValidationRun recentRun = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                2,
                0);
        recentRun.setStartedAt(LocalDateTime.now().minusDays(5));
        repository.save(recentRun);

        // Action: Execute cleanup job (30 days retention)
        final LocalDateTime cutoffDate = LocalDateTime.now().minusDays(30);
        final int deletedCount = repository.deleteByStartedAtBefore(cutoffDate);

        // Expect: Old validation runs deleted, recent runs retained
        assertEquals(1, deletedCount);
        final List<ValidationRun> remaining = repository.findAll();
        assertEquals(1, remaining.size());
        assertEquals(recentRun.getId(), remaining.get(0).getId());
    }

    @Test
    void testFindByStartedAtBefore() {
        // Setup: Create runs with different dates
        final ValidationRun oldRun = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                1,
                0);
        oldRun.setStartedAt(LocalDateTime.now().minusDays(10));
        repository.save(oldRun);

        final ValidationRun recentRun = new ValidationRun(
                testProject,
                testUser,
                null,
                "COMPLETED",
                2,
                0);
        recentRun.setStartedAt(LocalDateTime.now().minusDays(2));
        repository.save(recentRun);

        // Action: Find runs older than 5 days
        final List<ValidationRun> oldRuns = repository.findByStartedAtBefore(
                LocalDateTime.now().minusDays(5));

        // Expect: Only old run returned
        assertEquals(1, oldRuns.size());
        assertEquals(oldRun.getId(), oldRuns.get(0).getId());
    }
}
