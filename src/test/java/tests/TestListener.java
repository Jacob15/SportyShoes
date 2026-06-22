package tests;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pages.BaseDriver;
import pages.ScreenshotUtility;

import java.util.Optional;

/**
 * JUnit 5 Extension for handling test lifecycle events
 * Captures screenshots on test failures and logs test execution
 */
public class TestListener implements TestWatcher {
    
    private static final Logger logger = LogManager.getLogger(TestListener.class);
    
    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        logger.warn("Test DISABLED: " + context.getDisplayName() + " - Reason: " + reason.orElse("No reason provided"));
    }
    
    @Override
    public void testSuccessful(ExtensionContext context) {
        logger.info("✓ Test PASSED: " + context.getDisplayName());
    }
    
    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        logger.warn("Test ABORTED: " + context.getDisplayName());
        logger.warn("Abort cause: " + cause.getMessage(), cause);
        captureScreenshotOnFailure(context);
    }
    
    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        logger.error("✗ Test FAILED: " + context.getDisplayName());
        logger.error("Failure cause: " + cause.getMessage(), cause);
        
        // Capture screenshot on failure
        captureScreenshotOnFailure(context);
    }
    
    /**
     * Captures a screenshot when a test fails or is aborted
     * 
     * @param context ExtensionContext of the test
     */
    private void captureScreenshotOnFailure(ExtensionContext context) {
        try {
            if (BaseDriver.driver != null) {
                String testMethodName = context.getDisplayName()
                    .replaceAll("[^a-zA-Z0-9_]", "_")
                    .substring(0, Math.min(50, context.getDisplayName().length()));
                
                String screenshotPath = ScreenshotUtility.captureScreenshot(BaseDriver.driver, testMethodName);
                
                if (screenshotPath != null) {
                    logger.info("Screenshot captured at: " + screenshotPath);
                } else {
                    logger.warn("Failed to capture screenshot for: " + context.getDisplayName());
                }
            } else {
                logger.warn("WebDriver is null, cannot capture screenshot for: " + context.getDisplayName());
            }
        } catch (Exception e) {
            logger.error("Error capturing screenshot for failed test: " + context.getDisplayName(), e);
        }
    }
}
