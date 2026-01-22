package io.axiom.persistence.service;

import io.axiom.persistence.config.RetentionPolicyConfig;
import io.axiom.persistence.repository.ValidationRunRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Service for managing data retention policy.
 */
@Service
public class RetentionPolicyService {

    private static final Logger LOGGER = LoggerFactory.getLogger(
            RetentionPolicyService.class);

    private final ValidationRunRepository validationRunRepository;
    private final RetentionPolicyConfig retentionConfig;

    /**
     * Creates a new RetentionPolicyService.
     *
     * @param validationRunRepository validation run repository
     * @param retentionConfig retention policy configuration
     */
    public RetentionPolicyService(
            final ValidationRunRepository validationRunRepository,
            final RetentionPolicyConfig retentionConfig) {
        this.validationRunRepository = validationRunRepository;
        this.retentionConfig = retentionConfig;
    }

    /**
     * Cleans up old validation runs based on retention policy.
     * Runs daily at 2 AM.
     */
    @Scheduled(cron = "0 0 2 * * ?")
    @Transactional
    public void cleanupOldValidationRuns() {
        final int retentionDays = retentionConfig.getDays();
        if (retentionDays <= 0) {
            LOGGER.info("Retention policy disabled (days={}), skipping cleanup",
                    retentionDays);
            return;
        }

        final LocalDateTime cutoffDate = LocalDateTime.now()
                .minusDays(retentionDays);
        LOGGER.info("Cleaning up validation runs older than {} days (before {})",
                retentionDays, cutoffDate);

        final int deletedCount = validationRunRepository
                .deleteByStartedAtBefore(cutoffDate);
        LOGGER.info("Deleted {} old validation runs", deletedCount);
    }

    /**
     * Manually triggers cleanup of old validation runs.
     *
     * @return number of deleted validation runs
     */
    @Transactional
    public int cleanupNow() {
        final int retentionDays = retentionConfig.getDays();
        if (retentionDays <= 0) {
            return 0;
        }

        final LocalDateTime cutoffDate = LocalDateTime.now()
                .minusDays(retentionDays);
        return validationRunRepository.deleteByStartedAtBefore(cutoffDate);
    }
}
