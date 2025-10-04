package com.challenge.api.service;

/**
 * Exception thrown when attempting to create an employee with an email that already exists.
 */
public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
