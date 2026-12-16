package com.ecommerce.service;

/**
 * Defines user registration operations for local simulation.
 * Demonstrates Abstraction by separating test logic from implementation details.
 */
public interface Registration {

    boolean isValidName(String name);

    boolean validateRegistrationFields(String name, String email, String password);

    boolean isEmailRegistered(String email);

    boolean register(String name, String email, String password);
}
