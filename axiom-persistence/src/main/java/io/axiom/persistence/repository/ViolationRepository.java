package io.axiom.persistence.repository;

import io.axiom.persistence.entity.Violation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data repository for Violation entities.
 */
@Repository
public interface ViolationRepository extends JpaRepository<Violation, Long> {

    /**
     * Finds all violations for a validation run.
     *
     * @param validationRunId validation run ID
     * @return list of violations
     */
    List<Violation> findByValidationRunId(Long validationRunId);
}
