package tests;

import org.junit.jupiter.api.*;
import pages.BaseDriver;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Shopping Cart Tests")
public class CartTests extends TestBase {

    private static CartPage    cartPage;
    private static ProductPage productPage;
    private static LoginPage   loginPage;

    @BeforeAll
    static void setUp() {
    	logger.info("=== Starting Cart Test Suite ===");
        BaseDriver.initDriver();
        cartPage    = new CartPage(BaseDriver.driver);
        productPage = new ProductPage(BaseDriver.driver);
        loginPage   = new LoginPage(BaseDriver.driver);

        // Login once before all cart tests
        loginPage.navigate();
        loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
        setupExtentReports();
    }

    @AfterAll
    static void tearDown() {
    	logger.info("=== Ending cart Test Suite ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();
    }
    @BeforeEach
    void openCartPage() {
    	try {
			logger.info("Opening Cart page...");
			cartPage.navigate();
			logInfo("Cart page is opened successfully");
		} catch (Exception e) {
			logger.error("Failed to open cart page", e);
			logFail("Failed to navigate to cart page");
		}		
        
    }

    @Test
    @Order(1)
    @DisplayName("TC_CART_01: Cart is empty for new session")
    void testCartIsEmptyInitially() {
    	createExtentTest("TC_CART_01","Cart should be empty when a new session starts");
    	try {
            logInfo("Attempting to open cart items page when a new session starts");
            
            cartPage.navigate();        
            logInfo("Verifying to see if cart items page is empty for a new session");
            
            assertTrue(cartPage.isCartEmpty(), "Cart should be empty at the start of a new session");
            
            logPass("Verification to see if cart items page is empty for a new session is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_01_FAILURE");
            logFailWithScreenshot("Verification of cart items page is empty for a new session is successful: " + e.getMessage(), screenshotPath);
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
    @DisplayName("TC_CART_02: Adding a product increases cart count")
    void testAddProductIncreasesCount() {
    	createExtentTest("TC_CART_02","Adding a product increase cart count");
    	try {
            logInfo("Attempting to add a product increase cart count");
            
            productPage.navigateToProduct("JN3705");
            productPage.selectSize();
           // productPage.setQuantity("1");
            productPage.clickAddToCart();  
            logInfo("Verifying to see if adding a product increase cart count");
            
            cartPage.navigate();
            int itemCount = cartPage.getCartItemCount();
            assertTrue(itemCount > 0, "Cart should contain at least one item after adding a product");
            
            logPass("Verification to see if adding a product increases cart count successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_02_FAILURE");
            logFailWithScreenshot("Verification to see if adding a product increases cart count successful: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CART_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        

        
    }

    @Test
    @Order(3)
    @DisplayName("TC_CART_03: Cart badge reflects number of items")
    void testCartBadgeCount() {
    	createExtentTest("TC_CART_03","Cart badge should reflect the number of items in the cart");
    	try {
            logInfo("Attempting to add a product to verify if cart badge reflects number of items in the cart");
            
            cartPage.navigate();
            logInfo("Verifying to see if adding a product increases cart count in the badge");
            
            cartPage.navigate();
            String badge = cartPage.getCartBadgeCount();
            assertNotNull(badge, "Cart badge count should not be null");
            assertFalse(badge.isBlank(), "Cart badge should display a count");
            
            logPass("Verification to see if adding a product increases cart count successful in the badge");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_03_FAILURE");
            logFailWithScreenshot("Verification to see if adding a product increases cart count successful: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CART_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
       
    }

    @Test
    @Order(4)
    @DisplayName("TC_CART_04: Cart total is calculated and displayed")
    void testCartTotalIsDisplayed() {
    	createExtentTest("TC_CART_04","Cart total is calculated and displayed when items are in the cart");
    	try {
            logInfo("Cart total is calculated and displayed when items are in the cart");
            
            cartPage.navigate();
            logInfo("Verifying to see if cart total is calculated and displayed when items are in the cart");
            
            String total = cartPage.getTotalAmount();
            assertFalse(total.isBlank(), "Cart total should be displayed when items are in the cart");
            
            logPass("Verification to see if adding a cart total is calculated and displayed when items are in the cart successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_04_FAILURE");
            logFailWithScreenshot("Cart total calculated is getting failed " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CART_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
        
    }

    @Test
    @Order(5)
    @DisplayName("TC_CART_05: Adding two different products shows correct count")
    void testAddTwoProducts() {
    	createExtentTest("TC_CART_05","Adding two different products should show correct count in the cart");
    	try {
            logInfo("Adding two different products should show correct count in the cart");
            productPage.navigateToProduct("JN3705");
            productPage.selectSize();
           // productPage.setQuantity("1");
            productPage.clickAddToCart();
            
            logInfo("Verifying to see adding two different products should show correct count in the cart");
            
            cartPage.navigate();
            assertTrue(cartPage.getCartItemCount() >= 2,
                    "Cart should have at least 2 items after adding two different products");
            
            logPass("Verification to see  adding two different products should show correct count in the cart successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_05_FAILURE");
            logFailWithScreenshot("Cart having atleast 2 items after adding two different products getting failed " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CART_05_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

    	
        

        
    }

    @Test
    @Order(6)
    @DisplayName("TC_CART_06: Remove item decreases cart count")
    void testRemoveItemDecreasesCount() {
    	createExtentTest("TC_CART_06","Removing an item from the cart should decrease the item count");
    	try {
            logInfo("Removing an item from the cart should decrease the count in the cart");
            cartPage.navigate();
            
            logInfo("Verifying to see removing an item from the cart should decrease count in the cart");
            
            
            int countBefore = cartPage.getCartItemCount();
            if (countBefore > 0) {
                cartPage.removeItem(0);
                cartPage.navigate();
                int countAfter = cartPage.getCartItemCount();
                assertTrue(countAfter < countBefore,
                        "Cart item count should decrease after removing an item");
            }
            
            logPass("Verification to see removing an item from the cart should decrease count in the cart successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_06_FAILURE");
            logFailWithScreenshot("Removing 2 items from the cart should decrease the cart count getting failed " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CART_06_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

    	
        
       
    }

    @Test
    @Order(7)
    @DisplayName("TC_CART_07: Continue Shopping link returns to store")
    void testContinueShoppingLink() {
    	createExtentTest("TC_CART_07","Continue shopping link should return to the store page");
    	try {
            logInfo("Continue shopping link should return to the store page");
            cartPage.navigate();
            cartPage.clickContinueShopping();     
            logInfo("Verifying to see continue shopping link should return to the store page");
            String url = BaseDriver.driver.getCurrentUrl();
            assertFalse(url.contains("/cart"), "URL should change away from cart after clicking Continue Shopping");
                
            logPass("Verification to see continue shopping link returning to the store page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_07_FAILURE");
            logFailWithScreenshot("Continue shopping link returning to the store page is getting failed " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CART_07_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        } 	
        
        
        
    }

    @Test
    @Order(8)
    @DisplayName("TC_CART_08: Checkout button is clickable when cart has items")
    void testCheckoutButtonClickable() {
        // Add item to ensure cart is not empty
    	createExtentTest("TC_CART_08","Checkout button is clickable when cart has items");
    	try {
            logInfo("Checkout button is clickable when cart has items");
            productPage.navigateToProduct("JN3705");
            productPage.selectSize();
            //productPage.setQuantity("1");
            productPage.clickAddToCart();   
            logInfo("Verifying to see if checkout button is clickable");
            cartPage.navigate();
            assertDoesNotThrow(() -> cartPage.clickCheckout(),
                    "Checkout button should be clickable when cart contains items");
                
            logPass("Verification to see if checkout button is clickable is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_CART_08_FAILURE");
            logFailWithScreenshot("Checkout button is clickable is getting failed " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_CART_08_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        } 	
     
        

        
    }
}
