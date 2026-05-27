package com.example.junitproject.config;



import org.springframework.security.config.Customizer;
import java.net.Authenticator.RequestorType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class UserConfigurations {

    // Password Encoder Bean
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // UserDetailsService Bean
    @Bean
    public UserDetailsService userDetailsService(BCryptPasswordEncoder encoder) {

        UserDetails user = User.builder()
                .username("anil")
                .password(encoder.encode("12345"))
                .roles("USER")
                .build();

        UserDetails admin1 = User.builder()
                .username("suresh")
                .password(encoder.encode("67890"))
                .roles("ADMIN")
                .build();

        UserDetails admin2 = User.builder()
                .username("prakash")
                .password(encoder.encode("prakash"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin1, admin2);
    }
    
//    @Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
//		
//		http.authorizeHttpRequests(request -> request
//				.requestMatchers("/balance","/update","/delete").authenticated()
//				.requestMatchers("/","/info").permitAll())
//				.formLogin(Customizer.withDefaults())
//				.httpBasic(Customizer.withDefaults());
//		
//		
//		return http.build();
//	}
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
     
        http
            .authorizeHttpRequests(request -> request
                .requestMatchers("/", "/info").permitAll()
                .requestMatchers("/update", "/delete").hasRole("admin")
                .requestMatchers("/balance","/open").hasAnyRole("admin", "user")
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults())
            .httpBasic(Customizer.withDefaults());
     
        return http.build();
    }
}
