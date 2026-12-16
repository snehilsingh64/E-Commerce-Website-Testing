package com.ecommerce.registration;

import com.ecommerce.model.AccountStore;
import com.ecommerce.service.Authentication;
import com.ecommerce.service.AuthenticationService;
import com.ecommerce.service.Registration;
import com.ecommerce.service.RegistrationService;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * TestNG tests for local user registration simulation.
 * Note: These tests verify local Java logic only, not the live website.
 */
public class RegistrationTest {

    private Registration registration;

    @BeforeMethod
    public void setUp() {
        registration = new RegistrationService();
    }

    // Test 1: Valid registration details
    @Test
    public void testValidRegistration() {
        boolean result = registration.register("Snehil Singh", "newuser@example.com", "Pass@123");
        Assert.assertTrue(result, "Valid registration details should be accepted");
        Assert.assertTrue(registration.isEmailRegistered("newuser@example.com"),
                "Registered email should be stored in the local simulation");
    }

    // Test 2: Empty name
    @Test
    public void testEmptyName() {
        Assert.assertFalse(registration.register("", "newuser@example.com", "Pass@123"),
                "Empty name should be rejected");
    }

    // Test 3: Empty email
    @Test
    public void testEmptyEmail() {
        Assert.assertFalse(registration.register("Snehil Singh", "", "Pass@123"),
                "Empty email should be rejected");
    }

    // Test 4: Invalid email format
    @Test
    public void testInvalidEmailFormat() {
        Assert.assertFalse(registration.register("Snehil Singh", "snehil123", "Pass@123"),
                "Invalid email format should be rejected");
    }

    // Test 5: Empty password
    @Test
    public void testEmptyPassword() {
        Assert.assertFalse(registration.register("Snehil Singh", "newuser@example.com", ""),
                "Empty password should be rejected");
    }

    // Test 6: Duplicate email registration
    @Test
    public void testDuplicateEmailRegistration() {
        Assert.assertFalse(registration.register("Another User", "test@example.com", "Pass@123"),
                "Duplicate email registration should be rejected");
    }

    // Test 7: Newly registered user can log in using shared AccountStore
    @Test
    public void testRegisteredUserCanLoginWithSharedAccountStore() {
        AccountStore sharedStore = new AccountStore();
        Registration sharedRegistration = new RegistrationService(sharedStore);
        Authentication sharedAuthentication = new AuthenticationService(sharedStore);

        boolean registered = sharedRegistration.register("Aarav Sharma", "aarav@example.com", "Secure@123");
        Assert.assertTrue(registered, "New fictional user should register successfully");

        boolean loggedIn = sharedAuthentication.login("aarav@example.com", "Secure@123");
        Assert.assertTrue(loggedIn, "Newly registered user should be able to log in with correct credentials");
    }
}
