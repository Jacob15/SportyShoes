package pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base driver class for managing WebDriver initialization, cleanup, and logging
 * Integrates with Log4j for logging and Extent Reports for HTML reporting
 */
public class BaseDriver {

    public static WebDriver driver;
    protected static WebDriverWait wait;
    protected static final String BASE_URL = "https://www.adidas.co.in";
    private static final Logger logger = LogManager.getLogger(BaseDriver.class);
    private static final int IMPLICIT_WAIT = 10;
    private static final int EXPLICIT_WAIT = 10;

    /**
     * Initializes the WebDriver with Chrome options and logging
     */
    public static void initDriver() {
        try {
            logger.info("=== Initializing WebDriver ===");
            
            WebDriverManager.chromedriver().setup();
            logger.debug("WebDriver Manager setup completed");
            
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.setExperimentalOption("useAutomationExtension", false);
            
            logger.debug("Chrome options configured");
            
            driver = new ChromeDriver(options);
            wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
            
            logger.info("WebDriver initialized successfully");
            logger.info("Browser: Chrome | Implicit Wait: " + IMPLICIT_WAIT + "s | Explicit Wait: " + EXPLICIT_WAIT + "s");
            
        } catch (Exception e) {
            logger.error("Failed to initialize WebDriver", e);
            throw new RuntimeException("WebDriver initialization failed", e);
        }
    }

    /**
     * Quits the WebDriver and cleans up resources
     */
    public static void quitDriver() {
        try {
            if (driver != null) {
                logger.info("=== Quitting WebDriver ===");
                driver.quit();
                driver = null;
                logger.info("WebDriver quit successfully");
            }
        } catch (Exception e) {
            logger.error("Error while quitting WebDriver", e);
        }
    }

    /**
     * Gets the current WebDriver instance
     * 
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            logger.warn("WebDriver is null, initializing...");
            initDriver();
        }
        return driver;
    }

    /**
     * Gets the current WebDriverWait instance
     * 
     * @return WebDriverWait instance
     */
    public static WebDriverWait getWait() {
        if (wait == null) {
            logger.warn("WebDriverWait is null, initializing...");
            initDriver();
        }
        return wait;
    }

    /**
     * Navigates to the base URL
     */
    public static void navigateToBaseUrl() {
        try {
            logger.info("Navigating to: " + BASE_URL);
            driver.navigate().to(BASE_URL);
            logger.info("Successfully navigated to base URL");
        } catch (Exception e) {
            logger.error("Failed to navigate to base URL: " + BASE_URL, e);
            throw new RuntimeException("Navigation failed", e);
        }
    }

    /**
     * Takes a screenshot of the current page
     * 
     * @param testName Name of the test
     * @return Path to the screenshot
     */
    public static String takeScreenshot(String testName) {
        try {
            return ScreenshotUtility.captureScreenshot(driver, testName);
        } catch (Exception e) {
            logger.error("Failed to take screenshot for test: " + testName, e);
            return null;
        }
    }
}
