package com.examples.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
 
@Configuration(proxyBeanMethods = false)
@EnableWebSecurity
public class SecurityConfig {
 
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
 
    
    @Bean
    public UserDetailsManager userDetailsService(
            DataSource dataSource,
            PasswordEncoder encoder) {
 
        JdbcUserDetailsManager manager =
                new JdbcUserDetailsManager(dataSource);
 
        if (!manager.userExists("kishore")) {
            manager.createUser(
                User.withUsername("kishore")
                    .password(encoder.encode("12345"))
                    .roles("USER")// ROLE_USER
                    .build()
            );
        }
 
        if (!manager.userExists("prakash")) {
            manager.createUser(
                User.withUsername("prakash")
                    .password(encoder.encode("56789"))
                    .roles("ADMIN")
                    .build()
            );
        }
 
        return manager;
    }
	
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {
 
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .requestMatchers("/api/user/**")
                    .hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults())
            .formLogin(Customizer.withDefaults());
 
        return http.build();
    }
}