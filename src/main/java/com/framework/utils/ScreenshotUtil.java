package com.framework.utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import com.framework.constants.AppConstants;
import com.framework.driver.DriverManager;
import com.framework.exceptions.CustomFrameworkException;

/**
 * ScreenshotUtil Class - Utility class for taking and managing screenshots
 * This class provides methods to capture screenshots on test failure or manually
 * 
 * Design Pattern: Utility class
 * Screenshots are useful for debugging test failures and creating reports
 */
public class ScreenshotUtil {
    
    /**
     * Private constructor - Prevents instantiation of this utility class
     */
    private ScreenshotUtil() {
        // This constructor is intentionally empty
        // It prevents instantiation of utility class
    }
    
    /**
     * Take screenshot and save it with timestamp
     * This method captures current screen and saves to reports/screenshots directory
     * 
     * @return File path of the saved screenshot
     */
    public static String takeScreenshot() {
        // Get current WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Create directory if it doesn't exist
        File screenshotDir = new File(AppConstants.SCREENSHOT_DIR);
        if (!screenshotDir.exists()) {
            // Create all necessary parent directories
            screenshotDir.mkdirs();
            System.out.println("[INFO] Screenshot directory created: " + AppConstants.SCREENSHOT_DIR);
        }
        
        try {
            // Cast WebDriver to TakesScreenshot interface
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            
            // Get screenshot as byte array
            byte[] screenshotBytes = screenshot.getScreenshotAs(OutputType.BYTES);
            
            // Generate timestamp for screenshot file name
            String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss"));
            
            // Create screenshot file path with timestamp
            String screenshotPath = AppConstants.SCREENSHOT_DIR + "/screenshot_" + timestamp + ".png";
            
            // Create File object for the screenshot path
            File screenshotFile = new File(screenshotPath);
            
            // Copy screenshot bytes to file
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), screenshotFile);
            
            System.out.println("[INFO] Screenshot captured successfully: " + screenshotPath);
            
            // Return screenshot file path
            return screenshotPath;
            
        } catch (Exception e) {
            // Log error and throw custom exception
            throw new CustomFrameworkException("Failed to take screenshot: " + e.getMessage(), e);
        }
    }
    
    /**
     * Take screenshot with custom name
     * This method captures screen and saves with provided name
     * 
     * @param screenshotName - Name for the screenshot file
     * @return File path of the saved screenshot
     */
    public static String takeScreenshot(String screenshotName) {
        // Get current WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Create directory if it doesn't exist
        File screenshotDir = new File(AppConstants.SCREENSHOT_DIR);
        if (!screenshotDir.exists()) {
            // Create all necessary parent directories
            screenshotDir.mkdirs();
        }
        
        try {
            // Cast WebDriver to TakesScreenshot interface
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            
            // Create screenshot file path with provided name
            String screenshotPath = AppConstants.SCREENSHOT_DIR + "/" + screenshotName + ".png";
            
            // Create File object for the screenshot path
            File screenshotFile = new File(screenshotPath);
            
            // Copy screenshot to file
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), screenshotFile);
            
            System.out.println("[INFO] Screenshot captured: " + screenshotPath);
            
            // Return screenshot file path
            return screenshotPath;
            
        } catch (Exception e) {
            // Log error and throw custom exception
            throw new CustomFrameworkException("Failed to take screenshot: " + e.getMessage(), e);
        }
    }
}
