# Amazon Automation Framework - Setup & Installation Guide

## Prerequisites

### System Requirements
- **OS**: Windows 10/11, macOS 10.15+, or Linux
- **RAM**: Minimum 4GB (8GB recommended)
- **Disk Space**: Minimum 2GB free space

### Required Software
1. **Java JDK 17+**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Set JAVA_HOME environment variable
   - Verify: `java -version`

2. **Maven 3.8+**
   - Download from: https://maven.apache.org/download.cgi
   - Set MAVEN_HOME environment variable
   - Verify: `mvn -version`

3. **Git**
   - Download from: https://git-scm.com/
   - Verify: `git --version`

4. **Eclipse IDE (Optional but Recommended)**
   - Download from: https://www.eclipse.org/downloads/
   - Version: 2023-12 or later
   - Install TestNG Plugin: Help → Eclipse Marketplace → Search "TestNG"

---

## Installation Steps

### Step 1: Clone or Download Project
```bash
# Clone the repository
git clone https://github.com/your-repo/amazon-automation.git

# Navigate to project directory
cd amazon-automation
```

### Step 2: Install Dependencies
```bash
# Install all Maven dependencies
mvn clean install

# This will download:
# - Selenium WebDriver
# - TestNG
# - Log4j
# - All other required libraries
```

### Step 3: Configure Project Properties
```bash
# Edit configuration file
# Windows: config\global.properties
# Linux/Mac: config/global.properties

# Set these properties:
browser=chrome
base_url=https://www.amazon.com
implicit_wait=10
explicit_wait=15
```

### Step 4: Setup WebDriver Executables
```bash
# ChromeDriver is auto-managed by Selenium 4
# No manual driver setup required!
# 
# If you need Firefox:
# 1. Download GeckoDriver from: https://github.com/mozilla/geckodriver/releases
# 2. Place in PATH or project root
# 3. Update browser property in config/global.properties
```

### Step 5: Import in Eclipse (Optional)
```
1. Open Eclipse
2. File → Import → Existing Maven Projects
3. Browse to project folder
4. Click Finish
5. Wait for Maven to update project
```

---

## Verification & Testing

### Verify Installation
```bash
# Run a single test class
mvn clean test -Dtest=HomePageTest

# Expected output: Tests run: X, Failures: 0, Errors: 0
```

### Run Test Suites
```bash
# Run smoke tests
mvn clean test -Dsuitexml=testng-suites/smoke.xml

# Run regression tests
mvn clean test -Dsuitexml=testng-suites/regression.xml

# Run all tests
mvn clean test
```

### Run from Eclipse
```
1. Right-click on test class
2. Run As → TestNG Test
3. View results in TestNG console
```

---

## Project Structure Overview

```
amazon/
├── config/                 # Configuration files
│   ├── global.properties   # Common settings
│   ├── qa.properties      # QA environment
│   ├── staging.properties # Staging environment
│   └── prod.properties    # Production environment
│
├── testng-suites/         # Test suite files
│   ├── smoke.xml
│   ├── regression.xml
│   ├── sanity.xml
│   └── parallel.xml
│
├── src/main/java/
│   └── com/framework/
│       ├── base/          # BaseTest, BasePage
│       ├── driver/        # DriverManager
│       ├── factory/       # DriverFactory
│       ├── pages/         # Page Objects
│       ├── utils/         # Utilities
│       ├── config/        # ConfigReader
│       └── ...
│
├── src/test/java/
│   └── com/tests/
│       ├── ui/           # UI Tests
│       ├── api/          # API Tests
│       ├── keyword/      # Keyword Tests
│       └── dataproviders/# Parameterized Tests
│
├── reports/              # Test Reports
│   └── screenshots/     # Failure Screenshots
│
├── logs/                # Log Files
├── pom.xml             # Maven Dependencies
└── README.md           # Documentation
```

---

## Configuration Guide

### global.properties Settings

```properties
# Browser Type (chrome, firefox, edge, safari)
browser=chrome

# Base Application URL
base_url=https://www.amazon.com

# Timeouts (in seconds)
implicit_wait=10
explicit_wait=15
page_load_timeout=30

# Headless Mode (true/false)
headless=false

# Screenshot Configuration
take_screenshot_on_failure=true

# Logging Level (INFO, DEBUG, WARN, ERROR)
log_level=INFO
```

### Environment-Specific Configuration

**qa.properties** (QA Environment)
```properties
base_url=https://qa.amazon.com
environment=QA
browser=chrome
headless=false
```

**staging.properties** (Staging Environment)
```properties
base_url=https://staging.amazon.com
environment=STAGING
browser=chrome
headless=false
```

**prod.properties** (Production Environment)
```properties
base_url=https://www.amazon.com
environment=PROD
browser=chrome
headless=true
```

### Loading Environment-Specific Configuration

```java
// In your test setup:
ConfigReader.loadProperties("config/qa.properties");
```

---

## Common Commands

### Maven Commands
```bash
# Clean and build
mvn clean build

# Run specific test class
mvn test -Dtest=HomePageTest

# Run specific test method
mvn test -Dtest=HomePageTest#testSearchFunctionality

# Run with specific suite
mvn test -Dsuitexml=testng-suites/smoke.xml

# Skip tests during build
mvn clean install -DskipTests

# Run tests with specific groups
mvn test -Dgroups=smoke

# Run tests in parallel
mvn test -Dgroups=regression -DthreadCount=4
```

### Eclipse Commands
```
Right-click on:
- Test Class → Run As → TestNG Test
- Test Method → Run As → TestNG Test
- testng.xml → Run As → TestNG Suite
- Project → Maven → Update Project (Alt+F5)
```

---

## Troubleshooting

### Issue: Java Version Mismatch
```
Solution:
1. Check Java version: java -version
2. Ensure JDK 17+ is installed
3. Update JAVA_HOME environment variable
4. Restart IDE/Terminal
```

### Issue: Maven Dependencies Not Downloaded
```
Solution:
1. Run: mvn clean install
2. Delete .m2 folder: rm -rf ~/.m2/repository
3. Re-run: mvn clean install
4. Check internet connection
```

### Issue: WebDriver Not Found
```
Solution:
1. Selenium 4+ auto-manages drivers
2. Ensure browser is installed (Chrome, Firefox, etc.)
3. Check browser compatibility with driver
4. Update WebDriver in pom.xml
```

### Issue: Tests Failing with Timeout
```
Solution:
1. Increase timeouts in config/global.properties
2. Check network/internet speed
3. Verify website is accessible
4. Check for dynamic elements needing explicit waits
```

### Issue: Screenshot Not Saving
```
Solution:
1. Create reports/screenshots directory manually
2. Check directory permissions
3. Verify path in AppConstants.SCREENSHOT_DIR
4. Check disk space availability
```

---

## IDE Setup (Eclipse)

### Install TestNG Plugin
```
1. Help → Eclipse Marketplace
2. Search: "TestNG"
3. Install "TestNG for Eclipse"
4. Restart Eclipse
```

### Configure Test Runner
```
1. Right-click project → Run As → Run Configurations
2. Select "TestNG"
3. Configure Test Suit path
4. Apply and Run
```

### View Test Results
```
1. Window → Show View → TestNG
2. Run tests
3. View real-time results in TestNG view
4. Click test name to see logs
```

---

## Next Steps

1. ✓ Review the FRAMEWORK_GUIDE.md for detailed documentation
2. ✓ Examine example tests in src/test/java
3. ✓ Create new test classes extending BaseTest
4. ✓ Add page objects to src/main/java/com/framework/pages
5. ✓ Run initial test suite to verify setup
6. ✓ Configure CI/CD pipeline (Jenkins, GitHub Actions, etc.)

---

## Support & Resources

- **Framework Documentation**: See FRAMEWORK_GUIDE.md
- **TestNG Documentation**: https://testng.org/
- **Selenium Documentation**: https://www.selenium.dev/documentation/
- **Maven Documentation**: https://maven.apache.org/guides/
- **Project Workspace**: E:\QA\Automation Testing\Eclipse Workspace\amazon\

---

**Last Updated**: April 2026  
**Framework Version**: 1.0  
**Author**: QA Team
