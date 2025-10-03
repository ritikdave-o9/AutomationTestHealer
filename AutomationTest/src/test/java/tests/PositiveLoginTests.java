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

    /**
     * Test successful login with user credentials
     */
    @Test(priority = 2, description = "Test successful login with user credentials")
    public void testSuccessfulLoginWithUserCredentials() {
        TestLogger.logStep("Starting test: Successful login with user credentials");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Perform login with valid user credentials
        String username = "user";
        String password = "user123";
        TestLogger.logStep("Performing login with valid user credentials");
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
        
        TestLogger.logSuccess("Test completed successfully - User login working correctly");
    }

    /**
     * Test successful login with demo credentials
     */
    @Test(priority = 3, description = "Test successful login with demo credentials")
    public void testSuccessfulLoginWithDemoCredentials() {
        TestLogger.logStep("Starting test: Successful login with demo credentials");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Perform login with valid demo credentials
        String username = "demo";
        String password = "demo123";
        TestLogger.logStep("Performing login with valid demo credentials");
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
        
        TestLogger.logSuccess("Test completed successfully - Demo login working correctly");
    }

    /**
     * Test login button functionality and states
     */
    @Test(priority = 4, description = "Test login button functionality and states")
    public void testLoginButtonFunctionality() {
        TestLogger.logStep("Starting test: Login button functionality");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Verify initial login button state
        TestLogger.logStep("Verifying initial login button state");
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should be enabled initially");
        TestLogger.logAssertion("Login button is enabled", true);
        
        String initialButtonText = loginPage.getLoginButtonText();
        Assert.assertEquals(initialButtonText, "Login", "Initial button text should be 'Login'");
        TestLogger.logAssertion("Initial button text is correct: " + initialButtonText, true);
        
        // Enter credentials and verify button still enabled
        TestLogger.logStep("Entering credentials and verifying button state");
        loginPage.enterUsername("admin");
        loginPage.enterPassword("password123");
        
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should remain enabled after entering credentials");
        TestLogger.logAssertion("Login button remains enabled after entering credentials", true);
        
        // Click login button and verify state change
        TestLogger.logStep("Clicking login button and verifying state change");
        loginPage.clickLoginButton();
        
        // Wait a moment and check if button text changes to "Logging in..."
        waitForSeconds(1);
        String buttonTextDuringLogin = loginPage.getLoginButtonText();
        TestLogger.logInfo("Button text during login: " + buttonTextDuringLogin);
        
        // Wait for login process to complete
        waitForSeconds(3);
        
        // Verify final button state
        String finalButtonText = loginPage.getLoginButtonText();
        TestLogger.logInfo("Final button text: " + finalButtonText);
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should be enabled after login process");
        TestLogger.logAssertion("Login button is enabled after login process", true);
        
        TestLogger.logSuccess("Test completed successfully - Login button functionality working correctly");
    }

    /**
     * Test form field interactions and validations
     */
    @Test(priority = 5, description = "Test form field interactions and validations")
    public void testFormFieldInteractions() {
        TestLogger.logStep("Starting test: Form field interactions");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Test username field
        TestLogger.logStep("Testing username field interactions");
        String testUsername = "testuser";
        loginPage.enterUsername(testUsername);
        
        String enteredUsername = loginPage.getUsernameValue();
        Assert.assertEquals(enteredUsername, testUsername, "Username field should contain entered value");
        TestLogger.logAssertion("Username field contains correct value: " + enteredUsername, true);
        
        // Test password field
        TestLogger.logStep("Testing password field interactions");
        String testPassword = "testpass123";
        loginPage.enterPassword(testPassword);
        
        String enteredPassword = loginPage.getPasswordValue();
        Assert.assertEquals(enteredPassword, testPassword, "Password field should contain entered value");
        TestLogger.logAssertion("Password field contains correct value", true);
        
        // Test field clearing
        TestLogger.logStep("Testing field clearing functionality");
        loginPage.clearAllFields();
        
        String clearedUsername = loginPage.getUsernameValue();
        String clearedPassword = loginPage.getPasswordValue();
        
        Assert.assertTrue(clearedUsername.isEmpty(), "Username field should be empty after clearing");
        Assert.assertTrue(clearedPassword.isEmpty(), "Password field should be empty after clearing");
        TestLogger.logAssertion("Fields cleared successfully", true);
        
        TestLogger.logSuccess("Test completed successfully - Form field interactions working correctly");
    }

    /**
     * Test page navigation and URL verification
     */
    @Test(priority = 6, description = "Test page navigation and URL verification")
    public void testPageNavigationAndUrl() {
        TestLogger.logStep("Starting test: Page navigation and URL verification");
        
        // Navigate to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        
        // Verify page is loaded
        TestLogger.logStep("Verifying login page is loaded");
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        
        // Verify page title in browser
        TestLogger.logStep("Verifying browser page title");
        String browserTitle = getPageTitle();
        Assert.assertEquals(browserTitle, "Login Page", "Browser title should be 'Login Page'");
        TestLogger.logAssertion("Browser title is correct: " + browserTitle, true);
        
        // Verify current URL
        TestLogger.logStep("Verifying current URL");
        String currentUrl = getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("index.html"), "URL should contain 'index.html'");
        TestLogger.logAssertion("URL is correct", true);
        
        TestLogger.logSuccess("Test completed successfully - Page navigation and URL verification working correctly");
    }
}