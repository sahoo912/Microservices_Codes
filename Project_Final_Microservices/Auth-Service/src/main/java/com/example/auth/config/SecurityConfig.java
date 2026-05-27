package com.example.auth.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.auth.filter.JwtAuthenticationFilter;
import com.example.auth.service.CustomUserDetailsService;


/**
 * Security configuration for Auth Service.
 * Handles authentication, JWT validation, and CORS.
 */

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	@Autowired
	private JwtAuthenticationFilter jwtFilter;
	@Autowired
	private CustomUserDetailsService userDetailsService;

/**
     * Configures security rules and JWT filter.
     */

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	    http.csrf(csrf -> csrf.disable())
        .cors(cors -> {})

	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers(
	                "/auth/**",
	                "/v3/api-docs/**",
	                "/swagger-ui/**",
	                "/swagger-ui.html"
	            ).permitAll()
	            .anyRequest().authenticated()
	        )
	     // Stateless session (JWT-based authentication)
	        .sessionManagement(session ->
	            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	        );

	    http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

	    return http.build();
	}
	
 
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
 
	}
/*
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}
*/
	

	 /**
	     * Authentication manager using custom user details service.
	     */

	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
		AuthenticationManagerBuilder authenticationManagerBuilder = http
				.getSharedObject(AuthenticationManagerBuilder.class);
 
		authenticationManagerBuilder.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
 
		return authenticationManagerBuilder.build();
	}
	

	 /**
	     * Configures CORS settings.
	     */

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
 
		CorsConfiguration config = new CorsConfiguration();
 
		config.setAllowCredentials(true);
 
		config.addAllowedOriginPattern("*"); // ✅ allow all origins (for dev)
 
		config.addAllowedHeader("*"); // ✅ allow Authorization header
		config.addAllowedMethod("*"); // ✅ GET, POST, PUT, DELETE
 
		config.addExposedHeader("Authorization");
 
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", config);
 
		return source;
	}
 
}
 