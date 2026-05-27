package com.example.auth.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.entity.User;

/**
 * Repository interface for User entity.
 * Handles database operations for users.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds user by username.
     */
    Optional<User> findByUsername(String username);
}
