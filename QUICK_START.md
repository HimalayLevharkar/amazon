# Amazon Automation Framework - QUICK START GUIDE

## ⚡ Get Started in 5 Minutes

### Step 1: Verify Prerequisites (1 minute)
```bash
# Check Java installation
java -version
# Output should show Java 17 or higher

# Check Maven installation
mvn -version
# Output should show Maven 3.8 or higher
```

If not installed, refer to SETUP_AND_RUN_GUIDE.md

---

### Step 2: Navigate to Project (1 minute)
```bash
# Open Terminal/Command Prompt
cd E:\QA\Automation Testing\Eclipse Workspace\amazon

# Verify you're in correct directory
dir  # Windows
# or
ls   # Linux/Mac
```

---

### Step 3: Build Project (2 minutes)
```bash
# Download all dependencies and build
mvn clean install

# This will take 1-2 minutes on first run
# Subsequent runs will be faster
```

---

### Step 4: Run Tests (1 minute)
```bash
# Run smoke tests (Quick validation)
mvn test -Dsuitexml=testng-suites/smoke.xml

# Tests will execute and show results in console
# Check test-output directory for reports
```

---

## 📍 Project Location

```
E:\QA\Automation Testing\Eclipse Workspace\amazon\
```

---

## 📂 Key Files & Directories

| Location | Purpose |
|----------|---------|
| config/global.properties | Main configuration |
| src/test/java/com/tests/ui/ | Test classes |
| src/main/java/com/framework/ | Framework code |
| testng-suites/ | Test suite files |
| reports/ | Test reports & screenshots |
| logs/ | Execution logs |

---

## 🧪 Run Tests 

### Command Line
```bash
# Run all tests
mvn clean test

# Run smoke tests
mvn test -Dsuitexml=testng-suites/smoke.xml

# Run specific test class
mvn test -Dtest=HomePageTest

# Run specific test method
mvn test -Dtest=HomePageTest#testSearchFunctionality
```

### Eclipse IDE
```
1. Right-click on test class
2. Run As → TestNG Test
3. View results in TestNG console
```

### Windows Script
```bash
cd scripts
run-tests.bat
```

### Linux/Mac Script
```bash
cd scripts
chmod +x run-tests.sh
./run-tests.sh
```

---

## 📊 View Results

### Console Output
```
Tests run: X, Failures: 0, Skipped: 0
[SUCCESS] All tests passed!
```

### Test Reports
```
Location: test-output/index.html
Open in browser to view detailed report
```

### Screenshots (On Failure)
```
Location: reports/screenshots/
Automatically captured when test fails
```

### Logs
```
Location: logs/automation.log
View detailed execution logs
```

---

## 🛠️ Quick Customization

### Change Browser
```
File: config/global.properties
Change: browser=chrome
To: browser=firefox  # or edge, safari
```

### Change Test URL
```
File: config/global.properties
Change: base_url=https://www.amazon.com
To: Your test URL
```

### Change Timeouts
```
File: config/global.properties
implicit_wait=10        # Wait for element presence
explicit_wait=15        # Wait for conditions
page_load_timeout=30    # Wait for page load
```

### Enable Headless Mode
```
File: config/global.properties
Change: headless=false
To: headless=true
```

---

## 📝 Create Your First Test

### Step 1: Create Test Class
```java
// File: src/test/java/com/tests/ui/MyFirstTest.java

package com.tests.ui;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.framework.base.BaseTest;
import com.framework.pages.HomePage;

public class MyFirstTest extends BaseTest {
    
    @Test
    public void myFirstTest() {
        // Create page object
        HomePage homePage = new HomePage(driver);
        
        // Verify home page loaded
        Assert.assertTrue(homePage.isHomePageLoaded());
        
        System.out.println("[PASS] My first test passed!");
    }
}
```

### Step 2: Run Your Test
```bash
mvn test -Dtest=MyFirstTest
```

### Step 3: View Results
```
Console shows: [PASS] My first test passed!
```

---

## 📚 Documentation Quick Links

| Document | Purpose |
|----------|---------|
| README.md | Project overview |
| FRAMEWORK_GUIDE.md | Comprehensive framework documentation |
| SETUP_AND_RUN_GUIDE.md | Installation and configuration |
| PROJECT_INDEX.md | Project structure and file index |
| COMPLETION_SUMMARY.md | What was created |

---

## 🎯 Common Tasks

### Add New Test
1. Create class in src/test/java/com/tests/ui/
2. Extend BaseTest
3. Add @Test methods
4. Run: mvn test -Dtest=YourTestClass

### Add New Page Object
1. Create class in src/main/java/com/framework/pages/
2. Extend BasePage
3. Define element locators (By objects)
4. Create page methods
5. Use in tests: new YourPage(driver)

### Update Configuration
1. Edit: config/global.properties
2. Or: config/qa.properties, staging.properties, prod.properties
3. Reload: ConfigReader.loadProperties("config/qa.properties")

### View Test Reports
1. Run tests
2. Open: test-output/index.html
3. Or: reports/extent-report/ExtentReport.html

---

## 🐛 Quick Troubleshooting

### Tests Not Running
```
Solution:
1. Verify Java: java -version
2. Verify Maven: mvn -version
3. Clean cache: mvn clean install
4. Check internet connection
```

### WebDriver Not Found
```
Solution:
1. Selenium 4 auto-manages drivers
2. Ensure browser is installed (Chrome, Firefox, etc.)
3. Update pom.xml dependencies
4. Run: mvn clean install
```

### Tests Failing with Timeout
```
Solution:
1. Increase timeouts in config/global.properties
2. Check website is accessible
3. Verify network speed
4. Check for dynamic elements
```

### Reports Not Generated
```
Solution:
1. Check reports/ directory exists
2. Verify write permissions
3. Check disk space
4. View logs/automation.log for errors
```

---

## 📞 Need Help?

### Check These Files First
1. SETUP_AND_RUN_GUIDE.md - Installation help
2. FRAMEWORK_GUIDE.md - Framework details
3. PROJECT_INDEX.md - File locations
4. Code comments - Method documentation

### Check These Resources
1. TestNG: https://testng.org/
2. Selenium: https://www.selenium.dev/
3. Maven: https://maven.apache.org/

---

## ✅ You're Ready!

You now have:
- ✓ A complete automation framework
- ✓ Example tests to learn from
- ✓ Page objects to build upon
- ✓ Utilities for common tasks
- ✓ Configuration for any environment
- ✓ Documentation for reference

**Start writing tests now!**

---

## 🚀 Next Steps

1. ✓ Run smoke tests to verify setup
2. ✓ Review example test classes
3. ✓ Create your first test case
4. ✓ Explore page objects
5. ✓ Run additional test suites
6. ✓ Configure CI/CD pipeline

---

**Quick Start Completed!**  
Now go build amazing tests! 🎉

For detailed information, refer to FRAMEWORK_GUIDE.md
