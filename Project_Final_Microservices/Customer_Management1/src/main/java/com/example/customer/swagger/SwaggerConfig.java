package com.example.customer.swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Swagger configuration for API documentation.
 * Enables JWT (Bearer) authentication in Swagger UI.
 */
@Configuration
public class SwaggerConfig {

    /**
     * Configures OpenAPI with security and basic API info.
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // Enable JWT authentication in Swagger
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components().addSecuritySchemes(
                        "bearerAuth",
                        new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                ))
                // API details
                .info(new Info().title("Customer API").version("1.0"));
    }

}