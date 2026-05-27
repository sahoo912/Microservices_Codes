package com.example.auth.service;



import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.auth.service.JwtService; 
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private final JwtService jwtService = new JwtService();

    // ✅ TEST: GENERATE + EXTRACT USERNAME
    @Test
    void testGenerateTokenAndExtractUsername() {

        UserDetails userDetails = new User(
                "testuser",
                "password",
                Collections.singletonList(() -> "ROLE_USER")
        );

        String token = jwtService.generateToken(userDetails);

        assertNotNull(token);

        String username = jwtService.extractUsername(token);

        assertEquals("testuser", username);
    }

    // ✅ TEST: VALID TOKEN
    @Test
    void testValidateTokenSuccess() {

        UserDetails userDetails = new User(
                "testuser",
                "password",
                Collections.singletonList(() -> "ROLE_USER")
        );

        String token = jwtService.generateToken(userDetails);

        boolean isValid = jwtService.validateToken(token, userDetails);

        assertTrue(isValid);
    }

    // ✅ TEST: INVALID USER
    @Test
    void testValidateTokenInvalidUser() {

        UserDetails originalUser = new User(
                "testuser",
                "password",
                Collections.singletonList(() -> "ROLE_USER")
        );

        UserDetails wrongUser = new User(
                "wronguser",
                "password",
                Collections.singletonList(() -> "ROLE_USER")
        );

        String token = jwtService.generateToken(originalUser);

        boolean isValid = jwtService.validateToken(token, wrongUser);

        assertFalse(isValid);
    }

    // ✅ TEST: TOKEN NOT NULL AND WELL FORMED
    @Test
    void testTokenStructure() {

        UserDetails userDetails = new User(
                "testuser",
                "pass",
                Collections.singletonList(() -> "ROLE_USER")
        );

        String token = jwtService.generateToken(userDetails);

        // JWT should have 3 parts
        assertEquals(3, token.split("\\.").length);
    }
}