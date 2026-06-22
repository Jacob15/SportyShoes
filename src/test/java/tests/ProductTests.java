package tests;

import org.junit.jupiter.api.*;
import pages.BaseDriver;
import pages.HomePage;
import pages.ProductPage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Product Tests")
public class ProductTests extends TestBase {

    private static ProductPage productPage;
    private static HomePage    homePage;

    @BeforeAll
    static void setUp() {
    	logger.info("=== Starting Product Test Suite ===");
        BaseDriver.initDriver();
        productPage = new ProductPage(BaseDriver.driver);
        homePage    = new HomePage(BaseDriver.driver);
        setupExtentReports();

    }

    @AfterAll
    static void tearDown() {
    	logger.info("=== Ending cart Test Suite ===");
        BaseDriver.quitDriver();
        tearDownExtentReports();

    }
    

    // ─── Product Detail ──────────────────────────────────────────

    @Test
    @Order(1)
    @DisplayName("TC_PROD_01: Product detail page loads with title")
    void testProductDetailTitleVisible() {
    	createExtentTest("TC_PROD_01","Product detail page loads with title");
    	try {
            logInfo("Attempting to open product detail page with title");
            
            productPage.navigateToProduct("JN3705");   
            logInfo("Verifying to see if product detail page with title for a new session");
            
            String title = productPage.getProductTitle();
            assertFalse(title.isBlank(), "Product title should not be blank on the detail page");
            
            logPass("Verification to see if the product title should not be blank on the detail page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_01_FAILURE");
            logFailWithScreenshot("Verification to see if the product title should not be blank is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_01_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }	
        
        
    }

    @Test
    @Order(2)
    @DisplayName("TC_PROD_02: Product price is displayed")
    void testProductPriceDisplayed() {
    	createExtentTest("TC_PROD_02","Product price is displayed");
    	try {
            logInfo("Attempting to show product price");
            
            productPage.navigateToProduct("JN3705");   
            logInfo("Verifying to see if product price is displayed");
            
            String price = productPage.getProductPrice();
            assertFalse(price.isBlank(), "Product price should be visible on the detail page");
            assertTrue(price.contains("₹") || price.contains("$"),
                    "Price should include a currency symbol");
            
            logPass("Verification to see if the product price should be visible on the detail page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_02_FAILURE");
            logFailWithScreenshot("Verification to see if the product price should be visible on the detail page is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_02_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
        
    }

    @Test
    @Order(3)
    @DisplayName("TC_PROD_03: Product image is visible")
    void testProductImageVisible() {
    	createExtentTest("TC_PROD_03","Product image is visible");
    	try {
            logInfo("Attempting to show product Image");
            
            productPage.navigateToProduct("JN3705");   
            logInfo("Verifying to see if product image is displayed");
            
            assertTrue(productPage.isProductImageVisible(), "Product image should be displayed");    
            logPass("Verification to see if the product image should be displayed on the detail page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_03_FAILURE");
            logFailWithScreenshot("Verification to see if the product image should be visible on the detail page is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_03_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
        
    }

    @Test
    @Order(4)
    @DisplayName("TC_PROD_04: Breadcrumb navigation is present")
    void testBreadcrumbVisible() {
    	createExtentTest("TC_PROD_04","Breadcrumb navigation is present");
    	try {
            logInfo("Attempting to show Breadcrum navigation");
            
            productPage.navigateToProduct("JN3705");   
            logInfo("Verifying to see if Breadcrum navigation is displayed");
            
            assertTrue(productPage.isBreadcrumbVisible(), "Breadcrumb trail should be visible on product page");    
            logPass("Verification to see if the Breadcrum navigation should be displayed on the detail page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_04_FAILURE");
            logFailWithScreenshot("Verification to see if the Breadcrum navigation should be visible on the detail page is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_04_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
        
    }

    @Test
    @Order(5)
    @DisplayName("TC_PROD_05: Stock status is shown")
    void testStockStatusShown() {
    	createExtentTest("TC_PROD_05","Stock status is shown");
    	try {
            logInfo("Attempting to show Stock status");
            
            productPage.navigateToProduct("JN3705");   
            logInfo("Verifying to see if stock status is displayed");
            
            assertTrue(productPage.isStockAvailable(), "Stock status should indicate 'In Stock'");    
            logPass("Verification to see if the stock status should be displayed on the detail page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_05_FAILURE");
            logFailWithScreenshot("Verification to see if the stock status should be visible on the detail page is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_05_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
    	
        
    }

    // ─── Add to Cart ─────────────────────────────────────────────

    @Test
    @Order(6)
    @DisplayName("TC_PROD_06: Add to cart with valid size and quantity")
    void testAddToCartWithValidInputs() {
    	createExtentTest("TC_PROD_06","Add to cart with valid size and quantity");
    	try {
            logInfo("Attempting to add cart with valid size and quantity");
            
            productPage.navigateToProduct("JN3705");   
            productPage.selectSize();
            logInfo("Verifying to see if valid size and quantity is displayed");
            
            assertDoesNotThrow(() -> productPage.clickAddToCart(),
                    "Add to cart should not throw when size and quantity are valid");;    
            logPass("Verification to see if the valid size and quantity should be displayed on the detail page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_06_FAILURE");
            logFailWithScreenshot("Verification to see if the valid size and quantity should be visible on the detail page is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_06_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
        

        
    }

    @Test
    @Order(7)
    @DisplayName("TC_PROD_07: Add to wishlist is clickable")
    void testAddToWishlist() {
    	createExtentTest("TC_PROD_07","Add to wishlist is clickable");
    	try {
            logInfo("Attempting to add to wishlisht");
            
            productPage.navigateToProduct("JN3705");   
            
            logInfo("Verifying to see if wishlist is displayed");
            
            assertDoesNotThrow(() -> productPage.clickAddToWishlist(),
                    "Add to wishlist button should be clickable");;    
            logPass("Verification to see if the wishlist button should be clickable on the detail page is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_07_FAILURE");
            logFailWithScreenshot("Verification to see if the Wishlist button should clickable on the detail page is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_07_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }

        
        
    }

    // ─── Category & Listing ──────────────────────────────────────

    @Test
    @Order(8)
    @DisplayName("TC_PROD_08: Category page displays products")
    void testCategoryPageShowsProducts() {
    	createExtentTest("TC_PROD_08","Category page displays products");
    	try {
            logInfo("Attempting for category page displays products");
            
            productPage.navigateToCategory("running");  
            
            logInfo("Verifying to see if category page displays products");
            
            int count = productPage.getProductCount();
            assertTrue(count > 0, "Category page should display at least one product");
      
            logPass("Verification to see if the category page displays products is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_08_FAILURE");
            logFailWithScreenshot("Verification to see if the category page display products should clickable on the detail page is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_08_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
        
           }

    @Test
    @Order(9)
    @DisplayName("TC_PROD_09: Sort by Price Low to High")
    void testSortByPriceLowHigh() {
    	createExtentTest("TC_PROD_09","Sort by price Low to High");
    	try {
            logInfo("Attempting for sort by price Low to High");
            
            productPage.navigateToCategory("running");  
            
            logInfo("Verifying for sort by price low to high");
            
            assertDoesNotThrow(() -> productPage.sortBy("Price: Low to High"),
                    "Sorting by price should not throw an exception");
            assertTrue(productPage.getProductCount() > 0, "Products should remain visible after sorting");
      
            logPass("Verification for sort by price low to high is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_09_FAILURE");
            logFailWithScreenshot("Verification for sort by price low to high is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_09_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
      
        
        
    }

    @Test
    @Order(10)
    @DisplayName("TC_PROD_10: Search from home page returns matching results")
    void testSearchReturnsMatchingProducts() {
    	createExtentTest("TC_PROD_10","Search from home page return matching results");
    	try {
            logInfo("Attempting to search from home page return matching results");
            
            homePage.navigate(); 
            homePage.searchProduct("Adidas");
            
            logInfo("Verifying to search from home page return matching results");
            
            assertTrue(homePage.isProductCardDisplayed(), "Search results should display product cards");
      
            logPass("Verification to search from home page return matching results is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_10_FAILURE");
            logFailWithScreenshot("Verification to search from home page return matching results is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_10_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
      
    	
        
        
       
    }

    @Test
    @Order(11)
    @DisplayName("TC_PROD_11: Search with no match shows empty result")
    void testSearchNoResultsMessage() {
    	createExtentTest("TC_PROD_11","Search with no match shows empty result");
    	try {
            logInfo("Attempting to search with no match shows empty results");
            
            homePage.navigate();
            homePage.searchProduct("xyzproductnotexist999");
            
            logInfo("Verifying to search with no match shows empty results");
            
            assertFalse(homePage.isProductCardDisplayed(),
                    "No product cards should appear for a non-matching search term");
       
      
            logPass("Verification to search with no match shows empty results is successful");
            
        } catch (AssertionError e) {
            logger.error("Test failed: " + e.getMessage());
            String screenshotPath = captureAndLogScreenshot("TC_PROD_11_FAILURE");
            logFailWithScreenshot("Verification to search with no match shows empty results matching results is getting failed: " + e.getMessage(), screenshotPath);
            fail(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during test", e);
            String screenshotPath = captureAndLogScreenshot("TC_PROD_11_ERROR");
            logFailWithScreenshot("Unexpected error: " + e.getMessage(), screenshotPath);
            fail(e);
        }
      
        
         }
}
