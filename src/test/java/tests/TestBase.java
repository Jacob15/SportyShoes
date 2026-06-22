package tests;

import com.aventstack.extentreports.ExtentTest;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pages.BaseDriver;
import pages.ExtentReportManager;
import pages.ScreenshotUtility;

/**
 * Base test class that should be extended by all test classes
 * Provides integration with Log4j, Extent Reports, and screenshot utilities
 */
@ExtendWith(TestListener.class)
public class TestBase extends BaseDriver {

    protected static ExtentTest extentTest;
    protected static final Logger logger = LogManager.getLogger(TestBase.class);

    @BeforeAll
    static void setupExtentReports() {
        try {
            logger.info("=== Setting up Extent Reports ===");
            ExtentReportManager.initializeReports();
            logger.info("Extent Reports setup completed");
        } catch (Exception e) {
            logger.error("Failed to setup Extent Reports", e);
        }
    }

    /**
     * Creates a test entry in the Extent Report
     * Should be called at the beginning of each test method
     * 
     * @param testName Name of the test
     * @param testDescription Description of the test
     */
    protected void createExtentTest(String testName, String testDescription) {
        try {
            extentTest = ExtentReportManager.createTest(testName, testDescription);
            logger.info("Extent test created: " + testName);
        } catch (Exception e) {
            logger.error("Failed to create Extent test: " + testName, e);
        }
    }

    /**
     * Logs a pass message to the Extent Report
     * 
     * @param message Message to log
     */
    protected void logPass(String message) {
        if (extentTest != null) {
            ExtentReportManager.logPass(extentTest, message);
        } else {
            logger.info("PASS: " + message);
        }
    }

    /**
     * Logs a failure message to the Extent Report
     * 
     * @param message Message to log
     */
    protected void logFail(String message) {
        if (extentTest != null) {
            ExtentReportManager.logFail(extentTest, message);
        } else {
            logger.error("FAIL: " + message);
        }
    }

    /**
     * Logs a failure message with screenshot to the Extent Report
     * 
     * @param message Message to log
     * @param screenshotPath Path to the screenshot file
     */
    protected void logFailWithScreenshot(String message, String screenshotPath) {
        if (extentTest != null) {
            ExtentReportManager.logFailWithScreenshot(extentTest, message, screenshotPath);
        } else {
            logger.error("FAIL: " + message + " [Screenshot: " + screenshotPath + "]");
        }
    }

    /**
     * Logs an info message to the Extent Report
     * 
     * @param message Message to log
     */
    protected void logInfo(String message) {
        if (extentTest != null) {
            ExtentReportManager.logInfo(extentTest, message);
        } else {
            logger.info(message);
        }
    }

    /**
     * Logs a warning message to the Extent Report
     * 
     * @param message Message to log
     */
    protected void logWarning(String message) {
        if (extentTest != null) {
            ExtentReportManager.logWarning(extentTest, message);
        } else {
            logger.warn(message);
        }
    }

    /**
     * Logs a skip message to the Extent Report
     * 
     * @param message Message to log
     */
    protected void logSkip(String message) {
        if (extentTest != null) {
            ExtentReportManager.logSkip(extentTest, message);
        } else {
            logger.info("SKIP: " + message);
        }
    }

    /**
     * Attaches a screenshot to the Extent Report
     * 
     * @param screenshotPath Path to the screenshot file
     */
    protected void attachScreenshot(String screenshotPath) {
        if (extentTest != null) {
            ExtentReportManager.attachScreenshot(extentTest, screenshotPath);
        }
    }

    /**
     * Takes a screenshot and logs it to the report
     * 
     * @param testName Name for the screenshot
     * @return Path to the screenshot
     */
    protected String captureAndLogScreenshot(String testName) {
        try {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver, testName);
            if (screenshotPath != null && extentTest != null) {
                ExtentReportManager.attachScreenshot(extentTest, screenshotPath);
            }
            return screenshotPath;
        } catch (Exception e) {
            logger.error("Failed to capture and log screenshot: " + testName, e);
            return null;
        }
    }

    /**
     * Flushes the Extent Reports to generate HTML report
     * Should be called once after all tests
     */
    protected static void tearDownExtentReports() {
        try {
            logger.info("=== Flushing Extent Reports ===");
            ExtentReportManager.flushReports();
            logger.info("Extent Reports flushed successfully. Report available at: " + ExtentReportManager.getReportsFolderPath());
        } catch (Exception e) {
            logger.error("Failed to flush Extent Reports", e);
        }
    }
}
