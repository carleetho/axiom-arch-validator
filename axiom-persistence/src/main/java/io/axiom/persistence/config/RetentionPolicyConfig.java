package io.axiom.persistence.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for data retention policy.
 */
@Configuration
@ConfigurationProperties(prefix = "axiom.retention")
public class RetentionPolicyConfig {

    /** Retention period in days. */
    private int days = 30;

    /**
     * Gets the retention period in days.
     *
     * @return retention days
     */
    public int getDays() {
        return days;
    }

    /**
     * Sets the retention period in days.
     *
     * @param days retention days
     */
    public void setDays(final int days) {
        this.days = days;
    }
}
