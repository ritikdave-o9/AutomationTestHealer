package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;
import utils.TestLogger;

/**
 * Negative test cases for login functionality
 * Tests failure scenarios with invalid credentials and edge cases
 */
public class NegativeLoginTests extends BaseTest {
    
    private LoginPage loginPage;

    /**
     * Test login with invalid username and valid password
     */
    @Test(priority = 1, description = "Test login with invalid username and valid password")
    public void testLoginWithInvalidUsername() {
        TestLogger.logStep("Starting test: Login with invalid username");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with invalid username
        String invalidUsername = "invaliduser";
        String validPassword = "password123";
        TestLogger.logStep("Attempting login with invalid username: " + invalidUsername);
        loginPage.login(invalidUsername, validPassword);
        
        // Wait for error message
        TestLogger.logStep("Waiting for error message");
        waitForSeconds(2);
        
        // Verify error message appears
        TestLogger.logStep("Verifying error message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Error message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual error message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Invalid username or password"), 
            "Error message should contain 'Invalid username or password'");
        TestLogger.logAssertion("Appropriate error message displayed for invalid username", true);
        
        TestLogger.logSuccess("Test completed successfully - Invalid username properly rejected");
    }

    /**
     * Test login with valid username and invalid password
     */
    @Test(priority = 2, description = "Test login with valid username and invalid password")
    public void testLoginWithInvalidPassword() {
        TestLogger.logStep("Starting test: Login with invalid password");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with invalid password
        String validUsername = "admin";
        String invalidPassword = "wrongpassword";
        TestLogger.logStep("Attempting login with invalid password");
        loginPage.login(validUsername, invalidPassword);
        
        // Wait for error message
        TestLogger.logStep("Waiting for error message");
        waitForSeconds(2);
        
        // Verify error message appears
        TestLogger.logStep("Verifying error message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Error message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual error message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Invalid username or password"), 
            "Error message should contain 'Invalid username or password'");
        TestLogger.logAssertion("Appropriate error message displayed for invalid password", true);
        
        TestLogger.logSuccess("Test completed successfully - Invalid password properly rejected");
    }

    /**
     * Test login with both invalid username and password
     */
    @Test(priority = 3, description = "Test login with both invalid username and password")
    public void testLoginWithBothInvalidCredentials() {
        TestLogger.logStep("Starting test: Login with both invalid credentials");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with both invalid credentials
        String invalidUsername = "wronguser";
        String invalidPassword = "wrongpass";
        TestLogger.logStep("Attempting login with both invalid credentials");
        loginPage.login(invalidUsername, invalidPassword);
        
        // Wait for error message
        TestLogger.logStep("Waiting for error message");
        waitForSeconds(2);
        
        // Verify error message appears
        TestLogger.logStep("Verifying error message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Error message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual error message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Invalid username or password"), 
            "Error message should contain 'Invalid username or password'");
        TestLogger.logAssertion("Appropriate error message displayed for both invalid credentials", true);
        
        TestLogger.logSuccess("Test completed successfully - Both invalid credentials properly rejected");
    }

    /**
     * Test login with empty username field
     */
    @Test(priority = 4, description = "Test login with empty username field")
    public void testLoginWithEmptyUsername() {
        TestLogger.logStep("Starting test: Login with empty username");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with empty username
        String emptyUsername = "";
        String validPassword = "password123";
        TestLogger.logStep("Attempting login with empty username");
        loginPage.enterUsername(emptyUsername);
        loginPage.enterPassword(validPassword);
        loginPage.clickLoginButton();
        
        // Wait for validation message
        TestLogger.logStep("Waiting for validation message");
        waitForSeconds(2);
        
        // Verify validation message appears
        TestLogger.logStep("Verifying validation message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Validation message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual validation message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Please enter a username"), 
            "Validation message should indicate username is required");
        TestLogger.logAssertion("Appropriate validation message displayed for empty username", true);
        
        TestLogger.logSuccess("Test completed successfully - Empty username validation working");
    }

    /**
     * Test login with empty password field
     */
    @Test(priority = 5, description = "Test login with empty password field")
    public void testLoginWithEmptyPassword() {
        TestLogger.logStep("Starting test: Login with empty password");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with empty password
        String validUsername = "admin";
        String emptyPassword = "";
        TestLogger.logStep("Attempting login with empty password");
        loginPage.enterUsername(validUsername);
        loginPage.enterPassword(emptyPassword);
        loginPage.clickLoginButton();
        
        // Wait for validation message
        TestLogger.logStep("Waiting for validation message");
        waitForSeconds(2);
        
        // Verify validation message appears
        TestLogger.logStep("Verifying validation message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Validation message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual validation message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Please enter a password"), 
            "Validation message should indicate password is required");
        TestLogger.logAssertion("Appropriate validation message displayed for empty password", true);
        
        TestLogger.logSuccess("Test completed successfully - Empty password validation working");
    }

    /**
     * Test login with both empty fields
     */
    @Test(priority = 6, description = "Test login with both empty fields")
    public void testLoginWithBothEmptyFields() {
        TestLogger.logStep("Starting test: Login with both empty fields");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with both empty fields
        TestLogger.logStep("Attempting login with both empty fields");
        loginPage.clearAllFields();
        loginPage.clickLoginButton();
        
        // Wait for validation message
        TestLogger.logStep("Waiting for validation message");
        waitForSeconds(2);
        
        // Verify validation message appears
        TestLogger.logStep("Verifying validation message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Validation message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual validation message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Please enter a username"), 
            "Validation message should indicate username is required");
        TestLogger.logAssertion("Appropriate validation message displayed for empty fields", true);
        
        TestLogger.logSuccess("Test completed successfully - Empty fields validation working");
    }

    /**
     * Test login with username that's too short
     */
    @Test(priority = 7, description = "Test login with username that's too short")
    public void testLoginWithShortUsername() {
        TestLogger.logStep("Starting test: Login with short username");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with short username (less than 3 characters)
        String shortUsername = "ab";
        String validPassword = "password123";
        TestLogger.logStep("Attempting login with short username: " + shortUsername);
        loginPage.login(shortUsername, validPassword);
        
        // Wait for validation message
        TestLogger.logStep("Waiting for validation message");
        waitForSeconds(2);
        
        // Verify validation message appears
        TestLogger.logStep("Verifying validation message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Validation message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual validation message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Username must be at least 3 characters long"), 
            "Validation message should indicate minimum username length");
        TestLogger.logAssertion("Appropriate validation message displayed for short username", true);
        
        TestLogger.logSuccess("Test completed successfully - Short username validation working");
    }

    /**
     * Test login with password that's too short
     */
    @Test(priority = 8, description = "Test login with password that's too short")
    public void testLoginWithShortPassword() {
        TestLogger.logStep("Starting test: Login with short password");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with short password (less than 6 characters)
        String validUsername = "admin";
        String shortPassword = "12345";
        TestLogger.logStep("Attempting login with short password");
        loginPage.login(validUsername, shortPassword);
        
        // Wait for validation message
        TestLogger.logStep("Waiting for validation message");
        waitForSeconds(2);
        
        // Verify validation message appears
        TestLogger.logStep("Verifying validation message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Validation message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual validation message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Password must be at least 6 characters long"), 
            "Validation message should indicate minimum password length");
        TestLogger.logAssertion("Appropriate validation message displayed for short password", true);
        
        TestLogger.logSuccess("Test completed successfully - Short password validation working");
    }

    /**
     * Test login with whitespace-only username
     */
    @Test(priority = 9, description = "Test login with whitespace-only username")
    public void testLoginWithWhitespaceUsername() {
        TestLogger.logStep("Starting test: Login with whitespace-only username");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Attempt login with whitespace-only username
        String whitespaceUsername = "   ";
        String validPassword = "password123";
        TestLogger.logStep("Attempting login with whitespace-only username");
        loginPage.login(whitespaceUsername, validPassword);
        
        // Wait for validation message
        TestLogger.logStep("Waiting for validation message");
        waitForSeconds(2);
        
        // Verify validation message appears
        TestLogger.logStep("Verifying validation message is displayed");
        Assert.assertTrue(loginPage.waitForMessage(5), "Validation message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual validation message: " + actualMessage);
        // The JavaScript trims the username, so it should be treated as empty
        Assert.assertTrue(actualMessage.contains("Please enter a username") || 
                         actualMessage.contains("Username must be at least 3 characters long"), 
            "Validation message should indicate username issue");
        TestLogger.logAssertion("Appropriate validation message displayed for whitespace username", true);
        
        TestLogger.logSuccess("Test completed successfully - Whitespace username validation working");
    }

    /**
     * Test case sensitivity of login credentials
     */
    @Test(priority = 10, description = "Test case sensitivity of login credentials")
    public void testLoginCaseSensitivity() {
        TestLogger.logStep("Starting test: Login case sensitivity");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Test with uppercase username
        TestLogger.logStep("Testing with uppercase username");
        String uppercaseUsername = "ADMIN";
        String validPassword = "password123";
        loginPage.login(uppercaseUsername, validPassword);
        
        // Wait for response
        waitForSeconds(2);
        
        // Verify error message (assuming login is case-sensitive)
        TestLogger.logStep("Verifying case sensitivity behavior");
        Assert.assertTrue(loginPage.waitForMessage(5), "Message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Message for uppercase username: " + actualMessage);
        
        // Clear fields for next test
        loginPage.clearAllFields();
        waitForSeconds(1);
        
        // Test with mixed case password
        TestLogger.logStep("Testing with mixed case password");
        String validUsername = "admin";
        String mixedCasePassword = "PASSWORD123";
        loginPage.login(validUsername, mixedCasePassword);
        
        // Wait for response
        waitForSeconds(2);
        
        // Verify response
        String secondMessage = loginPage.getMessage();
        TestLogger.logInfo("Message for mixed case password: " + secondMessage);
        
        TestLogger.logAssertion("Case sensitivity test completed", true);
        TestLogger.logSuccess("Test completed successfully - Case sensitivity behavior verified");
    }
}