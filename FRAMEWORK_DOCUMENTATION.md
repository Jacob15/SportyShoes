# Sporty Shoes QA - Test Automation Framework

## Overview
This project has been restructured with integrated Log4j, Extent Reports (HTML reporting), and screenshot utilities for comprehensive test automation with detailed reporting and logging.

## Project Structure

```
src/
├── main/java/pages/
│   ├── BaseDriver.java                 # Base WebDriver setup with logging
│   ├── CartPage.java
│   ├── CheckoutPage.java
│   ├── HomePage.java
│   ├── LoginPage.java
│   ├── ProductPage.java
│   ├── RegisterPage.java
│   ├── ScreenshotUtility.java         # Screenshot capture utility
│   └── ExtentReportManager.java        # Extent Reports manager
├── test/java/tests/
│   ├── TestBase.java                   # Base test class with Extent Reports integration
│   ├── TestListener.java               # JUnit 5 listener for test lifecycle
│   ├── AdminTests.java
│   ├── ApiTests.java
│   ├── CartTests.java
│   ├── CheckoutTests.java
│   ├── HomePageTests.java
│   ├── LoginTests.java
│   ├── ProductTests.java
│   ├── RegistrationTests.java
│   └── LoginTestsExample.java          # Example test with new framework
└── test/resources/
    └── log4j2.xml                      # Log4j2 configuration

test-output/
├── reports/
│   └── ExtentReport_<timestamp>.html   # Generated HTML report
└── screenshots/
    └── <test-name>_<timestamp>.png     # Failure screenshots

logs/
├── sportyshoes-qa.log                  # Main log file
├── errors.log                          # Errors only
├── sportyshoes-qa-rolling.log          # Rolling log
└── archive/                            # Archived logs
```

## Key Features

### 1. **Log4j2 Logging**
- **Multiple Appenders:**
  - Console output with color-coded levels
  - Main log file for all messages
  - Separate error log file
  - Rolling file appender with daily rotation and size-based triggers
  - Async appender for better performance

- **Log Files Location:** `logs/` directory
  - `sportyshoes-qa.log` - Main log
  - `errors.log` - Error-specific logs
  - `sportyshoes-qa-rolling.log` - Rolling logs with automatic rotation
  - `archive/` - Archived logs

### 2. **Extent Reports (HTML Reporting)**
- **Automatic HTML Report Generation**
- **Features:**
  - Dark theme with professional layout
  - System information capture (OS, Java version, etc.)
  - Test execution timeline
  - Pass/Fail/Skip statistics
  - Screenshot attachments on failures
  - Detailed step-by-step logs

- **Report Location:** `test-output/reports/ExtentReport_<timestamp>.html`

### 3. **Screenshot Utility**
- **Automatic Screenshots:**
  - Captures on test failures via TestListener
  - Manual capture via `captureAndLogScreenshot()` method
  - Timestamped filenames for uniqueness
  - Automatically attached to Extent Reports

- **Screenshots Location:** `test-output/screenshots/`

### 4. **TestListener Integration**
- **Automatic Test Lifecycle Monitoring:**
  - Captures screenshots on test failures
  - Captures screenshots on test aborts
  - Logs test results (PASS/FAIL/SKIP)
  - Provides failure details in logs

## Usage Guide

### 1. **Extending TestBase in Your Tests**

```java
@DisplayName("Your Test Suite")
public class YourTests extends TestBase {

    @BeforeAll
    static void setUp() {
        logger.info("=== Starting Test Suite ===");
        BaseDriver.initDriver();
        setupExtentReports();
    }

    @AfterAll
    static void tearDown() {
        logger.info("=== Ending Test Suite ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();
    }

    @Test
    void testExample() {
        createExtentTest("TC_001", "Test description");
        
        try {
            logInfo("Starting test step");
            // Your test code here
            logPass("Step completed successfully");
        } catch (Exception e) {
            logger.error("Test failed", e);
            String screenshot = captureAndLogScreenshot("testExample_FAILURE");
            logFailWithScreenshot("Test failed", screenshot);
            fail(e.getMessage());
        }
    }
}
```

### 2. **Logging in Tests**

```java
// Info level
logInfo("This is an informational message");
logger.info("Using logger directly");

// Pass/Fail logging
logPass("Step executed successfully");
logFail("Step failed");
logFailWithScreenshot("Step failed with screenshot", screenshotPath);

// Warning and Skip
logWarning("This is a warning");
logSkip("Test skipped");
```

### 3. **Screenshot Capture**

```java
// Automatic capture on failure (via TestListener)
// No code needed - happens automatically

// Manual capture
String screenshotPath = captureAndLogScreenshot("MyTest_Step1");

// Manual capture without Extent Report
String path = ScreenshotUtility.captureScreenshot(driver, "TestName");
```

### 4. **BaseDriver Usage**

```java
// Initialize driver with logging
BaseDriver.initDriver();

// Navigate to base URL
BaseDriver.navigateToBaseUrl();

// Get driver instance
WebDriver driver = BaseDriver.getDriver();

// Get wait instance
WebDriverWait wait = BaseDriver.getWait();

// Quit driver
BaseDriver.quitDriver();

// Take screenshot
BaseDriver.takeScreenshot("TestName");
```

## Log4j2 Configuration

The `log4j2.xml` is configured with:

```xml
<!-- Logging Levels -->
- DEBUG: Detailed debugging information
- INFO: General informational messages
- WARN: Warning messages
- ERROR: Error messages
```

### Log Output Patterns

**Console:** `HH:mm:ss.SSS [LEVEL] Logger - Message`
**Files:** `yyyy-MM-dd HH:mm:ss.SSS [LEVEL] Logger - Message`

### Suppressed External Logs
- `org.openqa.selenium` (WARN level)
- `org.apache.http` (WARN level)
- `io.github.bonigarcia` (WARN level)

## Running Tests

### Maven Commands

```bash
# Run all tests
mvn clean test

# Run specific test class
mvn clean test -Dtest=LoginTests

# Run specific test method
mvn clean test -Dtest=LoginTests#testValidAdminLogin

# Run with detailed logging
mvn clean test -X
```

### Output Artifacts

After test execution, the following artifacts are generated:

1. **HTML Report:** `test-output/reports/ExtentReport_<timestamp>.html`
   - Open in any web browser
   - View detailed test results with screenshots

2. **Log Files:** `logs/`
   - `sportyshoes-qa.log` - Complete execution log
   - `errors.log` - Error-specific logs

3. **Screenshots:** `test-output/screenshots/`
   - Named as: `<testName>_<timestamp>.png`
   - Automatically attached to report on failures

## Best Practices

### 1. **Test Organization**
- Extend `TestBase` for all test classes
- Initialize driver in `@BeforeAll`
- Cleanup in `@AfterAll`
- Initialize Extent Reports in setup

### 2. **Logging**
- Log test steps with `logInfo()`
- Use `logPass()` for successful assertions
- Use `logFail()` or `logFailWithScreenshot()` for failures
- Keep log messages clear and descriptive

### 3. **Screenshots**
- Let TestListener capture screenshots automatically on failures
- Use manual capture for important steps
- Use meaningful names for screenshots

### 4. **Error Handling**
```java
try {
    // Test steps
    logPass("Step completed");
} catch (Exception e) {
    logger.error("Test failed", e);
    String screenshot = captureAndLogScreenshot("TestName_FAILURE");
    logFailWithScreenshot("Test failed", screenshot);
    fail(e.getMessage());
}
```

### 5. **Report Review**
- Open HTML report after test execution
- Review failed tests with screenshots
- Check logs for detailed error messages
- Analyze patterns in failures

## Troubleshooting

### Screenshots not captured
- Verify `WebDriver` is properly initialized
- Check `test-output/screenshots/` folder exists
- Review log file for errors

### HTML Report not generated
- Ensure `test-output/reports/` folder is writable
- Check Extent Reports initialization in test
- Review error logs for issues

### Missing logs
- Verify `logs/` folder exists and is writable
- Check `log4j2.xml` configuration
- Ensure logger is initialized in classes

## Dependencies Added

```xml
<!-- Extent Reports -->
<dependency>
    <groupId>com.aventstack</groupId>
    <artifactId>extentreports</artifactId>
    <version>5.1.1</version>
</dependency>

<!-- Log4j API and Core -->
<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-api</artifactId>
    <version>2.21.1</version>
</dependency>

<!-- Apache Commons IO -->
<dependency>
    <groupId>commons-io</groupId>
    <artifactId>commons-io</artifactId>
    <version>2.13.0</version>
</dependency>
```

## File Locations

| Component | Location |
|-----------|----------|
| Reports | `test-output/reports/` |
| Screenshots | `test-output/screenshots/` |
| Logs | `logs/` |
| Log Config | `src/test/resources/log4j2.xml` |
| BaseDriver | `src/main/java/pages/BaseDriver.java` |
| Utilities | `src/main/java/pages/*.java` |
| Test Base | `src/test/java/tests/TestBase.java` |
| Test Listener | `src/test/java/tests/TestListener.java` |

## Next Steps

1. **Update Existing Tests:**
   - Replace `extends BaseDriver` with `extends TestBase`
   - Add `createExtentTest()` at start of each test
   - Replace assertions with `logPass()`/`logFail()`
   - Wrap tests in try-catch with screenshot on failure

2. **Review Framework:**
   - Check log outputs in `logs/` directory
   - Open HTML report in browser
   - Verify screenshots are captured correctly

3. **Customize:**
   - Adjust log levels in `log4j2.xml` as needed
   - Modify report theme in `ExtentReportManager.java`
   - Adjust wait times in `BaseDriver.java`

## Contact & Support

For issues or enhancements:
1. Check logs in `logs/` directory
2. Review HTML report for visual insights
3. Verify screenshots captured correctly
4. Check console output for debug messages

---

**Last Updated:** 2024
**Framework Version:** 2.0 (Log4j + Extent Reports + Screenshots)
