package io.axiom.persistence.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Configuration class for persistence layer.
 */
@Configuration
@EnableJpaRepositories(basePackages = "io.axiom.persistence.repository")
@EntityScan(basePackages = "io.axiom.persistence.entity")
@EnableScheduling
public class PersistenceConfig {
    // Configuration class - annotations provide configuration
}
