package io.axiom.persistence.repository;

import io.axiom.persistence.entity.Roadmap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for Roadmap entities.
 */
@Repository
public interface RoadmapRepository extends JpaRepository<Roadmap, String> {
}
