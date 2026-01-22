package io.axiom.persistence.repository;

import io.axiom.persistence.entity.ModuleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data repository for ModuleStatus entities.
 */
@Repository
public interface ModuleStatusRepository extends JpaRepository<ModuleStatus, Long> {

    /**
     * Finds all module statuses for a validation run.
     *
     * @param validationRunId validation run ID
     * @return list of module statuses
     */
    List<ModuleStatus> findByValidationRunId(Long validationRunId);
}
