package com.ecommerce.service;

/**
 * Defines authentication and session operations for local simulation.
 * Demonstrates Abstraction by hiding implementation details from tests.
 */
public interface Authentication {

    boolean isValidEmail(String email);

    boolean validateLoginFields(String email, String password);

    boolean login(String email, String password);

    boolean logout();

    boolean isLoggedIn();
}
