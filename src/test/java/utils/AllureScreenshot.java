package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for taking screenshots and attaching to Allure reports
 */
public class AllureScreenshot {

    /**
     * Take screenshot and attach to Allure report
     */
    public static void takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(screenshotName, "image/png", new ByteArrayInputStream(screenshot), "png");
            AllureLogger.info("Screenshot captured: " + screenshotName);
        } catch (Exception e) {
            AllureLogger.error("Failed to capture screenshot: " + e.getMessage());
        }
    }

    /**
     * Take screenshot on test failure with timestamp
     */
    public static void takeFailureScreenshot(WebDriver driver) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String screenshotName = "Failure_Screenshot_" + timestamp;
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(screenshotName, "image/png", new ByteArrayInputStream(screenshot), "png");
            AllureLogger.error("Failure screenshot captured: " + screenshotName);
        } catch (Exception e) {
            AllureLogger.error("Failed to capture failure screenshot: " + e.getMessage());
        }
    }

    /**
     * Save screenshot to file system
     */
    public static File takeScreenshotAsFile(WebDriver driver, String screenshotName) {
        try {
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            AllureLogger.info("Screenshot saved to file: " + screenshotFile.getAbsolutePath());
            return screenshotFile;
        } catch (Exception e) {
            AllureLogger.error("Failed to save screenshot to file: " + e.getMessage());
            return null;
        }
    }
}

