package com.ecommerce.login;

import com.ecommerce.service.Authentication;
import com.ecommerce.service.AuthenticationService;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * TestNG tests for local login validation and authentication simulation.
 * Note: These tests verify local Java logic only, not the live website.
 */
public class LoginTest {

    private Authentication authentication;

    @BeforeMethod
    public void setUp() {
        authentication = new AuthenticationService();
    }

    // Test 1: Valid email format
    @Test
    public void testValidEmailFormat() {
        Assert.assertTrue(authentication.isValidEmail("test@example.com"),
                "Valid email should be accepted");
    }

    // Test 2: Invalid email format
    @Test
    public void testInvalidEmailFormat() {
        Assert.assertFalse(authentication.isValidEmail("snehil123"),
                "Invalid email should be rejected");
    }

    // Test 3: Empty email
    @Test
    public void testEmptyEmail() {
        Assert.assertFalse(authentication.validateLoginFields("", "Test@123"),
                "Empty email should be rejected");
    }

    // Test 4: Empty password
    @Test
    public void testEmptyPassword() {
        Assert.assertFalse(authentication.validateLoginFields("test@example.com", ""),
                "Empty password should be rejected");
    }

    // Test 5: Both fields empty
    @Test
    public void testEmptyFields() {
        Assert.assertFalse(authentication.validateLoginFields("", ""),
                "Empty fields should be rejected");
    }

    // Test 6: Unregistered email
    @Test
    public void testUnregisteredEmail() {
        Assert.assertFalse(authentication.login("unknown@example.com", "Test@123"),
                "Unregistered user should not be able to login");
    }

    // Test 7: Valid login credentials
    @Test
    public void testValidLogin() {
        Assert.assertTrue(authentication.login("test@example.com", "Test@123"),
                "User should login successfully");
    }

    // Test 8: Incorrect password
    @Test
    public void testIncorrectPassword() {
        Assert.assertFalse(authentication.login("test@example.com", "WrongPassword123"),
                "Incorrect password should be rejected");
    }
}
