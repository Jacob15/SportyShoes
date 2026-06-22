package tests;

import org.junit.jupiter.api.*;
import pages.BaseDriver;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Checkout & Order Tests")
public class CheckoutTests extends TestBase {

    private static CheckoutPage checkoutPage;
    private static ProductPage  productPage;
    private static LoginPage    loginPage;

    @BeforeAll
    static void setUp() {
    	logger.info("=== Starting Cart Test Suite ===");
        BaseDriver.initDriver();
        checkoutPage = new CheckoutPage(BaseDriver.driver);
        productPage  = new ProductPage(BaseDriver.driver);
        loginPage    = new LoginPage(BaseDriver.driver);

        loginPage.navigate();
        loginPage.login("testuser@sportyshoes.com", "User@123");

        // Add a product to cart before checkout tests
        productPage.navigateToProduct("JN3705");
        productPage.selectSize();
        //productPage.setQuantity("1");
        productPage.clickAddToCart();
        setupExtentReports();
    }

    @AfterAll
    static void tearDown() {
    	logger.info("=== Ending checkout Test Suite ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();
    }

    @BeforeEach
    void openCheckoutPage() {
    	try {
			logger.info("Opening Checkout page...");
			checkoutPage.navigate();
			logInfo("Checkout page is opened successfully");
		} catch (Exception e) {
			logger.error("Failed to open Checkout page", e);
			logFail("Failed to open checkout page");
		}
        
    }

    @Test
    @Order(1)
    @DisplayName("TC_CHK_01: Checkout page loads successfully")
    void testCheckoutPageLoads() {
    	createExtentTest("TC_CHK_01","Checkout page loads successfully");
    	try {
            logInfo("Attempting to navigate to checkout page");
            
                    
            logInfo("Verifying to see the navigation to checkout page is successful");
            
            String url = BaseDriver.driver.getCurrentUrl();
            assertTrue(url.contains("checkout"), "URL should contain 'checkout'");
     
            
            logPass("Verification to see the navigation to checkout page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CHK_01_FAILURE");
            logFailWithScreenshot("Verification to see the navigation to checkout page is successful: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CHK_01_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

           }

    @Test
    @Order(2)
    @DisplayName("TC_CHK_02: Order total is displayed on checkout page")
    void testOrderTotalDisplayed() {
    	createExtentTest("TC_CHK_02","Order total is displayed on checkout page");
    	try {
            logInfo("Attempting to find order total is available on the checkout page");
            
                    
            logInfo("Verifying in finding order total is available on checkout page is successful");
            
            String total = checkoutPage.getOrderTotal();
            assertFalse(total.isBlank(), "Order total should be shown on the checkout page");
     
            
            logPass("Verification to see the Order total in the checkout page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CHK_02_FAILURE");
            logFailWithScreenshot("Verification to see the navigation to checkout page is successful: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CHK_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
    }

    @Test
    @Order(3)
    @DisplayName("TC_CHK_03: Successful order placement with COD")
    void testSuccessfulOrderWithCOD() {
    	createExtentTest("TC_CHK_03","Successful order placement with Cash on Delivery");
    	try {
            logInfo("Attempting to find order placement with Cash on Delivery");
            checkoutPage.fillShippingAddress("12 Main Street", "Mumbai", "Maharashtra", "400001");
            checkoutPage.selectPaymentMethod();
            checkoutPage.clickPlaceOrder();
                    
            logInfo("Verifying in finding order placement with Cash on Delivery is successful");
            
            String total = checkoutPage.getOrderTotal();
            assertTrue(checkoutPage.isOrderConfirmed(),
                    "Order confirmation should be shown after placing order with Cash on Delivery");
     
            
            logPass("Verification to see finding order placement with cash on delivery is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CHK_03_FAILURE");
            logFailWithScreenshot("Verification to see finding order placement with cash on delivery is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CHK_03_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
        
    }

    @Test
    @Order(4)
    @DisplayName("TC_CHK_04: Order ID is generated and displayed")
    void testOrderIdGenerated() {
    	createExtentTest("TC_CHK_04","Order ID is generated and displayed");
    	try {
            logInfo("Attempting to find Order ID is generated and displayed");
            checkoutPage.fillShippingAddress("12 Main Street", "Mumbai", "Maharashtra", "400001");
            checkoutPage.selectPaymentMethod();
            checkoutPage.clickPlaceOrder();
                    
            logInfo("Attempting to verify Order ID is generated and displayed");
            
            String orderId = checkoutPage.getOrderId();
            assertFalse(orderId.isBlank(), "A unique Order ID should be generated and displayed");
   
            
            logPass("Verification to see Order ID generated is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CHK_04_FAILURE");
            logFailWithScreenshot("Verification to see order ID generated and displayed is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CHK_03_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

       
            }

    @Test
    @Order(5)
    @DisplayName("TC_CHK_05: Missing shipping address fields show validation error")
    void testMissingAddressValidation() {
    	createExtentTest("TC_CHK_05","Missing shipping address fields show validation error");
    	try {
            logInfo("Validation error is displayed for missing shipping address fields");
            checkoutPage.fillShippingAddress("", "Mumbai", "Maharashtra", "400001");
            checkoutPage.clickPlaceOrder();
                    
            logInfo("Attempting to verify validation error is generated and displayed");
            
            String url = BaseDriver.driver.getCurrentUrl();
            assertTrue(url.contains("checkout"),
                    "Page should stay on checkout when required address fields are missing");
     
            logPass("Verification to see validation error is displayed for missing shipping fields");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CHK_05_FAILURE");
            logFailWithScreenshot("Validation error for missing shipping fields is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CHK_05_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

    	
        
           }

    @Test
    @Order(6)
    @DisplayName("TC_CHK_06: Card payment flow accepts valid card details")
    void testCardPaymentFlow() {
    	createExtentTest("TC_CHK_06","Card payment flow accepts valid card details");
    	try {
            logInfo("Card Payment flow accepts valid card details");
            checkoutPage.fillShippingAddress("12 Main Street", "Delhi", "Delhi", "110001");
            checkoutPage.selectPaymentMethod();
            checkoutPage.fillCardDetails("4111111111111111", "12/26", "123");
            checkoutPage.clickPlaceOrder();
                    
            logInfo("Card Payment flow accepts valid card details is successful");
            
            assertTrue(checkoutPage.isOrderConfirmed(),
                    "Order should be confirmed with valid card details");
     
            logPass("Verification to see card payment flow accepts valid card details");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CHK_06_FAILURE");
            logFailWithScreenshot("Validation to see card payment flow is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CHK_06_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
        
    }
}
