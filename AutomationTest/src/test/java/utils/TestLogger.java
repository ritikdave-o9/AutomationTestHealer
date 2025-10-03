package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Custom Logger utility class for comprehensive test logging
 * Provides methods for different log levels with step tracking
 */
public class TestLogger {
    private static final Logger logger = LogManager.getLogger(TestLogger.class);
    private static ThreadLocal<String> currentTest = new ThreadLocal<>();
    private static ThreadLocal<Integer> stepCounter = new ThreadLocal<>();

    /**
     * Initialize logger for a test
     * @param testName Name of the test being executed
     */
    public static void initializeTest(String testName) {
        currentTest.set(testName);
        stepCounter.set(1);
        logger.info("========================================");
        logger.info("STARTING TEST: {}", testName);
        logger.info("========================================");
    }

    /**
     * Log a test step with automatic step numbering
     * @param stepDescription Description of the step being performed
     */
    public static void logStep(String stepDescription) {
        int step = stepCounter.get();
        logger.info("STEP {}: {}", step, stepDescription);
        stepCounter.set(step + 1);
    }

    /**
     * Log successful step execution
     * @param message Success message
     */
    public static void logSuccess(String message) {
        logger.info("✓ SUCCESS: {}", message);
    }

    /**
     * Log informational message
     * @param message Information to log
     */
    public static void logInfo(String message) {
        logger.info("INFO: {}", message);
    }

    /**
     * Log warning message
     * @param message Warning to log
     */
    public static void logWarning(String message) {
        logger.warn("⚠ WARNING: {}", message);
    }

    /**
     * Log error message
     * @param message Error message
     */
    public static void logError(String message) {
        logger.error("✗ ERROR: {}", message);
    }

    /**
     * Log error with exception details
     * @param message Error message
     * @param exception Exception that occurred
     */
    public static void logError(String message, Throwable exception) {
        logger.error("✗ ERROR: {} - Exception: {}", message, exception.getMessage());
        logger.error("Stack trace:", exception);
    }

    /**
     * Log test failure with details
     * @param testName Name of the failed test
     * @param failureReason Reason for failure
     * @param exception Exception that caused failure (optional)
     */
    public static void logTestFailure(String testName, String failureReason, Throwable exception) {
        logger.error("========================================");
        logger.error("TEST FAILED: {}", testName);
        logger.error("FAILURE REASON: {}", failureReason);
        if (exception != null) {
            logger.error("EXCEPTION: {}", exception.getMessage());
            logger.error("STACK TRACE:", exception);
        }
        logger.error("========================================");
    }

    /**
     * Log test completion
     * @param testName Name of the completed test
     * @param status Test status (PASSED/FAILED)
     */
    public static void logTestCompletion(String testName, String status) {
        logger.info("========================================");
        logger.info("TEST COMPLETED: {} - STATUS: {}", testName, status);
        logger.info("========================================");
        
        // Clean up thread local variables
        currentTest.remove();
        stepCounter.remove();
    }

    /**
     * Log element interaction
     * @param action Action being performed
     * @param element Element being interacted with
     */
    public static void logElementAction(String action, String element) {
        logger.info("ACTION: {} on element '{}'", action, element);
    }

    /**
     * Log page navigation
     * @param url URL being navigated to
     */
    public static void logNavigation(String url) {
        logger.info("NAVIGATION: Opening URL - {}", url);
    }

    /**
     * Log assertion
     * @param assertion Description of assertion being made
     * @param result Result of assertion (true/false)
     */
    public static void logAssertion(String assertion, boolean result) {
        if (result) {
            logger.info("✓ ASSERTION PASSED: {}", assertion);
        } else {
            logger.error("✗ ASSERTION FAILED: {}", assertion);
        }
    }

    /**
     * Log screenshot capture
     * @param screenshotPath Path where screenshot is saved
     */
    public static void logScreenshot(String screenshotPath) {
        logger.info("SCREENSHOT: Captured and saved at {}", screenshotPath);
    }

    /**
     * Get current test name
     * @return Current test name
     */
    public static String getCurrentTestName() {
        return currentTest.get();
    }
}