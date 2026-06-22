# Migration Guide - Updating Existing Tests

This guide helps you update your existing test classes to use the new Log4j, Extent Reports, and Screenshot utilities framework.

## Before & After Examples

### Before (Old Implementation)

```java
package tests;

import org.junit.jupiter.api.*;
import pages.BaseDriver;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Login Tests")
public class LoginTests extends BaseDriver {

    private static LoginPage loginPage;

    @BeforeAll
    static void setUp() {
        BaseDriver.initDriver();
        loginPage = new LoginPage(BaseDriver.driver);
    }

    @AfterAll
    static void tearDown() {
        BaseDriver.quitDriver();
    }

    @BeforeEach
    void openLoginPage() {
        loginPage.navigate();
    }

    @Test
    @Order(1)
    @DisplayName("TC_LOGIN_01: Valid admin login")
    void testValidAdminLogin() {
        loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
        assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible");
    }
}
```

### After (New Implementation with Framework)

```java
package tests;

import org.junit.jupiter.api.*;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Login Tests")
public class LoginTests extends TestBase {

    private static LoginPage loginPage;

    @BeforeAll
    static void setUp() {
        logger.info("=== Starting Login Tests ===");
        BaseDriver.initDriver();
        loginPage = new LoginPage(BaseDriver.driver);
        setupExtentReports();
    }

    @AfterAll
    static void tearDown() {
        logger.info("=== Ending Login Tests ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();
    }

    @BeforeEach
    void openLoginPage() {
        try {
            logger.info("Opening login page...");
            loginPage.navigate();
            logInfo("Login page opened successfully");
        } catch (Exception e) {
            logger.error("Failed to navigate to login page", e);
            logFail("Failed to open login page");
            throw e;
        }
    }

    @Test
    @Order(1)
    @DisplayName("TC_LOGIN_01: Valid admin login")
    void testValidAdminLogin() {
        createExtentTest("TC_LOGIN_01", "Verify admin login functionality");
        
        try {
            logInfo("Attempting admin login with credentials");
            loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
            
            logInfo("Verifying dashboard visibility");
            assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible");
            
            logPass("Admin login successful and dashboard is visible");
            
        } catch (AssertionError e) {
            logger.error("Login assertion failed", e);
            String screenshot = captureAndLogScreenshot("TC_LOGIN_01_FAILURE");
            logFailWithScreenshot("Admin login failed: " + e.getMessage(), screenshot);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during login test", e);
            String screenshot = captureAndLogScreenshot("TC_LOGIN_01_ERROR");
            logFailWithScreenshot("Error: " + e.getMessage(), screenshot);
            fail(e);
        }
    }
}
```

## Step-by-Step Migration

### Step 1: Change Class Extension
**Before:**
```java
public class LoginTests extends BaseDriver {
```

**After:**
```java
public class LoginTests extends TestBase {
```

### Step 2: Add Logger (Already inherited, but optional to reference)
**Add to your test class:**
```java
// Already available through TestBase, but you can use:
private static final Logger logger = LogManager.getLogger(LoginTests.class);
```

### Step 3: Initialize Extent Reports in Setup
**Before:**
```java
@BeforeAll
static void setUp() {
    BaseDriver.initDriver();
    loginPage = new LoginPage(BaseDriver.driver);
}
```

**After:**
```java
@BeforeAll
static void setUp() {
    logger.info("=== Starting Test Suite ===");
    BaseDriver.initDriver();
    loginPage = new LoginPage(BaseDriver.driver);
    setupExtentReports();  // ADD THIS LINE
}
```

### Step 4: Add Teardown for Reports
**Before:**
```java
@AfterAll
static void tearDown() {
    BaseDriver.quitDriver();
}
```

**After:**
```java
@AfterAll
static void tearDown() {
    logger.info("=== Ending Test Suite ===");
    BaseDriver.quitDriver();
    tearDownExtentReports();  // ADD THIS LINE
}
```

### Step 5: Add Test-Level Extent Report Creation
**Before each test:**
```java
@Test
void testValidAdminLogin() {
    loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
    assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible");
}
```

**After:**
```java
@Test
void testValidAdminLogin() {
    createExtentTest("TC_LOGIN_01", "Test description here");  // ADD THIS
    
    try {
        // Test code here
    } catch (Exception e) {
        // Handle error with screenshot
    }
}
```

### Step 6: Replace Assertions with Logging
**Before:**
```java
assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible");
```

**After:**
```java
assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible");
logPass("Dashboard visibility verified");
```

### Step 7: Wrap Tests in Try-Catch for Screenshots
**Before:**
```java
@Test
void testValidAdminLogin() {
    loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
    assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible");
}
```

**After:**
```java
@Test
void testValidAdminLogin() {
    createExtentTest("TC_LOGIN_01", "Verify admin can login");
    
    try {
        logInfo("Starting admin login test");
        loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
        logPass("Login credentials submitted");
        
        assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible");
        logPass("Dashboard visibility verified");
        
    } catch (AssertionError e) {
        logger.error("Assertion failed in login test", e);
        String screenshot = captureAndLogScreenshot("LoginTest_FAILURE");
        logFailWithScreenshot("Test assertion failed: " + e.getMessage(), screenshot);
        fail(e.getMessage());
    } catch (Exception e) {
        logger.error("Unexpected error in login test", e);
        String screenshot = captureAndLogScreenshot("LoginTest_ERROR");
        logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshot);
        fail(e);
    }
}
```

## Test Files Checklist

Use this checklist to update each test file:

### Class Level
- [ ] Change `extends BaseDriver` → `extends TestBase`
- [ ] Add `@TestMethodOrder` if needed
- [ ] Add `@DisplayName` for suite

### BeforeAll Setup
- [ ] Add `logger.info("=== Starting Test Suite ===");`
- [ ] Keep `BaseDriver.initDriver();`
- [ ] Add `setupExtentReports();`

### AfterAll Teardown
- [ ] Add `logger.info("=== Ending Test Suite ===");`
- [ ] Keep `BaseDriver.quitDriver();`
- [ ] Add `tearDownExtentReports();`

### Each Test Method
- [ ] Add `createExtentTest("TC_XXX", "Description");` at start
- [ ] Wrap entire test in try-catch
- [ ] Replace assertions with `logPass()` calls
- [ ] Add `logInfo()` for test steps
- [ ] On failure: capture screenshot and use `logFailWithScreenshot()`
- [ ] End with `fail(exception)` on error

## Common Logging Patterns

### Pattern 1: Simple Test
```java
@Test
void testSomething() {
    createExtentTest("TC_001", "Verify something works");
    
    try {
        logInfo("Performing action");
        // Action
        logPass("Action completed successfully");
    } catch (Exception e) {
        logger.error("Test error", e);
        String screenshot = captureAndLogScreenshot("testSomething_ERROR");
        logFailWithScreenshot("Test error: " + e.getMessage(), screenshot);
        fail(e);
    }
}
```

### Pattern 2: Multi-Step Test
```java
@Test
void testMultipleSteps() {
    createExtentTest("TC_002", "Verify multiple steps");
    
    try {
        logInfo("Step 1: Login");
        page.login("user", "pass");
        logPass("Login successful");
        
        logInfo("Step 2: Navigate");
        page.navigateTo("dashboard");
        logPass("Navigation successful");
        
        logInfo("Step 3: Verify");
        assertTrue(page.isElementVisible(), "Element should be visible");
        logPass("Element verification successful");
        
    } catch (AssertionError e) {
        logger.error("Assertion error", e);
        String screenshot = captureAndLogScreenshot("testMultipleSteps_ASSERTION");
        logFailWithScreenshot("Assertion failed: " + e.getMessage(), screenshot);
        fail(e.getMessage());
    } catch (Exception e) {
        logger.error("Unexpected error", e);
        String screenshot = captureAndLogScreenshot("testMultipleSteps_ERROR");
        logFailWithScreenshot("Error: " + e.getMessage(), screenshot);
        fail(e);
    }
}
```

### Pattern 3: Parameterized Test
```java
@ParameterizedTest
@CsvSource({
    "user1@test.com, Pass@123",
    "user2@test.com, Pass@456"
})
void testWithParams(String email, String password) {
    createExtentTest("TC_003_" + email, "Test with: " + email);
    
    try {
        logInfo("Testing login with: " + email);
        page.login(email, password);
        logPass("Login successful for: " + email);
    } catch (Exception e) {
        logger.error("Error for: " + email, e);
        String screenshot = captureAndLogScreenshot("testWithParams_" + email);
        logFailWithScreenshot("Failed for " + email + ": " + e.getMessage(), screenshot);
        fail(e);
    }
}
```

## Testing the Migration

After updating a test file:

1. **Build the project:**
   ```bash
   mvn clean install
   ```

2. **Run the updated test:**
   ```bash
   mvn clean test -Dtest=YourTestClass
   ```

3. **Check artifacts:**
   - Logs: `logs/sportyshoes-qa.log`
   - Report: `test-output/reports/ExtentReport_*.html`
   - Screenshots: `test-output/screenshots/`

4. **Verify HTML Report:**
   - Open the report file
   - Confirm all test steps appear
   - Check screenshots are attached on failures

## Gradual Migration Strategy

If you have many test files, migrate gradually:

### Phase 1: Core Tests
- Update 2-3 core test files first
- Test thoroughly
- Verify reports and screenshots

### Phase 2: Feature-Specific Tests
- Update test files by feature (Login, Product, etc.)
- Batch update if files are similar

### Phase 3: Remaining Tests
- Update remaining test files
- Update utility test classes

### Phase 4: Optimization
- Review and optimize logging
- Adjust log levels if needed
- Fine-tune screenshot capture

## Troubleshooting Migration Issues

### Issue: `TestBase not found`
**Solution:**
- Ensure `TestBase.java` is in `src/test/java/tests/`
- Run `mvn clean compile` to refresh
- Check imports in test file

### Issue: `setupExtentReports() method not found`
**Solution:**
- Verify test extends `TestBase`
- Check TestBase.java is properly created
- Rebuild project: `mvn clean install`

### Issue: `Logger not found`
**Solution:**
- Ensure `log4j2` dependency in pom.xml
- Run `mvn clean install`
- Check `log4j2.xml` exists in `src/test/resources/`

### Issue: Screenshots not captured during migration
**Solution:**
- Add `@ExtendWith(TestListener.class)` annotation (inherited from TestBase)
- Ensure try-catch wraps all test code
- Call `captureAndLogScreenshot()` or use automatic capture
- Check `test-output/screenshots/` folder is created

### Issue: No report generated
**Solution:**
- Verify `setupExtentReports()` called in `@BeforeAll`
- Verify `tearDownExtentReports()` called in `@AfterAll`
- Check file permissions for `test-output/` folder
- Review logs for initialization errors

## Performance Considerations

After migration:

- **Logging:** May increase execution time by 5-10%
- **Screenshots:** Adds time on failures (usually < 1s per screenshot)
- **Reports:** Generation is async, doesn't block tests

## Summary

The migration process:
1. ✓ Change `extends BaseDriver` → `extends TestBase`
2. ✓ Add `setupExtentReports()` in `@BeforeAll`
3. ✓ Add `tearDownExtentReports()` in `@AfterAll`
4. ✓ Add `createExtentTest()` at start of each test
5. ✓ Add logging and screenshots with try-catch
6. ✓ Build and run: `mvn clean test`
7. ✓ Review reports and logs

**Time estimate per test file:** 5-10 minutes

**Total time for full migration:** Depends on number of tests (typically 1-2 hours for medium projects)

---
**Happy migrating! 🚀**
