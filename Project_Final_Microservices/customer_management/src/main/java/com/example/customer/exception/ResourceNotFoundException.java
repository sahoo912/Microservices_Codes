package com.example.customer.exception;

/**
 * Exception thrown when a resource is not found in database.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}