package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.BaseDriver;
import pages.RegisterPage;
import tests.TestBase;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Registration Tests")
public class RegistrationTests extends TestBase {

    private static RegisterPage registerPage;

    @BeforeAll
    static void setUp() {
    	logger.info("=== Starting Register Test Suite ===");
        BaseDriver.initDriver();
        registerPage = new RegisterPage(BaseDriver.driver);
        setupExtentReports();

    }

    @AfterAll
    static void tearDown() {
    	logger.info("=== Ending Login Test Suite ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();
    }

    @BeforeEach
    void openRegisterPage() {
    	try {
			logger.info("Opening registration page...");
			registerPage.navigate();
			logInfo("Registration page opened successfully");
		} catch (Exception e) {
			logger.error("Failed to open registration page", e);
			logFail("Failed to navigate to registration page");
		}		
        
    }

    @Test
    @Order(1)
    @DisplayName("TC_REG_01: Successful registration with valid data")
    void testSuccessfulRegistration() {
    	createExtentTest("TC_REG_01","Verify that Successful registration with valid data");
        
        try {
            logInfo("Attempting to successful registration with valid data");
            
            String uniqueEmail = "user_" + System.currentTimeMillis() + "@test.com";
            registerPage.enterUsernameAndPassword( uniqueEmail, "Test@1234");
            registerPage.clickSubmit();
            
            logInfo("Verifying successful registration with valid data");
            assertTrue(registerPage.isSuccessMessageDisplayed(),
                    "Success message should be shown after valid registration");
            assertTrue(registerPage.getSuccessMessage().toLowerCase().contains("success"),
                    "Success message text should contain 'success'");
            
            logPass("Registration successful and message is displayed");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_REG_01_FAILURE");
            logFailWithScreenshot("Successful registration test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_REG_01_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
       
    }

    @Test
    @Order(2)
    @DisplayName("TC_REG_02: Duplicate email shows error")
    void testDuplicateEmailError() {
    	createExtentTest("TC_REG_02","Verify that duplicate email shows error");
        
        try {
            logInfo("Attempting to error registration with duplicate data");
            
            String uniqueEmail = "user_" + System.currentTimeMillis() + "@test.com";
            registerPage.enterUsernameAndPassword( uniqueEmail, "Test@1234");
            registerPage.clickSubmit();
            
            logInfo("Verifying error in registration with duplicate email");
            assertTrue(registerPage.isErrorMessageDisplayed(),
                    "Error should be shown when registering with an already-used email");
      	  	
            
            logPass("Registration  unsuccessful with duplicate email and error message is displayed");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_REG_02_FAILURE");
            logFailWithScreenshot("Registration unsuccessful test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_REG_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    	
    	
         }

    @Test
    @Order(3)
    @DisplayName("TC_REG_03: Missing first name shows validation error")
    
    void testMissingFirstName() {
    	createExtentTest("TC_REG_03","Missing first name shows validation error");
        
        try {
            logInfo("Validation error occurs with missing first name");
            
            registerPage.fillRegistrationForm("", "Doe", "newuser@test.com", "Test@1234", "9876543210");
            registerPage.clickSubmit();
            
            
            logInfo("Validation error in registration occurs with missing first name");
            assertTrue(registerPage.isErrorMessageDisplayed(), "Error expected when first name is missing");
      	  	
            
            logPass("Missing first name shows validation error and error message is displayed");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_REG_03_FAILURE");
            logFailWithScreenshot("Missing first name test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_REG_03_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
    }

    @Test
    @Order(4)
    @DisplayName("TC_REG_04: Invalid email format shows error")
    void testInvalidEmailFormat() {
    	createExtentTest("TC_REG_04","Invalid email format shows error");
        
        try {
            logInfo("Invalid email format shows error");
            
            registerPage.enterUsernameAndPassword("Test", "Test@1234");
            registerPage.clickSubmit();
            
            
            logInfo("Error occurs in registration occurs with invalid email format");
            assertTrue(registerPage.isErrorMessageDisplayed(), "Error expected for invalid email format");
      	  	
            
            logPass("Invalid email format shows error in registration");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_REG_04_FAILURE");
            logFailWithScreenshot("Invalid email format test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_REG_04_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    	
        
        
    }

    @Test
    @Order(5)
    @DisplayName("TC_REG_05: Short password shows error")
    void testShortPassword() {
    	createExtentTest("TC_REG_05","Short password shows error");
        
        try {
            logInfo("Short password shows error");
            
            registerPage.enterUsernameAndPassword("Test", "123");
            registerPage.clickSubmit();
            
            
            logInfo("Error occurs in registration occurs with short password");
            assertTrue(registerPage.isErrorMessageDisplayed(), "Error expected for password shorter than minimum length");
      	  	logPass("Short Password shows error in registration");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_REG_05_FAILURE");
            logFailWithScreenshot("Short Password test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_REG_05_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    	
        
        		
    }

    @ParameterizedTest
    @CsvSource({
        "'',     Doe,    p@test.com,       Pass@1234, 9876543210",
        "John,   '',     q@test.com,       Pass@1234, 9876543210",
        "John,   Doe,    '',               Pass@1234, 9876543210",
        "John,   Doe,    r@test.com,       '',        9876543210"
    })
    @Order(6)
    @DisplayName("TC_REG_06: All required fields are validated")
    void testRequiredFieldValidation(String first, String last, String email, String pass, String phone) {
    	createExtentTest("TC_REG_06","All required fields are validated");
        
        try {
            logInfo("All required fields are validated");	
            
            registerPage.navigate();
            registerPage.fillRegistrationForm(first, last, email, pass, phone);
            registerPage.clickSubmit();
            
            
            logInfo("Error doesnt occur in registration occurs with all required fields missing");
            assertTrue(registerPage.isErrorMessageDisplayed(),
                    "Validation error expected for: first=" + first + " last=" + last + " email=" + email);
      	  	logPass("Validation error expected with all required fields missing");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_REG_06_FAILURE");
            logFailWithScreenshot("All required fields missing test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_REG_06_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    	
        
        
    }

    @Test
    @Order(7)
    @DisplayName("TC_REG_07: Password field masks input")
    void testPasswordFieldIsMasked() {
    	createExtentTest("TC_REG_07","Password field masks input");
        
        try {
            logInfo("Checking if password field masks input");	
            
            String fieldType = registerPage.getPasswordField().getAttribute("type");
            
            
            logInfo("Checking if password field masks input");
            assertEquals("password", fieldType, "Password field type should be 'password' to mask input");
      	  	logPass("Checking if password field masks input is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_REG_07_FAILURE");
            logFailWithScreenshot("Checking if password field maskts input input get failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_REG_07_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
        
    }
}
