package com.ecommerce.service;

import com.ecommerce.model.AccountStore;

/**
 * Local simulation of login validation, authentication, and session management.
 * Uses a shared AccountStore and maintains session state in a private field.
 * This class does not connect to or automate the live website.
 */
public class AuthenticationService implements Authentication {

    private static final String EMAIL_REGEX = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";

    private final AccountStore accountStore;
    private boolean loggedIn;

    public AuthenticationService() {
        this(new AccountStore());
    }

    public AuthenticationService(AccountStore accountStore) {
        this.accountStore = accountStore;
        this.loggedIn = false;
    }

    @Override
    public boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }

    @Override
    public boolean validateLoginFields(String email, String password) {
        return isValidEmail(email)
                && password != null
                && !password.isBlank();
    }

    @Override
    public boolean login(String email, String password) {
        boolean authenticated = validateLoginFields(email, password)
                && accountStore != null
                && accountStore.authenticate(email, password);
        if (authenticated) {
            loggedIn = true;
        }
        return authenticated;
    }

    @Override
    public boolean logout() {
        if (!loggedIn) {
            return false;
        }
        loggedIn = false;
        return true;
    }

    @Override
    public boolean isLoggedIn() {
        return loggedIn;
    }
}
