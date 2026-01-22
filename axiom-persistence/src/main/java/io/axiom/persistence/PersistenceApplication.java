package io.axiom.persistence;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

/**
 * Spring Boot application for persistence layer.
 * This can be used standalone or embedded in other applications.
 */
@SpringBootApplication
@EnableConfigurationProperties
@ComponentScan(basePackages = {
    "io.axiom.persistence",
    "io.axiom.application",
    "io.axiom.api"
})
public class PersistenceApplication {

    /**
     * Main entry point.
     *
     * @param args command line arguments
     */
    public static void main(final String[] args) {
        SpringApplication.run(PersistenceApplication.class, args);
    }
}
