# Amazon Automation Testing Framework

## Project Overview
This is a comprehensive Selenium WebDriver automation testing framework built with Java, Maven, and TestNG. It follows industry best practices and design patterns for maintainability and scalability.

## Tech Stack
- **Language**: Java 25
- **Testing Framework**: TestNG
- **Browser Automation**: Selenium WebDriver 4.43.0
- **Build Tool**: Maven
- **IDE**: Eclipse
- **Reporting**: TestNG Reports (ExtentReport ready)
- **Logging**: Log4j2

## Framework Architecture

### 1. Configuration Management
```
config/
├── global.properties      # Common settings for all environments
├── qa.properties         # QA environment specific settings
├── staging.properties    # Staging environment specific settings
└── prod.properties       # Production environment specific settings
```

### 2. Test Suite Organization
```
testng-suites/
├── smoke.xml             # Smoke tests for quick validation
├── regression.xml        # Full regression test suite
├── sanity.xml           # Sanity tests for core features
└── parallel.xml         # Parallel execution configuration
```

### 3. Framework Components

#### Base Classes
- **BaseTest**: Abstract class for test setup/teardown
- **BasePage**: Abstract class for page object methods

#### Core Utilities
- **ConfigReader**: Reads configuration from .properties files
- **DriverManager**: ThreadLocal WebDriver management for parallel execution
- **DriverFactory**: Factory pattern for browser driver creation
- **WaitUtil**: Explicit wait methods (no Thread.sleep)
- **ScreenshotUtil**: Screenshot capture functionality

#### Page Objects
- **HomePage**: Amazon home page interactions
- **SearchResultsPage**: Search results page interactions

#### Listeners
- **TestListener**: Captures screenshots on failure
- **ExtentReportListener**: Integration ready for ExtentReport

## Project Structure

```
amazon/
├── config/                           # Configuration files
│   ├── global.properties
│   ├── qa.properties
│   ├── staging.properties
│   └── prod.properties
│
├── testng-suites/                   # TestNG XML suite files
│   ├── smoke.xml
│   ├── regression.xml
│   ├── sanity.xml
│   └── parallel.xml
│
├── scripts/                         # Execution scripts
│   ├── run-tests.bat
│   └── run-tests.sh
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/framework/
│   │   │       ├── base/           # BaseTest, BasePage
│   │   │       ├── config/         # ConfigReader
│   │   │       ├── constants/      # AppConstants
│   │   │       ├── driver/         # DriverManager
│   │   │       ├── enums/          # BrowserType, EnvironmentType
│   │   │       ├── exceptions/     # CustomFrameworkException
│   │   │       ├── factory/        # DriverFactory
│   │   │       ├── keywords/       # CommonKeywords
│   │   │       ├── listeners/      # TestListener, ExtentReportListener
│   │   │       ├── pages/          # HomePage, SearchResultsPage
│   │   │       └── utils/          # WaitUtil, ScreenshotUtil
│   │   │
│   │   └── resources/
│   │       └── log4j.xml           # Logging configuration
│   │
│   └── test/
│       ├── java/
│       │   └── com/tests/ui/
│       │       ├── HomePageTest.java
│       │       └── SearchTest.java
│       │
│       └── resources/
│           └── testdata/
│               └── testdata.properties
│
├── reports/                         # Generated test reports
│   ├── extent-report/
│   └── screenshots/
│
├── logs/                            # Test execution logs
├── pom.xml                          # Maven dependencies
└── README.md                        # This file
```

## How to Use

### 1. Setup & Configuration

#### Edit Configuration File (config/global.properties)
```properties
browser=chrome
base_url=https://www.amazon.com
implicit_wait=10
explicit_wait=15
page_load_timeout=30
```

#### Load Environment-specific Config
```java
// Automatically loads config/global.properties
// You can override with: ConfigReader.loadProperties("config/qa.properties");
```

### 2. Write a Test

```java
public class MyTest extends BaseTest {
    
    @Test(groups = {"smoke"})
    public void myTest() {
        // Create page object
        HomePage homePage = new HomePage(driver);
        
        // Use page methods
        homePage.searchProduct("Laptop");
        
        // Assert
        Assert.assertTrue(homePage.isHomePageLoaded());
    }
}
```

### 3. Write a Page Object

```java
public class MyPage extends BasePage {
    
    private By searchInputLocator = By.id("search");
    
    public MyPage(WebDriver driver) {
        super(driver);
    }
    
    public void search(String term) {
        WebElement searchInput = driver.findElement(searchInputLocator);
        sendText(searchInput, term);
    }
}
```

### 4. Execute Tests

#### Using Command Line (Maven)
```bash
# Run all tests
mvn clean test

# Run specific test class
mvn clean test -Dtest=HomePageTest

# Run specific test method
mvn clean test -Dtest=HomePageTest#verifyHomePageLoads

# Run by TestNG suite
mvn clean test -Dsuitexml=testng-suites/smoke.xml
```

#### Using Windows Script
```bash
cd amazon/scripts
run-tests.bat
```

#### Using Linux/Mac Script
```bash
cd amazon/scripts
chmod +x run-tests.sh
./run-tests.sh
```

## Key Features

### 1. ThreadLocal WebDriver Management
```java
// Automatic thread-safe driver management
DriverManager.setDriver(driver);
WebDriver driver = DriverManager.getDriver();
DriverManager.removeDriver();
```

### 2. Explicit Waits (No Thread.sleep())
```java
// Use WaitUtil for all waits
WaitUtil.waitForElementClickable(element, 10);
WaitUtil.waitForElementVisibility(element, 15);
WaitUtil.waitForPageLoad(30);
```

### 3. Screenshot on Failure
```java
// Automatic screenshot capture
String path = ScreenshotUtil.takeScreenshot();
```

### 4. Logging
All actions are logged to console and file:
```
[INFO] WebDriver initialized for thread: 1
[INFO] Clicked on element
[PASS] ✓ Test Passed: searchProduct
```

### 5. Page Object Model
```java
HomePage homePage = new HomePage(driver);
homePage.searchProduct("laptop");
Assert.assertTrue(homePage.isHomePageLoaded());
```

## Maven Dependencies

```xml
<!-- Selenium WebDriver -->
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.43.0</version>
</dependency>

<!-- TestNG -->
<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.12.0</version>
    <scope>test</scope>
</dependency>
```

## Best Practices Implemented

1. ✅ Never use Thread.sleep() - Always use WebDriverWait
2. ✅ Meaningful variable and method names
3. ✅ Follow Java naming conventions
4. ✅ Detailed comments on every line
5. ✅ Proper OOP concepts (Inheritance, Encapsulation, Polymorphism)
6. ✅ Use Collections and Streams where appropriate
7. ✅ Handle exceptions properly with try-catch
8. ✅ Use DriverFactory pattern for WebDriver creation
9. ✅ Use explicit waits with ExpectedConditions
10. ✅ Follow Page Object Model for page interactions

## Code Quality Standards

### Comments
- Simple English comments on every line
- Method-level comments explaining purpose
- Hinglish explanations for complex logic

### Naming Conventions
- Classes: PascalCase (HomePage, BaseTest)
- Methods: camelCase (clickElement, waitForElement)
- Constants: UPPER_CASE (IMPLICIT_WAIT, BASE_URL)
- Variables: camelCase (searchInput, isLoaded)

### Exception Handling
```java
try {
    // operation
} catch (Exception e) {
    throw new CustomFrameworkException("Error message", e);
}
```

## Running Tests in Eclipse

### Method 1: Direct Execution
1. Right-click on test class → Run As → TestNG Test

### Method 2: Using Test Suite
1. Right-click on testng-suites/smoke.xml → Run As → TestNG Suite

### Method 3: Using TestNG Console
1. Window → Show View → TestNG
2. Select tests and run

## Parallel Execution

Tests can run in parallel using TestNG configuration:
```xml
<suite parallel="methods" thread-count="4">
    <!-- parallel execution configuration -->
</suite>
```

## Troubleshooting

### WebDriver Issues
- Ensure ChromeDriver/GeckoDriver is in PATH
- Update WebDriver to latest version
- Check browser is installed

### Test Failures
- Check logs in `logs/` directory
- View screenshots in `reports/screenshots/`
- Verify locators on website

### Configuration Issues
- Check config/global.properties syntax
- Verify all required properties are set
- Check environment-specific property files

## Future Enhancements

- [ ] ExtentReport Integration
- [ ] Database connectivity helpers
- [ ] API testing utilities
- [ ] Performance testing utilities
- [ ] Visual regression testing
- [ ] CI/CD Pipeline (Jenkins/GitHub Actions)
- [ ] Docker support
- [ ] Selenium Grid configuration
- [ ] Cross-browser testing
- [ ] Mobile testing with Appium

## Contact & Support

For questions or issues, refer to the framework documentation or consult with your QA Lead.

---

**Last Updated**: April 2026  
**Framework Version**: 1.0  
**Author**: QA Team
