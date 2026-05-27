package com.example.gateway.swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Swagger configuration for Gateway.
 * Enables JWT authentication and documents API usage.
 */
@Configuration
public class SwaggerConfig {

    /**
     * Configures OpenAPI with JWT security and basic API info.
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // API details
                .info(new Info()
                        .title("Gateway API")
                        .version("1.0")
                        .description("Login first → get JWT → use Authorize button")
                )
                // Enable JWT authentication in Swagger
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes(
                                "bearerAuth",
                                new SecurityScheme()
                                        .name("Authorization")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                );
    }
}