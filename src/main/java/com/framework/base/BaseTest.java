package com.framework.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import com.framework.config.ConfigReader;
import com.framework.constants.AppConstants;
import com.framework.driver.DriverManager;
import com.framework.factory.DriverFactory;
import com.framework.utils.WaitUtil;

/**
 * BaseTest Class - Base class for all test classes
 * This class handles WebDriver initialization and cleanup using @BeforeMethod and @AfterMethod
 * All test classes should extend this class to inherit setup and teardown functionality
 * 
 * Design Pattern: Template Method Pattern
 * Best Practice: Use @BeforeMethod/@AfterMethod for browser setup/teardown per test
 */
public class BaseTest {
    
    /**
     * Protect WebDriver instance at class level
     * WebDriver is protected so derived test classes can access it
     */
    protected WebDriver driver;
    
    /**
     * Setup method - Executes before each test method
     * This method initializes WebDriver, sets timeouts, and navigates to base URL
     * 
     * Annotated with @BeforeMethod to run before each test method
     */
    @BeforeMethod
    public void setUp() {
        // Display test setup information
        System.out.println("[INFO] ============================================");
        System.out.println("[INFO] Setting up WebDriver for test execution");
        System.out.println("[INFO] ============================================");
        
        // Create WebDriver instance using DriverFactory
        driver = DriverFactory.createDriver();
        
        // Store driver in DriverManager (ThreadLocal) for thread-safe access
        DriverManager.setDriver(driver);
        
        // Set implicit wait from configuration
        WaitUtil.setImplicitWait(AppConstants.IMPLICIT_WAIT);
        System.out.println("[INFO] Implicit wait set to: " + AppConstants.IMPLICIT_WAIT + " seconds");
        
        // Set page load timeout
        driver.manage().timeouts().pageLoadTimeout(
            java.time.Duration.ofSeconds(AppConstants.PAGE_LOAD_TIMEOUT)
        );
        System.out.println("[INFO] Page load timeout set to: " + AppConstants.PAGE_LOAD_TIMEOUT + " seconds");
        
        // Maximize browser window for better visibility
        driver.manage().window().maximize();
        System.out.println("[INFO] Browser window maximized");
        
        // Get base URL from configuration
        String baseUrl = ConfigReader.getProperty("base_url", AppConstants.BASE_URL);
        
        // Navigate to base URL
        driver.navigate().to(baseUrl);
        System.out.println("[INFO] Navigated to base URL: " + baseUrl);
        
        // Wait for page to load
        WaitUtil.waitForPageLoad(AppConstants.PAGE_LOAD_TIMEOUT);
        System.out.println("[INFO] Page loaded successfully");
    }
    
    /**
     * Teardown method - Executes after each test method
     * This method closes WebDriver and cleans up resources
     * 
     * Annotated with @AfterMethod to run after each test method
     */
    @AfterMethod
    public void tearDown() {
        // Display test teardown information
        System.out.println("[INFO] ============================================");
        System.out.println("[INFO] Tearing down WebDriver");
        System.out.println("[INFO] ============================================");
        
        // Remove driver from DriverManager and close browser
        DriverManager.removeDriver();
        
        System.out.println("[INFO] WebDriver closed and cleaned up successfully");
    }
}
