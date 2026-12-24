package com.usermanagement.user_management_system.common.response.constants;

/**
 * @author Rajan kumar
 * @version 1.0
 * Practise_Project
 * @since 7/17/2026
 */
public interface ErrorCodes {
    String USER_NOT_FOUND = "USER_404";
    String USER_ALREADY_EXISTS = "USER_409";
    String VALIDATION_ERROR = "VALIDATION_400";
    String INTERNAL_SERVER_ERROR = "SERVER_500";
    String WRONG_PASSWORD = "AUTH_401";

}
