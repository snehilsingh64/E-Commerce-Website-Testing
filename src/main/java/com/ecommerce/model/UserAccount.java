package com.ecommerce.model;

/**
 * Represents a user account for local login simulation.
 * Demonstrates Encapsulation by keeping account fields private
 * and never exposing the password through a getter.
 */
public class UserAccount {

    private final String name;
    private final String email;
    private final String password;

    public UserAccount(String email, String password) {
        this("", email, password);
    }

    public UserAccount(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    /**
     * Checks whether the provided credentials match this account.
     * Password is verified internally without exposing it.
     */
    public boolean matchesCredentials(String inputEmail, String inputPassword) {
        return email != null
                && inputEmail != null
                && password != null
                && email.trim().equalsIgnoreCase(inputEmail.trim())
                && password.equals(inputPassword);
    }
}
