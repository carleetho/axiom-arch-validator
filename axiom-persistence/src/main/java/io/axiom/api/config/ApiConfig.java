package io.axiom.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuration for REST API layer.
 * Includes CORS configuration and OpenAPI documentation setup.
 */
@Configuration
public class ApiConfig implements WebMvcConfigurer {

    /**
     * Configures CORS for web UI integration.
     *
     * @param registry CORS registry
     */
    @Override
    public void addCorsMappings(final CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*") // In production, specify actual origins
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .maxAge(3600);
    }

    /**
     * Configures OpenAPI documentation.
     *
     * @return OpenAPI configuration
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AXIOM Architecture Validator API")
                        .version("1.0.0")
                        .description(
                                "REST API for AXIOM Architecture Validator. "
                                + "Provides endpoints for project management, "
                                + "validation operations, and roadmap retrieval.")
                        .contact(new Contact()
                                .name("AXIOM Team")
                                .email("support@axiom.io"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
