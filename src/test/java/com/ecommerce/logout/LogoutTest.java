package com.ecommerce.logout;

import com.ecommerce.service.Authentication;
import com.ecommerce.service.AuthenticationService;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * TestNG tests for local logout and session simulation.
 * Note: These tests verify local Java logic only, not the live website.
 */
public class LogoutTest {

    private Authentication authentication;

    @BeforeMethod
    public void setUp() {
        authentication = new AuthenticationService();
    }

    // Test 1: Successful logout after valid login
    @Test
    public void testSuccessfulLogout() {
        Assert.assertTrue(authentication.login("test@example.com", "Test@123"),
                "Valid login should succeed");
        Assert.assertTrue(authentication.isLoggedIn(),
                "Session should be active after login");

        Assert.assertTrue(authentication.logout(),
                "Logout should succeed when session is active");
        Assert.assertFalse(authentication.isLoggedIn(),
                "Session should be cleared after logout");
    }

    // Test 2: Logout attempted without logging in
    @Test
    public void testLogoutWithoutLogin() {
        Assert.assertFalse(authentication.isLoggedIn(),
                "Session should initially be inactive");
        Assert.assertFalse(authentication.logout(),
                "Logout without an active session should return false");
        Assert.assertFalse(authentication.isLoggedIn(),
                "Session should remain inactive");
    }

    // Test 3: Repeated logout after session is already cleared
    @Test
    public void testRepeatedLogout() {
        Assert.assertTrue(authentication.login("test@example.com", "Test@123"),
                "Valid login should succeed");
        Assert.assertTrue(authentication.logout(),
                "First logout should succeed");
        Assert.assertFalse(authentication.logout(),
                "Second logout should return false because session is already cleared");
        Assert.assertFalse(authentication.isLoggedIn(),
                "Session should remain inactive after repeated logout");
    }

    // Test 4: Logging in again after logout
    @Test
    public void testLoginAfterLogout() {
        Assert.assertTrue(authentication.login("test@example.com", "Test@123"),
                "Initial login should succeed");
        Assert.assertTrue(authentication.logout(),
                "Logout should succeed");
        Assert.assertFalse(authentication.isLoggedIn(),
                "Session should be inactive after logout");

        Assert.assertTrue(authentication.login("test@example.com", "Test@123"),
                "User should be able to log in again after logout");
        Assert.assertTrue(authentication.isLoggedIn(),
                "Session should become active again after re-login");
    }

    // Test 5: Failed login does not create an active session
    @Test
    public void testFailedLoginDoesNotCreateSession() {
        Assert.assertFalse(authentication.login("test@example.com", "WrongPassword123"),
                "Login with incorrect password should fail");
        Assert.assertFalse(authentication.isLoggedIn(),
                "Failed login must not create an active session");
        Assert.assertFalse(authentication.logout(),
                "Logout should return false when no session was created");
    }
}
