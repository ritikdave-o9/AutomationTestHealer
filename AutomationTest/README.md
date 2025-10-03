# Login Page Automation Tests

This project contains comprehensive Selenium automation tests for the login page functionality.

## Project Structure

```
AutomationTest/
├── pom.xml                          # Maven configuration with dependencies
├── src/test/java/
│   ├── pages/
│   │   └── LoginPage.java           # Page Object Model for login page
│   ├── tests/
│   │   ├── PositiveLoginTests.java  # Positive test scenarios
│   │   └── NegativeLoginTests.java  # Negative test scenarios
│   └── utils/
│       ├── BaseTest.java            # Base test class with WebDriver setup
│       └── TestLogger.java          # Comprehensive logging utility
├── src/test/resources/
│   ├── testng.xml                   # Complete test suite configuration
│   ├── positive-tests.xml           # Positive tests only
│   ├── negative-tests.xml           # Negative tests only
│   └── log4j2.xml                   # Logging configuration
├── logs/                            # Generated log files
└── screenshots/                     # Screenshots for failed tests
```

## Prerequisites

1. **Java Development Kit (JDK) 11 or higher**
2. **Maven 3.6 or higher**
3. **Chrome Browser** (or modify BaseTest.java for other browsers)
4. **Internet connection** (for WebDriverManager to download drivers)

## Setup Instructions

1. **Clone or extract the project**
2. **Navigate to the AutomationTest directory**:
   ```bash
   cd AutomationTest
   ```

3. **Install dependencies**:
   ```bash
   mvn clean install
   ```

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Suites

**Positive Tests Only:**
```bash
mvn test -DsuiteXmlFile=src/test/resources/positive-tests.xml
```

**Negative Tests Only:**
```bash
mvn test -DsuiteXmlFile=src/test/resources/negative-tests.xml
```

### Run Specific Test Classes

**Run Positive Tests:**
```bash
mvn test -Dtest=PositiveLoginTests
```

**Run Negative Tests:**
```bash
mvn test -Dtest=NegativeLoginTests
```

### Run Individual Test Methods
```bash
mvn test -Dtest=PositiveLoginTests#testSuccessfulLoginWithAdminCredentials
```

## Test Coverage

### Positive Test Scenarios
1. **Successful Login with Admin Credentials** - Tests login with admin/password123
2. **Successful Login with User Credentials** - Tests login with user/user123
3. **Successful Login with Demo Credentials** - Tests login with demo/demo123
4. **Login Button Functionality** - Tests button states and interactions
5. **Form Field Interactions** - Tests input field behaviors
6. **Page Navigation and URL Verification** - Tests page loading and navigation

### Negative Test Scenarios
1. **Invalid Username** - Tests login with wrong username
2. **Invalid Password** - Tests login with wrong password
3. **Both Invalid Credentials** - Tests login with both wrong username and password
4. **Empty Username** - Tests validation for empty username field
5. **Empty Password** - Tests validation for empty password field
6. **Both Empty Fields** - Tests validation for both empty fields
7. **Short Username** - Tests minimum length validation for username
8. **Short Password** - Tests minimum length validation for password
9. **Whitespace Username** - Tests handling of whitespace-only username
10. **Case Sensitivity** - Tests case sensitivity of credentials

## Features

### Comprehensive Logging
- **Step-by-step execution logging** with automatic step numbering
- **Success/failure logging** with detailed messages
- **Error logging** with exception stack traces
- **Element interaction logging** for all WebDriver actions
- **Screenshot capture** on test failures
- **Multiple log files**: main logs, error-only logs, and rolling logs

### Page Object Model
- **Clean separation** of page elements and test logic
- **Reusable page methods** for common actions
- **Robust element waiting** and error handling
- **Comprehensive element interactions** (click, type, verify, etc.)

### Test Framework Features
- **Automatic WebDriver management** using WebDriverManager
- **Cross-browser support** (Chrome, Firefox, Edge)
- **Configurable timeouts** and waits
- **Screenshot capture** on failures
- **Parallel execution support** via TestNG
- **Detailed test reporting**

## Configuration

### Browser Configuration
Modify `BaseTest.java` to change browser:
```java
initializeDriver("firefox"); // or "edge"
```

### Headless Execution
Uncomment in `BaseTest.java`:
```java
chromeOptions.addArguments("--headless");
```

### Timeouts
Modify constants in `BaseTest.java`:
```java
protected static final int IMPLICIT_WAIT_SECONDS = 10;
protected static final int PAGE_LOAD_TIMEOUT_SECONDS = 30;
```

## Log Files

After test execution, check these log files in the `logs/` directory:

1. **automation-tests.log** - Complete test execution logs
2. **error-logs.log** - Error and failure logs only
3. **test-execution.log** - Rolling log files with size/time rotation

## Screenshots

Failed test screenshots are automatically saved in the `screenshots/` directory with timestamps.

## Troubleshooting

### Common Issues

1. **WebDriver Issues**:
   - Ensure Chrome browser is installed
   - WebDriverManager automatically handles driver downloads
   - Check internet connection for driver downloads

2. **Test Failures**:
   - Check if the login page HTML file path is correct in `BaseTest.java`
   - Verify the login page is accessible at the specified URL
   - Review logs for detailed error information

3. **Build Issues**:
   - Ensure Java 11+ is installed and configured
   - Run `mvn clean install` to resolve dependencies
   - Check Maven configuration in `pom.xml`

### Log Analysis
- Check **automation-tests.log** for complete execution flow
- Check **error-logs.log** for failures and exceptions
- Screenshots in the **screenshots/** folder show the page state during failures

## Extending Tests

### Adding New Test Cases
1. Create test methods in appropriate test classes
2. Follow the existing logging pattern using `TestLogger`
3. Use Page Object Model methods from `LoginPage.java`
4. Add new test methods to TestNG XML configurations

### Adding New Page Objects
1. Create new page classes in the `pages/` package
2. Follow the existing pattern with `@FindBy` annotations
3. Extend functionality in `BaseTest.java` if needed

## Dependencies

- **Selenium WebDriver 4.15.0** - Web automation
- **TestNG 7.8.0** - Test framework
- **WebDriverManager 5.6.2** - Automatic driver management
- **Log4j 2.21.1** - Logging framework
- **ExtentReports 5.1.1** - Test reporting (ready for future enhancement)

## Support

For issues or questions:
1. Check the log files for detailed error information
2. Review the test execution screenshots
3. Verify the login page HTML file is accessible
4. Ensure all prerequisites are met