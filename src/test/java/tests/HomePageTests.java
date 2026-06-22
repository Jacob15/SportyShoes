package tests;

import org.junit.jupiter.api.*;
import pages.BaseDriver;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Home Page Tests")
public class HomePageTests extends TestBase {

    private static HomePage homePage;

    @BeforeAll
    static void setUp() {
    	logger.info("=== Starting Register Test Suite ===");
        BaseDriver.initDriver();
        homePage = new HomePage(BaseDriver.driver);
        setupExtentReports();
    }

    @AfterAll
    static void tearDown() {
    	logger.info("=== Ending Register Test Suite ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();
    }

    @BeforeEach
    void openHomePage() {
    	try {
			logger.info("Opening Home page...");
			homePage.navigate();
			logInfo("Home page opened successfully");
		} catch (Exception e) {
			logger.error("Failed to open Home page", e);
			logFail("Failed to navigate to Home page");
		}		
    
        
    }

    @Test
    @Order(1)
    @DisplayName("TC_HOME_01: Home page loads with correct title")
    void testHomePageTitle() {
    	createExtentTest("TC_HOME_01","Verify that home page loads with correct title");
        
        try {
            logInfo("Attempting to verify home page title");
            
            String title = homePage.getPageTitle();
            
            logInfo("Verifying home page title: " + title);
            assertEquals("adidas India Official Website | Sneakers and Sportswear | adidas IN", title);
            
            logPass("Verifying home page title is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_HOME_01_FAILURE");
            logFailWithScreenshot("Verification of home page title test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_HOME_01_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
        
    }

    @Test
    @Order(2)
    @DisplayName("TC_HOME_02: Brand logo is visible")
    void testLogoIsVisible() {
    	createExtentTest("TC_HOME_02","Verify that brand logo is visible on home page");
        
        try {
            logInfo("Attempting to verify brand logo visibility on home page");
            
            
            
            logInfo("Verifying brand logo ");
            assertTrue(homePage.isLogoVisible(), "Brand logo should be visible on home page");
            
            logPass("Verifying brand logo is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_HOME_02_FAILURE");
            logFailWithScreenshot("Verification of brand logo test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_HOME_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
     
        	
    }

    @Test
    @Order(3)
    @DisplayName("TC_HOME_03: Featured products section is displayed")
    void testFeaturedProductsVisible() {
    	createExtentTest("TC_HOME_03","Featured products section should be visible on home page");
        
        try {
            logInfo("Attempting to verify featured products section on home page");
            
            
            
            logInfo("Verifying Featured products section visibility");
            assertTrue(homePage.isFeaturedSectionVisible(), "Featured products section should be visible");
            
            logPass("Verifying featured products section is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_HOME_03_FAILURE");
            logFailWithScreenshot("Verification of featured products section test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_HOME_03_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
    }

    @Test
    @Order(4)
    @DisplayName("TC_HOME_04: Product cards are displayed")
    void testProductCardsVisible() {
    	createExtentTest("TC_HOME_04","Product cards are displayed on home page");
    	try {
            logInfo("Attempting to verify Products Cards are displayed on home page");
            
            
            
            logInfo("Verifying Product Cards visibility");
            assertTrue(homePage.isProductCardDisplayed(), "At least one product card should be displayed");
            
            logPass("Verifying Product Cards is visible is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_HOME_04_FAILURE");
            logFailWithScreenshot("Verification of product cards test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_HOME_04_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
    }

    @Test
    @Order(5)
    @DisplayName("TC_HOME_05: Navigation links - Login is present")
    void testLoginLinkPresent() {
    	createExtentTest("TC_HOME_05","Navigation links - Login is present on home page");
    	try {
            logInfo("Attempting to verify Navigation links - Login is present on home page");
            
            
            
            logInfo("Verifying login link should be clickable");
            
            assertDoesNotThrow(() -> homePage.clickLogin(), "Login link should be clickable");
            
            logPass("Verification of login link clickable is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_HOME_05_FAILURE");
            logFailWithScreenshot("Verification of login link clickable test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_HOME_05_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
    }

    @Test
    @Order(6)
    @DisplayName("TC_HOME_06: Navigation links - Register is present")
    void testRegisterLinkPresent() {
    	createExtentTest("TC_HOME_06","Navigation links - Register is present on home page");
    	try {
            logInfo("Attempting to verify Navigation links - Register is present on home page");
            
            
            
            logInfo("Verifying Register link should be clickable");
            
            assertDoesNotThrow(() -> homePage.clickRegister(), "Register link should be clickable");;
            
            logPass("Verification of Register link clickable is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_HOME_06_FAILURE");
            logFailWithScreenshot("Verification of Register link clickable test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_HOME_06_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
 
    	
        
    }

    @Test
    @Order(7)
    @DisplayName("TC_HOME_07: Search by keyword returns results")
    void testSearchReturnsResults() {
    	createExtentTest("TC_HOME_07","Search by keyword returns results");
    	try {
            logInfo("Attempting to search by keyword returns results on home page");
            
            homePage.navigate();
            homePage.searchProduct("Nike");
            
            logInfo("Verifying search by keyword returns results on home page");
            
            assertTrue(homePage.isProductCardDisplayed(), "Search should return product results");
            
            logPass("Verification of search by keyword return results on home page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_HOME_07_FAILURE");
            logFailWithScreenshot("Verification of search by keyword test results on home page test failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_HOME_07_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
 
        
        
    }

    @Test
    @Order(8)
    @DisplayName("TC_HOME_08: Category links are displayed")
    void testCategoryLinksPresent() {
    	createExtentTest("TC_HOME_08","Category links are displayed on home page");
	try {
        logInfo("Attempting to display category links results on home page");
        
                
        logInfo("Verifying atleast one category link should be present on home page");
        
        assertTrue(homePage.getCategoryCount() > 0, "At least one category link should be present");
        
        logPass("Verification of atleast one category link is successful");
        
    } catch (AssertionError e) {
        logger.error("Test failed: " + e.getMessage());
        String screenshotPath = captureAndLogScreenshot("TC_HOME_08_FAILURE");
        logFailWithScreenshot("Verification of display of category links results on home page test failed: " + e.getMessage(), screenshotPath);
        fail(e.getMessage());
    } catch (Exception e) {
        logger.error("Unexpected error during test", e);
        String screenshotPath = captureAndLogScreenshot("TC_HOME_08_ERROR");
        logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
        fail(e);
    }

    	
    	
        
    }
}
