package com.framework.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import com.framework.config.ConfigReader;
import com.framework.enums.BrowserType;
import com.framework.exceptions.CustomFrameworkException;

/**
 * DriverFactory Class - Factory pattern for creating WebDriver instances
 * This class handles instantiation of different browser drivers based on configuration
 * 
 * Design Pattern: Factory Pattern
 * Usage: WebDriver driver = DriverFactory.createDriver(BrowserType.CHROME);
 */
public class DriverFactory {
    
    /**
     * Private constructor - Prevents instantiation of this factory class
     */
    private DriverFactory() {
        // This constructor is intentionally empty
        // It prevents instantiation of factory class
    }
    
    /**
     * Create WebDriver instance based on browser type
     * This method instantiates and returns appropriate WebDriver based on BrowserType parameter
     * 
     * @param browserType - The browser type to create driver for (CHROME, FIREFOX, EDGE, SAFARI)
     * @return WebDriver instance for specified browser
     * @throws CustomFrameworkException - If unsupported browser type is provided
     */
    public static WebDriver createDriver(BrowserType browserType) {
        // Declare WebDriver variable
        WebDriver driver = null;
        
        // Check browser type and create appropriate driver
        switch (browserType) {
            // Case for Chrome browser
            case CHROME:
                // Create ChromeDriver instance
                driver = new ChromeDriver();
                System.out.println("[INFO] Chrome browser launched successfully");
                break;
                
            // Case for Firefox browser
            case FIREFOX:
                // Create FirefoxDriver instance
                driver = new FirefoxDriver();
                System.out.println("[INFO] Firefox browser launched successfully");
                break;
                
            // Case for Microsoft Edge browser
            case EDGE:
                // Create EdgeDriver instance
                driver = new EdgeDriver();
                System.out.println("[INFO] Edge browser launched successfully");
                break;
                
            // Case for Safari browser (macOS only)
            case SAFARI:
                // Create SafariDriver instance
                driver = new SafariDriver();
                System.out.println("[INFO] Safari browser launched successfully");
                break;
                
            // Default case for unsupported browser
            default:
                // Throw exception for unsupported browser type
                throw new CustomFrameworkException(
                    "Unsupported browser type: " + browserType
                );
        }
        
        // Return the created driver instance
        return driver;
    }
    
    /**
     * Create WebDriver instance based on browser name from configuration
     * This method reads browser name from config and creates appropriate driver
     * 
     * @return WebDriver instance for browser specified in config
     */
    public static WebDriver createDriver() {
        // Get browser name from configuration properties
        String browserName = ConfigReader.getProperty("browser", "chrome");
        
        // Convert browser name to uppercase for case-insensitive comparison
        BrowserType browserType = BrowserType.valueOf(browserName.toUpperCase());
        
        // Create and return driver using the determined browser type
        return createDriver(browserType);
    }
}
