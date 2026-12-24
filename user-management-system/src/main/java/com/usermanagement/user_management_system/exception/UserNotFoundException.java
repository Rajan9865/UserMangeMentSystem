package com.usermanagement.user_management_system.exception;

/**
 * @author Rajan kumar
 * @version 1.0
 * Practise_Project
 * @since 7/16/2026
 */
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}
