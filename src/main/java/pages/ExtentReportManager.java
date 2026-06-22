package pages;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Manager class for handling Extent Reports and HTML reporting
 */
public class ExtentReportManager {
    
    private static final Logger logger = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extentReports;
    private static final String REPORTS_FOLDER = "test-output/reports/";
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    
    /**
     * Initializes the Extent Reports instance
     * Should be called once before test execution
     */
    public static void initializeReports() {
        try {
            createReportsFolder();
            
            String reportPath = REPORTS_FOLDER + "ExtentReport_" + LocalDateTime.now().format(dateFormatter) + ".html";
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("Sporty Shoes QA - Test Automation Report");
            sparkReporter.config().setReportName("Test Execution Report");
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            
            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            
            // Add system information
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            extentReports.setSystemInfo("Environment", "QA");
            extentReports.setSystemInfo("Execution Date", LocalDateTime.now().toString());
            
            logger.info("Extent Reports initialized successfully at: " + reportPath);
            
        } catch (Exception e) {
            logger.error("Failed to initialize Extent Reports", e);
        }
    }
    
    /**
     * Gets the ExtentTest instance for the current test
     * 
     * @param testName Name of the test
     * @param description Description of the test
     * @return ExtentTest instance
     */
    public static ExtentTest createTest(String testName, String description) {
        if (extentReports == null) {
            initializeReports();
        }
        logger.info("Creating test entry in report: " + testName);
        return extentReports.createTest(testName, description);
    }
    
    /**
     * Logs a passed step with message
     * 
     * @param test ExtentTest instance
     * @param message Message to log
     */
    public static void logPass(ExtentTest test, String message) {
        test.log(Status.PASS, message);
        logger.info("PASS: " + message);
    }
    
    /**
     * Logs a failed step with message
     * 
     * @param test ExtentTest instance
     * @param message Message to log
     */
    public static void logFail(ExtentTest test, String message) {
        test.log(Status.FAIL, message);
        logger.error("FAIL: " + message);
    }
    
    /**
     * Logs a failed step with message and screenshot
     * 
     * @param test ExtentTest instance
     * @param message Message to log
     * @param screenshotPath Path to the screenshot file
     */
    public static void logFailWithScreenshot(ExtentTest test, String message, String screenshotPath) {
        test.log(Status.FAIL, message);
        if (screenshotPath != null && !screenshotPath.isEmpty()) {
            try {
                test.addScreenCaptureFromPath(screenshotPath);
                logger.info("Screenshot attached to failed test: " + screenshotPath);
            } catch (Exception e) {
                logger.error("Failed to attach screenshot to report: " + screenshotPath, e);
            }
        }
        logger.error("FAIL: " + message + " [Screenshot: " + screenshotPath + "]");
    }
    
    /**
     * Logs an informational step
     * 
     * @param test ExtentTest instance
     * @param message Message to log
     */
    public static void logInfo(ExtentTest test, String message) {
        test.log(Status.INFO, message);
        logger.info(message);
    }
    
    /**
     * Logs a warning step
     * 
     * @param test ExtentTest instance
     * @param message Message to log
     */
    public static void logWarning(ExtentTest test, String message) {
        test.log(Status.WARNING, message);
        logger.warn(message);
    }
    
    /**
     * Logs a skipped step
     * 
     * @param test ExtentTest instance
     * @param message Message to log
     */
    public static void logSkip(ExtentTest test, String message) {
        test.log(Status.SKIP, message);
        logger.info("SKIP: " + message);
    }
    
    /**
     * Attaches a screenshot to the test report
     * 
     * @param test ExtentTest instance
     * @param screenshotPath Path to the screenshot file
     */
    public static void attachScreenshot(ExtentTest test, String screenshotPath) {
        try {
            test.addScreenCaptureFromPath(screenshotPath);
            logger.info("Screenshot attached to report: " + screenshotPath);
        } catch (Exception e) {
            logger.error("Failed to attach screenshot: " + screenshotPath, e);
        }
    }
    
    /**
     * Flushes the reports to generate the final HTML report
     * Should be called once after all tests are completed
     */
    public static void flushReports() {
        try {
            if (extentReports != null) {
                extentReports.flush();
                logger.info("Extent Reports flushed successfully");
            }
        } catch (Exception e) {
            logger.error("Failed to flush Extent Reports", e);
        }
    }
    
    /**
     * Creates the reports folder if it doesn't exist
     */
    private static void createReportsFolder() {
        try {
            File folder = new File(REPORTS_FOLDER);
            if (!folder.exists()) {
                boolean created = folder.mkdirs();
                if (created) {
                    logger.debug("Reports folder created at: " + REPORTS_FOLDER);
                }
            }
        } catch (Exception e) {
            logger.error("Failed to create reports folder", e);
        }
    }
    
    /**
     * Gets the Extent Reports instance
     * 
     * @return ExtentReports instance
     */
    public static ExtentReports getExtentReports() {
        if (extentReports == null) {
            initializeReports();
        }
        return extentReports;
    }
    
    /**
     * Gets the reports folder path
     * 
     * @return Reports folder path
     */
    public static String getReportsFolderPath() {
        return REPORTS_FOLDER;
    }
}
