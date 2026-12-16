package com.ecommerce.service;

import com.ecommerce.model.AccountStore;
import com.ecommerce.model.UserAccount;

/**
 * Local simulation of user registration and validation.
 * Reuses Authentication for email format validation and AccountStore for shared storage.
 * This class does not connect to or automate the live website.
 */
public class RegistrationService implements Registration {

    private final AccountStore accountStore;
    private final Authentication authentication;

    public RegistrationService() {
        this(new AccountStore());
    }

    public RegistrationService(AccountStore accountStore) {
        this(accountStore, new AuthenticationService(accountStore));
    }

    public RegistrationService(AccountStore accountStore, Authentication authentication) {
        this.accountStore = accountStore;
        this.authentication = authentication;
    }

    @Override
    public boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    @Override
    public boolean validateRegistrationFields(String name, String email, String password) {
        return isValidName(name)
                && authentication.isValidEmail(email)
                && password != null
                && !password.isBlank();
    }

    @Override
    public boolean isEmailRegistered(String email) {
        return accountStore != null && accountStore.existsByEmail(email);
    }

    @Override
    public boolean register(String name, String email, String password) {
        if (accountStore == null
                || !validateRegistrationFields(name, email, password)
                || isEmailRegistered(email)) {
            return false;
        }
        UserAccount newAccount = new UserAccount(name.trim(), email, password);
        return accountStore.addAccount(newAccount);
    }
}
