# Quick Start Guide - Sporty Shoes QA Framework

## Immediate Setup

### 1. Build the Project
```bash
mvn clean install
```

### 2. Directory Structure Check
Verify these folders are created after first run:
- `logs/` - Log files
- `test-output/reports/` - HTML reports
- `test-output/screenshots/` - Failure screenshots

## Using the Framework

### Basic Test Template

Copy this template for new test classes:

```java
package tests;

import org.junit.jupiter.api.*;
import pages.YourPageObject;

@DisplayName("Your Test Suite")
public class YourTests extends TestBase {

    private static YourPageObject page;

    @BeforeAll
    static void setUp() {
        logger.info("=== Test Setup ===");
        BaseDriver.initDriver();
        page = new YourPageObject(BaseDriver.driver);
        setupExtentReports();
    }

    @AfterAll
    static void tearDown() {
        logger.info("=== Test Teardown ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();
    }

    @Test
    @DisplayName("TC_XXX: Test Description")
    void testName() {
        createExtentTest("TC_XXX", "Full test description");
        
        try {
            logInfo("Step 1 description");
            // Test step 1
            
            logPass("Step 1 completed successfully");
            
            logInfo("Step 2 description");
            // Test step 2
            
            logPass("Test completed successfully");
            
        } catch (AssertionError e) {
            logger.error("Assertion failed", e);
            String screenshot = captureAndLogScreenshot("testName_FAILURE");
            logFailWithScreenshot("Test assertion failed: " + e.getMessage(), screenshot);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Test error", e);
            String screenshot = captureAndLogScreenshot("testName_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshot);
            fail(e);
        }
    }
}
```

## Common Operations

### Logging Messages
```java
logInfo("Information message");
logPass("Test step passed");
logFail("Test step failed");
logWarning("Warning message");
logSkip("Test skipped");
logFailWithScreenshot("Failed with image", screenshotPath);
```

### Capturing Screenshots
```java
// Automatic on test failure (no code needed)

// Manual capture
String path = captureAndLogScreenshot("TestName_StepName");

// Without report attachment
String path = ScreenshotUtility.captureScreenshot(driver, "TestName");
```

### WebDriver Operations
```java
// Get driver
WebDriver driver = BaseDriver.getDriver();

// Get wait
WebDriverWait wait = BaseDriver.getWait();

// Navigate to base URL
BaseDriver.navigateToBaseUrl();

// Take screenshot
BaseDriver.takeScreenshot("TestName");
```

## Running Tests

### All Tests
```bash
mvn clean test
```

### Specific Test Class
```bash
mvn clean test -Dtest=LoginTests
```

### Specific Test Method
```bash
mvn clean test -Dtest=LoginTests#testValidAdminLogin
```

### With Debug Logging
```bash
mvn clean test -X
```

## Output Locations

| What | Where | When |
|------|-------|------|
| HTML Report | `test-output/reports/` | After test run |
| Screenshots | `test-output/screenshots/` | On test failure |
| Main Logs | `logs/sportyshoes-qa.log` | During test run |
| Error Logs | `logs/errors.log` | On errors only |

## Viewing Results

### 1. Open HTML Report
```bash
# Windows
start test-output/reports/ExtentReport_*.html

# Mac
open test-output/reports/ExtentReport_*.html

# Linux
xdg-open test-output/reports/ExtentReport_*.html
```

### 2. View Logs
```bash
# Main log
cat logs/sportyshoes-qa.log

# Error log
cat logs/errors.log

# Follow log in real-time (Linux/Mac)
tail -f logs/sportyshoes-qa.log
```

### 3. Review Screenshots
```bash
# Open screenshots folder
test-output/screenshots/
```

## Troubleshooting

### Issue: Tests run but no report generated
**Solution:**
1. Check if `test-output/reports/` folder exists
2. Ensure `setupExtentReports()` called in `@BeforeAll`
3. Verify `tearDownExtentReports()` called in `@AfterAll`

### Issue: Screenshots not captured on failure
**Solution:**
1. Check if `test-output/screenshots/` folder exists
2. Ensure `@ExtendWith(TestListener.class)` annotation (or extend TestBase)
3. Verify WebDriver is initialized before test

### Issue: Logs not appearing
**Solution:**
1. Check `src/test/resources/log4j2.xml` exists
2. Verify `logs/` folder is writable
3. Check Maven resource filtering is enabled

### Issue: Report shows no tests
**Solution:**
1. Ensure test methods use `@Test` annotation
2. Verify class extends `TestBase`
3. Check `createExtentTest()` is called in test method

## Key Methods Reference

```java
// Report Methods
createExtentTest(String name, String description)
logInfo(String message)
logPass(String message)
logFail(String message)
logFailWithScreenshot(String message, String path)
logWarning(String message)
logSkip(String message)
attachScreenshot(String path)
captureAndLogScreenshot(String name)
tearDownExtentReports()

// Driver Methods
BaseDriver.initDriver()
BaseDriver.quitDriver()
BaseDriver.getDriver()
BaseDriver.getWait()
BaseDriver.navigateToBaseUrl()
BaseDriver.takeScreenshot(String name)

// Utility Methods
ScreenshotUtility.captureScreenshot(WebDriver, String)
ExtentReportManager.initializeReports()
ExtentReportManager.flushReports()
```

## Example Test Execution

```
1. Run tests: mvn clean test
2. Tests execute with logging to console and logs/
3. On test failure → screenshot captured → added to report
4. After all tests → HTML report generated
5. Open report: test-output/reports/ExtentReport_*.html
6. View screenshots and logs inline
```

## Best Practices Checklist

- ✓ Extend TestBase for all test classes
- ✓ Call setupExtentReports() in @BeforeAll
- ✓ Call tearDownExtentReports() in @AfterAll
- ✓ Create extent test at start: createExtentTest()
- ✓ Use logPass/logFail instead of System.out
- ✓ Wrap tests in try-catch
- ✓ Capture screenshot on failure
- ✓ Use meaningful test names and descriptions
- ✓ Log intermediate steps
- ✓ Initialize driver in setUp

## Quick Reference Card

```
├─ Extend: TestBase
├─ Setup: @BeforeAll → initDriver() + setupExtentReports()
├─ Test: createExtentTest() + logInfo/logPass/logFail
├─ Teardown: @AfterAll → quitDriver() + tearDownExtentReports()
├─ Output: test-output/reports/ExtentReport_*.html
└─ Logs: logs/sportyshoes-qa.log
```

---
**Ready to test! 🚀**
