package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Base test class providing common WebDriver setup, teardown, and utilities
 * All test classes should extend this class
 */
public class BaseTest {
    protected WebDriver driver;
    protected static final String BASE_URL = "file:///" + System.getProperty("user.dir").replace("\\", "/") + "/../Example/index.html";
    protected static final int IMPLICIT_WAIT_SECONDS = 10;
    protected static final int PAGE_LOAD_TIMEOUT_SECONDS = 30;
    
    /**
     * Setup method to initialize WebDriver before each test method
     */
    @BeforeMethod
    public void setUp(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        TestLogger.initializeTest(testName);
        
        TestLogger.logStep("Setting up WebDriver");
        try {
            initializeDriver("chrome"); // Default browser
            configureDriver();
            TestLogger.logSuccess("WebDriver setup completed successfully");
        } catch (Exception e) {
            TestLogger.logError("Failed to setup WebDriver", e);
            throw e;
        }
    }

    /**
     * Teardown method to close WebDriver after each test method
     */
    @AfterMethod
    public void tearDown(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String status = result.isSuccess() ? "PASSED" : "FAILED";
        
        if (!result.isSuccess()) {
            TestLogger.logStep("Test failed - capturing screenshot");
            captureScreenshot(testName);
            
            Throwable exception = result.getThrowable();
            TestLogger.logTestFailure(testName, "Test execution failed", exception);
        }
        
        TestLogger.logStep("Closing WebDriver");
        if (driver != null) {
            try {
                driver.quit();
                TestLogger.logSuccess("WebDriver closed successfully");
            } catch (Exception e) {
                TestLogger.logError("Error closing WebDriver", e);
            }
        }
        
        TestLogger.logTestCompletion(testName, status);
    }

    /**
     * Initialize WebDriver based on browser type
     * @param browserName Name of the browser (chrome, firefox, edge)
     */
    private void initializeDriver(String browserName) {
        TestLogger.logInfo("Initializing " + browserName + " driver");
        
        switch (browserName.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--start-maximized");
                // Uncomment the line below for headless execution
                // chromeOptions.addArguments("--headless");
                driver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
                
            default:
                throw new IllegalArgumentException("Browser not supported: " + browserName);
        }
    }

    /**
     * Configure WebDriver with timeouts and settings
     */
    private void configureDriver() {
        TestLogger.logInfo("Configuring WebDriver timeouts and settings");
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_SECONDS));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT_SECONDS));
        driver.manage().window().maximize();
        
        TestLogger.logSuccess("WebDriver configuration completed");
    }

    /**
     * Navigate to the login page
     */
    protected void navigateToLoginPage() {
        TestLogger.logStep("Navigating to login page");
        TestLogger.logNavigation(BASE_URL);
        
        try {
            driver.get(BASE_URL);
            TestLogger.logSuccess("Successfully navigated to login page");
        } catch (Exception e) {
            TestLogger.logError("Failed to navigate to login page", e);
            throw e;
        }
    }

    /**
     * Capture screenshot for failed tests
     * @param testName Name of the test for screenshot filename
     */
    protected void captureScreenshot(String testName) {
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String fileName = String.format("%s_%s.png", testName, timestamp);
            String screenshotPath = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + fileName;
            
            // Create screenshots directory if it doesn't exist
            File screenshotDir = new File(System.getProperty("user.dir") + File.separator + "screenshots");
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }
            
            Files.write(Paths.get(screenshotPath), screenshot);
            TestLogger.logScreenshot(screenshotPath);
            
        } catch (IOException e) {
            TestLogger.logError("Failed to capture screenshot", e);
        }
    }

    /**
     * Wait for a specified number of seconds
     * @param seconds Number of seconds to wait
     */
    protected void waitForSeconds(int seconds) {
        try {
            TestLogger.logInfo("Waiting for " + seconds + " seconds");
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            TestLogger.logError("Wait interrupted", e);
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Get the current page title
     * @return Page title
     */
    protected String getPageTitle() {
        String title = driver.getTitle();
        TestLogger.logInfo("Current page title: " + title);
        return title;
    }

    /**
     * Get the current page URL
     * @return Current URL
     */
    protected String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        TestLogger.logInfo("Current URL: " + url);
        return url;
    }
}