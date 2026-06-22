package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for capturing screenshots during test execution
 */
public class ScreenshotUtility {
    
    private static final Logger logger = LogManager.getLogger(ScreenshotUtility.class);
    private static final String SCREENSHOTS_FOLDER = "test-output/screenshots/";
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");
    
    /**
     * Takes a screenshot and saves it to the screenshots folder
     * 
     * @param driver WebDriver instance
     * @param testName Name of the test for naming the screenshot
     * @return Path to the saved screenshot file
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            // Create screenshots folder if it doesn't exist
            createScreenshotsFolder();
            
            // Generate timestamp for unique filename
            String timestamp = LocalDateTime.now().format(dateFormatter);
            String screenshotName = testName + "_" + timestamp + ".png";
            
            // Take screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String destPath = SCREENSHOTS_FOLDER + screenshotName;
            
            // Copy file to destination
            Files.copy(srcFile.toPath(), Paths.get(destPath));
            
            logger.info("Screenshot captured: " + destPath);
            return destPath;
            
        } catch (IOException e) {
            logger.error("Failed to capture screenshot for test: " + testName, e);
            return null;
        } catch (Exception e) {
            logger.error("Unexpected error while capturing screenshot: " + testName, e);
            return null;
        }
    }
    
    /**
     * Takes a screenshot with default naming
     * 
     * @param driver WebDriver instance
     * @return Path to the saved screenshot file
     */
    public static String captureScreenshot(WebDriver driver) {
        return captureScreenshot(driver, "Screenshot");
    }
    
    /**
     * Creates the screenshots folder if it doesn't exist
     */
    private static void createScreenshotsFolder() {
        try {
            File folder = new File(SCREENSHOTS_FOLDER);
            if (!folder.exists()) {
                boolean created = folder.mkdirs();
                if (created) {
                    logger.debug("Screenshots folder created at: " + SCREENSHOTS_FOLDER);
                }
            }
        } catch (Exception e) {
            logger.error("Failed to create screenshots folder", e);
        }
    }
    
    /**
     * Gets the screenshots folder path
     * 
     * @return Screenshots folder path
     */
    public static String getScreenshotsFolderPath() {
        return SCREENSHOTS_FOLDER;
    }
}
