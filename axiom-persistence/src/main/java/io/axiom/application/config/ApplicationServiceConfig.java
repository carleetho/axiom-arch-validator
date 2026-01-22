package io.axiom.application.config;

import io.axiom.core.CodeAnalyzer;
import io.axiom.core.ValidationEngine;
import io.axiom.core.analyzer.JavaSpringAnalyzer;
import io.axiom.repoconnector.GitRepositoryConnector;
import io.axiom.repoconnector.RepositoryConnector;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for application service layer beans.
 */
@Configuration
public class ApplicationServiceConfig {

    /**
     * Creates a RepositoryConnector bean.
     *
     * @return repository connector
     */
    @Bean
    public RepositoryConnector repositoryConnector() {
        return new GitRepositoryConnector();
    }

    /**
     * Creates a ValidationEngine bean.
     *
     * @return validation engine
     */
    @Bean
    public ValidationEngine validationEngine() {
        return new ValidationEngine();
    }

    /**
     * Creates a CodeAnalyzer bean.
     *
     * @return code analyzer
     */
    @Bean
    public CodeAnalyzer codeAnalyzer() {
        return new JavaSpringAnalyzer();
    }
}
