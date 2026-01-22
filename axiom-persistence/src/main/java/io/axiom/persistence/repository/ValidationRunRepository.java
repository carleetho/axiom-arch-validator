package io.axiom.persistence.repository;

import io.axiom.persistence.entity.ValidationRun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Spring Data repository for ValidationRun entities.
 */
@Repository
public interface ValidationRunRepository extends JpaRepository<ValidationRun, Long> {

    /**
     * Finds all validation runs for a project.
     *
     * @param projectId project ID
     * @return list of validation runs
     */
    List<ValidationRun> findByProjectId(Long projectId);

    /**
     * Finds all validation runs for a user.
     *
     * @param userId user ID
     * @return list of validation runs
     */
    List<ValidationRun> findByUserId(Long userId);

    /**
     * Deletes validation runs older than the specified date.
     *
     * @param cutoffDate cutoff date
     * @return number of deleted runs
     */
    @Modifying(clearAutomatically = true)
    @Query("DELETE FROM ValidationRun v WHERE v.startedAt < :cutoffDate")
    int deleteByStartedAtBefore(@Param("cutoffDate") LocalDateTime cutoffDate);

    /**
     * Finds validation runs older than the specified date.
     *
     * @param cutoffDate cutoff date
     * @return list of validation runs
     */
    List<ValidationRun> findByStartedAtBefore(LocalDateTime cutoffDate);
}
