# Amazon Automation Framework - Project Index

## Framework Overview
Complete Selenium WebDriver automation testing framework following industry best practices and SDET standards.

**Location**: E:\QA\Automation Testing\Eclipse Workspace\amazon\
**Version**: 1.0.0
**Last Updated**: April 2026

---

## Project Structure Index

### 📁 Root Level Files
| File/Folder | Purpose | Status |
|-----------|---------|--------|
| pom.xml | Maven dependencies and build configuration | ✓ Complete |
| README.md | Project overview and introduction | ✓ Complete |
| FRAMEWORK_GUIDE.md | Comprehensive framework documentation | ✓ Complete |
| SETUP_AND_RUN_GUIDE.md | Installation and setup instructions | ✓ Complete |
| Jenkinsfile | CI/CD pipeline configuration | ✓ Complete |
| docker-compose.yml | Docker containerization setup | ✓ Complete |
| .gitignore | Git ignore rules | ✓ Complete |

### 📁 Configuration Files (config/)
| File | Purpose |
|------|---------|
| global.properties | Common configuration for all environments |
| qa.properties | QA environment specific settings |
| staging.properties | Staging environment specific settings |
| prod.properties | Production environment specific settings |

### 📁 Test Suite Files (testng-suites/)
| File | Purpose |
|------|---------|
| smoke.xml | Smoke test suite (critical tests) |
| regression.xml | Full regression test suite |
| sanity.xml | Sanity test suite (core features) |
| parallel.xml | Parallel execution configuration |

### 📁 Docker Configuration (docker/)
| File | Purpose |
|------|---------|
| Dockerfile | Docker image for containerized execution |
| docker-compose.yml | Multi-container orchestration |

### 📁 Scripts (scripts/)
| File | Purpose |
|------|---------|
| run-tests.bat | Windows test execution script |
| run-tests.sh | Linux/Mac test execution script |

---

## Source Code Structure

### Main Source Code (src/main/java/com/framework/)

#### 📦 base/ Package
- **BaseTest.java** - Abstract base class for all tests
  - WebDriver initialization
  - Setup/teardown methods
  - Browser configuration

- **BasePage.java** - Abstract base class for page objects
  - Common element interactions
  - Wait utilities
  - Element actions (click, type, etc.)

#### 📦 config/ Package
- **ConfigReader.java** - Configuration properties reader
  - Loads .properties files
  - Singleton pattern implementation
  - Getter methods for config values

#### 📦 constants/ Package
- **AppConstants.java** - Application-level constants
  - URLs, timeouts, paths
  - File directories
  - Configuration defaults

#### 📦 driver/ Package
- **DriverManager.java** - WebDriver ThreadLocal management
  - Thread-safe driver handling
  - Singleton pattern with ThreadLocal
  - Driver initialization/cleanup

#### 📦 enums/ Package
- **BrowserType.java** - Supported browser enumeration
  - CHROME, FIREFOX, EDGE, SAFARI
  
- **EnvironmentType.java** - Test environment enumeration
  - QA, STAGING, PROD

#### 📦 exceptions/ Package
- **CustomFrameworkException.java** - Custom exception handling
  - Framework-specific exceptions
  - Extends RuntimeException

#### 📦 factory/ Package
- **DriverFactory.java** - WebDriver creation factory
  - Factory design pattern
  - Browser-specific driver creation
  - Method overloading for flexibility

#### 📦 pages/ Package
- **HomePage.java** - Amazon home page object
  - Locators and page-specific methods
  - Search functionality
  - Cart interactions

- **SearchResultsPage.java** - Search results page object
  - Product listing methods
  - Filtering and sorting
  - Results verification

#### 📦 keywords/ Package
- **CommonKeywords.java** - Reusable keyword methods
  - Navigation, clicking, text entry
  - Element verification
  - Keyword-driven testing support

#### 📦 utils/ Package
- **WaitUtil.java** - Explicit wait utilities
  - Element presence/visibility/clickability waits
  - Page load wait
  - No Thread.sleep() usage

- **ScreenshotUtil.java** - Screenshot capture utility
  - Timestamped screenshots
  - Custom naming support
  - Failure screenshot automation

#### 📦 logging/ Package
- **LoggerUtil.java** - Centralized logging utility
  - Log levels (INFO, DEBUG, WARN, ERROR)
  - Console and file logging
  - Structured log messages

#### 📦 listeners/ Package
- **TestListener.java** - TestNG listener implementation
  - Test execution hooks
  - Failure handling
  - Screenshot on failure

- **ExtentReportListener.java** - ExtentReport integration
  - Report generation
  - Test status logging

#### 📦 annotations/ Package
- **Retry.java** - Retry annotation for failed tests
  - Configurable retry count
  - Custom reason specification

- **Smoke.java** - Smoke test annotation
  - Priority specification
  - Test description

#### 📦 data/ Package
- **TestDataProvider.java** - Test data provisioning
  - DataProvider methods for parameterized tests
  - Search, product, login, and price data

#### 📦 reports/ Package
- **ExtentReportManager.java** - Report management
  - Singleton pattern implementation
  - Report initialization/finalization
  - Test logging methods

#### 📦 api/ Package
- **APIClient.java** - REST API helper class
  - HTTP methods (GET, POST, PUT, DELETE)
  - Base URL management
  - Placeholder for RestAssured integration

#### 📦 performance/ Package
- **PerformanceUtil.java** - Performance testing utilities
  - Operation timing
  - Performance metrics logging
  - ThreadLocal timer management

#### 📦 security/ Package
- **SecurityUtil.java** - Security testing utilities
  - SSL validation
  - SQL injection detection
  - XSS vulnerability checking
  - Password strength validation

#### 📦 runner/ Package
- **TestRunner.java** - Main test execution entry point
  - Programmatic test execution
  - Suite selection
  - Test orchestration

---

## Test Source Code (src/test/java/com/tests/)

### 📦 ui/ Package
- **HomePageTest.java** - Home page functional tests
  - Test: Home page loading
  - Test: Search functionality
  - Test: Cart icon visibility

- **SearchTest.java** - Search functionality tests
  - Test: Search and results verification
  - Test: Multiple product searches
  - Test: Results count validation

### 📦 dataproviders/ Package
- **ParameterizedSearchTest.java** - Parameterized tests
  - Data-driven test execution
  - Multiple search scenarios
  - Price filtering tests

### 📦 api/ Package
- **APITest.java** - REST API test examples
  - GET, POST, PUT, DELETE tests
  - API endpoint testing
  - Response validation

### 📦 keyword/ Package
- **KeywordDrivenTest.java** - Keyword-driven test examples
  - Business-readable test steps
  - Reusable keyword methods
  - Business layer abstraction

---

## Test Resources (src/test/resources/)

### testdata/ Folder
- **testdata.properties** - Test data configuration
  - User credentials
  - Product names
  - Search terms
  - Price ranges

---

## Main Resources (src/main/resources/)

### Configuration
- **log4j.xml** - Log4j2 logging configuration
  - Console appender
  - File appender
  - Log level configuration

---

## Reports & Logs

### reports/ Folder
- **extent-report/** - HTML ExtentReport output
- **screenshots/** - Failure and manual screenshots

### logs/ Folder
- **automation.log** - Framework execution logs
- Various test execution logs

---

## Key Features Summary

### ✓ Core Features
- ✓ ThreadLocal WebDriver management for parallel execution
- ✓ Page Object Model (POM) implementation
- ✓ Explicit waits (no Thread.sleep)
- ✓ Comprehensive configuration management
- ✓ Custom exception handling
- ✓ Automatic screenshot capture on failure

### ✓ Testing Capabilities
- ✓ UI/Web testing with Selenium WebDriver
- ✓ API testing with RestAssured (ready)
- ✓ Data-driven/Parameterized testing
- ✓ Keyword-driven testing
- ✓ Cross-browser testing support
- ✓ Performance testing utilities

### ✓ Framework Utilities
- ✓ Centralized logging (Log4j2)
- ✓ Configuration management (Properties files)
- ✓ Wait utilities (Explicit waits)
- ✓ Assertion wrappers with enhanced logging
- ✓ Test data provisioning
- ✓ Performance metrics tracking

### ✓ Reporting & Monitoring
- ✓ TestNG built-in reporting
- ✓ ExtentReport integration (ready)
- ✓ Screenshot automation
- ✓ Execution logs
- ✓ Failure analysis

### ✓ CI/CD Integration
- ✓ Jenkins pipeline (Jenkinsfile)
- ✓ Docker containerization (Dockerfile)
- ✓ Git integration (.gitignore)
- ✓ Maven build automation

---

## Design Patterns Used

| Pattern | Where Used | Purpose |
|---------|-----------|---------|
| Singleton | DriverManager, ConfigReader, ExtentReportManager | Single instance management |
| Factory | DriverFactory | Object creation flexibility |
| Page Object Model | HomePage, SearchResultsPage, BasePage | Page abstraction |
| Template Method | BaseTest | Test setup/teardown |
| Builder | (Ready for future use) | Complex object creation |
| Decorator | WaitUtil, ScreenshotUtil | Enhanced functionality |
| Listener | TestListener, ExtentReportListener | Event handling |
| ThreadLocal | DriverManager | Thread-safe operations |

---

## How to Navigate the Project

### For New Tests
1. Start from: src/test/java/com/tests/ui/
2. Extend: BaseTest class
3. Create: Page object (extends BasePage)
4. Write: Test methods
5. Example: See HomePageTest.java

### For New Page Objects
1. Start from: src/main/java/com/framework/pages/
2. Extend: BasePage class
3. Define: Element locators (By objects)
4. Create: Page-specific methods
5. Example: See HomePage.java

### For Configuration Changes
1. Edit: config/global.properties
2. Or: config/{environment}.properties
3. Reference: ConfigReader.getProperty("key")
4. Example: ConfigReader.getProperty("browser")

### For Framework Enhancement
1. Utilities: src/main/java/com/framework/utils/
2. Base Classes: src/main/java/com/framework/base/
3. Factories: src/main/java/com/framework/factory/
4. Listeners: src/main/java/com/framework/listeners/

---

## Common Tasks

### Add New Test
```
1. Create class in src/test/java/com/tests/{category}/
2. Extend BaseTest
3. Create corresponding page object in src/main/java/com/framework/pages/
4. Write test methods with @Test annotation
5. Run: mvn test -Dtest=YourTestClass
```

### Add New Page Object
```
1. Create class in src/main/java/com/framework/pages/
2. Extend BasePage
3. Define element locators using By objects
4. Create page-specific methods
5. Use in tests: HomePage homePage = new HomePage(driver);
```

### Update Configuration
```
1. Edit: config/global.properties
2. Or create environment-specific: config/{env}.properties
3. Load: ConfigReader.loadProperties("config/{env}.properties")
4. Use: ConfigReader.getProperty("key")
```

### Run Specific Tests
```bash
# Single test class
mvn test -Dtest=HomePageTest

# Single test method
mvn test -Dtest=HomePageTest#testSearchFunctionality

# Test suite
mvn test -Dsuitexml=testng-suites/smoke.xml

# By group
mvn test -Dgroups=smoke
```

---

## Dependency Information

### Key Dependencies
- **Selenium WebDriver 4.43.0** - Browser automation
- **TestNG 7.12.0** - Testing framework
- **Log4j 2.23.1** - Logging
- **ExtentReports 5.1.1** - Test reporting
- **Jackson 2.16.1** - JSON processing
- **Apache POI 5.0.0** - Excel handling
- **REST Assured 5.4.0** - API testing
- **JavaFaker 1.0.2** - Test data generation

See pom.xml for complete dependency list with versions.

---

## Best Practices Implemented

1. ✓ Never use Thread.sleep() - Always use WebDriverWait
2. ✓ Meaningful variable and method names
3. ✓ Follow Java naming conventions
4. ✓ Detailed comments on every line
5. ✓ Proper OOP concepts (Inheritance, Encapsulation)
6. ✓ Use DriverFactory pattern for WebDriver
7. ✓ Use explicit waits with ExpectedConditions
8. ✓ Follow Page Object Model
9. ✓ Handle exceptions properly with try-catch
10. ✓ Use Collections and Streams appropriately

---

## Documentation Files

| File | Purpose |
|------|---------|
| README.md | Project overview |
| FRAMEWORK_GUIDE.md | Comprehensive framework documentation |
| SETUP_AND_RUN_GUIDE.md | Installation and setup instructions |
| PROJECT_INDEX.md | This file - Project structure overview |
| CompleteAutomationFrameworkStructure.md | Reference architecture |

---

## Next Steps

1. ✓ Read SETUP_AND_RUN_GUIDE.md for installation
2. ✓ Read FRAMEWORK_GUIDE.md for detailed documentation
3. ✓ Review example tests in src/test/java
4. ✓ Examine page objects in src/main/java/com/framework/pages
5. ✓ Run smoke tests: mvn test -Dsuitexml=testng-suites/smoke.xml
6. ✓ Create your first test class
7. ✓ Setup CI/CD pipeline

---

**Framework Created**: April 2026  
**Status**: Production Ready  
**Support**: QA Team
