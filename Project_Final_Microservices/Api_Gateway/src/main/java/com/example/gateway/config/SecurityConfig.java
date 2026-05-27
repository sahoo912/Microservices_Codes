package com.example.gateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.gateway.filter.JwtAuthenticationFilter;

/**
 * Security configuration for API Gateway.
 * Handles JWT validation and role-based access control for all routes.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtFilter;

    /**
     * Configures security rules for routing requests.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})

            .authorizeHttpRequests(auth -> auth

                // Public endpoints (login, register, Swagger)
                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()
                .requestMatchers("/auth/v3/api-docs").permitAll()

                .requestMatchers(
                        "/auth/**",
                        "/swagger-ui/**", "/swagger-ui.html",
                        "/v3/api-docs", "/v3/api-docs/**",
                        "/customer/v3/api-docs/**",
                        "/auth/v3/api-docs/**",
                        "/audit/v3/api-docs/**"
                ).permitAll()

                // Customer APIs
                .requestMatchers("/customer/save/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/customer/delete/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/customer/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/customer/**").hasRole("ADMIN")

                // Audit APIs (Admin only)
                .requestMatchers("/audit/**").hasRole("ADMIN")

                // Read APIs (User + Admin)
                .requestMatchers(HttpMethod.GET, "/customer/id/**").hasAnyRole("ADMIN", "USER")
                .requestMatchers("/customer/me").hasAnyRole("ADMIN", "USER")

                // All other requests require authentication
                .anyRequest().authenticated()
            )

            // Stateless session (JWT-based authentication)
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        // Add JWT filter before default authentication filter
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Configures CORS settings.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowCredentials(true);
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.addExposedHeader("Authorization");

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }
}