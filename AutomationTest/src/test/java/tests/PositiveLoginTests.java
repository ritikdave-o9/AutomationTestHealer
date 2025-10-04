package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;
import utils.TestLogger;

/**
 * Positive test cases for login functionality
 * Tests successful login scenarios with valid credentials
 */
public class PositiveLoginTests extends BaseTest {
    
    private LoginPage loginPage;

    /**
     * Test successful login with admin credentials
     */
    @Test(priority = 1, description = "Test successful login with admin credentials")
    public void testSuccessfulLoginWithAdminCredentials() {
        TestLogger.logStep("Starting test: Successful login with admin credentials");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        TestLogger.logAssertion("Login page is loaded", true);
        
        // Verify page title
        TestLogger.logStep("Verifying login page title");
        String expectedTitle = "Login";
        String actualTitle = loginPage.getLoginTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "Page title should be 'Login'");
        TestLogger.logAssertion("Page title is correct: " + actualTitle, true);
        
        // Perform login with valid credentials
        String username = "admin";
        String password = "password123";
        TestLogger.logStep("Performing login with valid admin credentials");
        loginPage.login(username, password);
        
        // Wait for login process to complete
        TestLogger.logStep("Waiting for login process to complete");
        waitForSeconds(2);
        
        // Verify login success message
        TestLogger.logStep("Verifying login success message");
        Assert.assertTrue(loginPage.waitForMessage(5), "Success message should appear");
        
        String actualMessage = loginPage.getMessage();
        TestLogger.logInfo("Actual message received: " + actualMessage);
        Assert.assertTrue(actualMessage.contains("Login successful"), 
            "Success message should contain 'Login successful'");
        TestLogger.logAssertion("Login success message is displayed", true);
        
        TestLogger.logSuccess("Test completed successfully - Admin login working correctly");
    }

    
}