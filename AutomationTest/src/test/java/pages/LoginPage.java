package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.TestLogger;

import java.time.Duration;

/**
 * Page Object Model for Login Page
 * Contains all elements and actions related to the login page
 */
public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Page Elements using @FindBy annotations
    @FindBy(id = "loginContainer")
    private WebElement loginContainer;

    @FindBy(id = "loginBox")
    private WebElement loginBox;

    @FindBy(id = "loginTitle")
    private WebElement loginTitle;

    @FindBy(id = "loginForm")
    private WebElement loginForm;

    @FindBy(id = "usernameGroup")
    private WebElement usernameGroup;

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "usernameLabel")
    private WebElement usernameLabel;

    @FindBy(id = "passwordGroup")
    private WebElement passwordGroup;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "passwordLabel")
    private WebElement passwordLabel;

    @FindBy(id = "forgotPasswordSection")
    private WebElement forgotPasswordSection;

    @FindBy(id = "forgotPasswordLink")
    private WebElement forgotPasswordLink;

    @FindBy(id = "loginButton")
    private WebElement loginButton;

    @FindBy(id = "signupSection")
    private WebElement signupSection;

    @FindBy(id = "signupLink")
    private WebElement signupLink;

    @FindBy(id = "message")
    private WebElement messageDiv;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        TestLogger.logInfo("LoginPage object initialized");
    }

    // Page Actions

    /**
     * Check if login page is loaded
     * @return true if page is loaded, false otherwise
     */
    public boolean isPageLoaded() {
        TestLogger.logStep("Verifying if login page is loaded");
        try {
            wait.until(ExpectedConditions.visibilityOf(loginContainer));
            wait.until(ExpectedConditions.visibilityOf(loginTitle));
            TestLogger.logSuccess("Login page is loaded successfully");
            return true;
        } catch (Exception e) {
            TestLogger.logError("Login page is not loaded", e);
            return false;
        }
    }

    /**
     * Enter username in the username field
     * @param username Username to enter
     */
    public void enterUsername(String username) {
        TestLogger.logStep("Entering username: " + username);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(usernameField));
            usernameField.clear();
            usernameField.sendKeys(username);
            TestLogger.logElementAction("Enter text", "username field");
            TestLogger.logSuccess("Username entered successfully");
        } catch (Exception e) {
            TestLogger.logError("Failed to enter username", e);
            throw e;
        }
    }

    /**
     * Enter password in the password field
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        TestLogger.logStep("Entering password");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(passwordField));
            passwordField.clear();
            passwordField.sendKeys(password);
            TestLogger.logElementAction("Enter text", "password field");
            TestLogger.logSuccess("Password entered successfully");
        } catch (Exception e) {
            TestLogger.logError("Failed to enter password", e);
            throw e;
        }
    }

    /**
     * Click the login button
     */
    public void clickLoginButton() {
        TestLogger.logStep("Clicking login button");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            loginButton.click();
            TestLogger.logElementAction("Click", "login button");
            TestLogger.logSuccess("Login button clicked successfully");
        } catch (Exception e) {
            TestLogger.logError("Failed to click login button", e);
            throw e;
        }
    }

    /**
     * Perform complete login action
     * @param username Username to login with
     * @param password Password to login with
     */
    public void login(String username, String password) {
        TestLogger.logStep("Performing login with username: " + username);
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        TestLogger.logSuccess("Login action completed");
    }

    /**
     * Get the login page title
     * @return Title text
     */
    public String getLoginTitle() {
        TestLogger.logStep("Getting login page title");
        try {
            wait.until(ExpectedConditions.visibilityOf(loginTitle));
            String title = loginTitle.getText();
            TestLogger.logInfo("Login title: " + title);
            return title;
        } catch (Exception e) {
            TestLogger.logError("Failed to get login title", e);
            throw e;
        }
    }

    /**
     * Get the current message displayed
     * @return Message text
     */
    public String getMessage() {
        TestLogger.logStep("Getting message from message div");
        try {
            wait.until(ExpectedConditions.visibilityOf(messageDiv));
            String message = messageDiv.getText();
            TestLogger.logInfo("Message: " + message);
            return message;
        } catch (Exception e) {
            TestLogger.logError("Failed to get message", e);
            return "";
        }
    }

    /**
     * Check if message is displayed
     * @return true if message is visible, false otherwise
     */
    public boolean isMessageDisplayed() {
        TestLogger.logStep("Checking if message is displayed");
        try {
            boolean isDisplayed = messageDiv.isDisplayed() && !messageDiv.getText().trim().isEmpty();
            TestLogger.logInfo("Message displayed: " + isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            TestLogger.logInfo("Message is not displayed");
            return false;
        }
    }

    /**
     * Wait for message to appear
     * @param timeoutSeconds Timeout in seconds
     * @return true if message appears, false otherwise
     */
    public boolean waitForMessage(int timeoutSeconds) {
        TestLogger.logStep("Waiting for message to appear");
        try {
            WebDriverWait messageWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            messageWait.until(ExpectedConditions.visibilityOf(messageDiv));
            TestLogger.logSuccess("Message appeared");
            return true;
        } catch (Exception e) {
            TestLogger.logError("Message did not appear within timeout", e);
            return false;
        }
    }

    /**
     * Check if login button is enabled
     * @return true if enabled, false otherwise
     */
    public boolean isLoginButtonEnabled() {
        TestLogger.logStep("Checking if login button is enabled");
        try {
            boolean isEnabled = loginButton.isEnabled();
            TestLogger.logInfo("Login button enabled: " + isEnabled);
            return isEnabled;
        } catch (Exception e) {
            TestLogger.logError("Failed to check login button status", e);
            return false;
        }
    }

    /**
     * Get the current login button text
     * @return Button text
     */
    public String getLoginButtonText() {
        TestLogger.logStep("Getting login button text");
        try {
            String buttonText = loginButton.getText();
            TestLogger.logInfo("Login button text: " + buttonText);
            return buttonText;
        } catch (Exception e) {
            TestLogger.logError("Failed to get login button text", e);
            throw e;
        }
    }

    /**
     * Click forgot password link
     */
    public void clickForgotPasswordLink() {
        TestLogger.logStep("Clicking forgot password link");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink));
            forgotPasswordLink.click();
            TestLogger.logElementAction("Click", "forgot password link");
            TestLogger.logSuccess("Forgot password link clicked");
        } catch (Exception e) {
            TestLogger.logError("Failed to click forgot password link", e);
            throw e;
        }
    }

    /**
     * Click signup link
     */
    public void clickSignupLink() {
        TestLogger.logStep("Clicking signup link");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(signupLink));
            signupLink.click();
            TestLogger.logElementAction("Click", "signup link");
            TestLogger.logSuccess("Signup link clicked");
        } catch (Exception e) {
            TestLogger.logError("Failed to click signup link", e);
            throw e;
        }
    }

    /**
     * Clear all form fields
     */
    public void clearAllFields() {
        TestLogger.logStep("Clearing all form fields");
        try {
            usernameField.clear();
            passwordField.clear();
            TestLogger.logSuccess("All form fields cleared");
        } catch (Exception e) {
            TestLogger.logError("Failed to clear form fields", e);
            throw e;
        }
    }

    /**
     * Get username field value
     * @return Current username field value
     */
    public String getUsernameValue() {
        TestLogger.logStep("Getting username field value");
        try {
            String value = usernameField.getAttribute("value");
            TestLogger.logInfo("Username field value: " + value);
            return value;
        } catch (Exception e) {
            TestLogger.logError("Failed to get username field value", e);
            throw e;
        }
    }

    /**
     * Get password field value
     * @return Current password field value
     */
    public String getPasswordValue() {
        TestLogger.logStep("Getting password field value");
        try {
            String value = passwordField.getAttribute("value");
            TestLogger.logInfo("Password field has value: " + !value.isEmpty());
            return value;
        } catch (Exception e) {
            TestLogger.logError("Failed to get password field value", e);
            throw e;
        }
    }
}