package com.ecommerce.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Shared in-memory store for user accounts in local simulation.
 * Demonstrates Encapsulation by keeping the account map private
 * and exposing only controlled public methods without exposing passwords.
 */
public class AccountStore {

    private final Map<String, UserAccount> accountsByEmail;

    public AccountStore() {
        this.accountsByEmail = new HashMap<>();
        // Default fictional account for local login and duplicate-email tests
        addAccount(new UserAccount("Test User", "test@example.com", "Test@123"));
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }

    public boolean existsByEmail(String email) {
        String key = normalizeEmail(email);
        return key != null && accountsByEmail.containsKey(key);
    }

    public boolean addAccount(UserAccount account) {
        if (account == null || account.getEmail() == null) {
            return false;
        }
        String key = normalizeEmail(account.getEmail());
        if (accountsByEmail.containsKey(key)) {
            return false;
        }
        accountsByEmail.put(key, account);
        return true;
    }

    public boolean authenticate(String email, String password) {
        String key = normalizeEmail(email);
        if (key == null) {
            return false;
        }
        UserAccount account = accountsByEmail.get(key);
        return account != null && account.matchesCredentials(email, password);
    }
}
