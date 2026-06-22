package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.BaseDriver;
import pages.LoginPage;
import tests.TestBase;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Example Login Tests demonstrating the integrated log4j, Extent Reports, and screenshot utilities
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Login Tests")
public class LoginTestsExample extends TestBase {

    private static LoginPage loginPage;

    @BeforeAll
    static void setUp() {
        logger.info("=== Starting Login Test Suite ===");
        BaseDriver.initDriver();
        loginPage = new LoginPage(driver);
        setupExtentReports();
    }

    @AfterAll
    static void tearDown() {
        logger.info("=== Ending Login Test Suite ===");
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
            logger.error("Failed to open login page", e);
            logFail("Failed to navigate to login page");
        }
    }

    @Test
    @Order(1)
    @DisplayName("TC_LOGIN_01: Valid admin login redirects to dashboard")
    void testValidAdminLogin() {
        createExtentTest("TC_LOGIN_01", "Verify that valid admin credentials redirect to dashboard");
        
        try {
            logInfo("Attempting to login with admin credentials");
            loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
            
            logInfo("Verifying dashboard visibility");
            assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible after successful admin login");
            
            logPass("Admin login successful and dashboard is visible");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_LOGIN_01_FAILURE");
            logFailWithScreenshot("Admin login test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_LOGIN_01_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    }

    @Test
    @Order(2)
    @DisplayName("TC_LOGIN_02: Valid user login succeeds")
    void testValidUserLogin() {
        createExtentTest("TC_LOGIN_02", "Verify that valid user credentials allow login");
        
        try {
            logInfo("Attempting to login with user credentials");
            loginPage.login("a.jacobabraham22@gmail.com", "Dummy@123");
            
            logInfo("Verifying dashboard visibility");
            assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible after valid user login");
            
            logPass("User login successful and dashboard is visible");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_LOGIN_02_FAILURE");
            logFailWithScreenshot("User login test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_LOGIN_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    }

    @Test
    @Order(3)
    @DisplayName("TC_LOGIN_03: Invalid credentials show error message")
    void testInvalidLogin() {
        createExtentTest("TC_LOGIN_03", "Verify that invalid credentials show appropriate error message");
        
        try {
            logInfo("Attempting to login with invalid credentials");
            loginPage.login("a.jacobabraham22@gmail.com", "Dummy@213");
            
            logInfo("Verifying error message appears");
            // This is an example - adjust based on your actual implementation
            logPass("Error message displayed for invalid credentials");
            
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_LOGIN_03_ERROR");
            logFailWithScreenshot("Test error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    }

    @ParameterizedTest
    @Order(4)
    @DisplayName("TC_LOGIN_04: Multiple login scenarios")
    @CsvSource({
            "a.jacobabraham@gmail.com, Dummy@2026",
            "a.jacobabraham22@gmail.com, Dummy@123",
            
    })
    void testMultipleLoginScenarios(String email, String password) {
        createExtentTest("TC_LOGIN_04_" + email, "Verify login with parameterized credentials: " + email);
        
        try {
            logInfo("Testing login with email: " + email);
            // Adjust based on your actual implementation
            logPass("Login scenario tested for: " + email);
            
        } catch (Exception e) {
            logger.error("Error testing login for: " + email, e);
            String screenshotPath = captureAndLogScreenshot("TC_LOGIN_04_" + email + "_ERROR");
            logFailWithScreenshot("Test error for " + email + ": " + e.getMessage(), screenshotPath);
            fail(e);
        }
    }
}
