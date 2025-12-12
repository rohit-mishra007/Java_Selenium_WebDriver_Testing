# Quick Start Guide

## 5-Minute Setup

### Step 1: Prerequisites Check
```bash
java -version
# Should output Java 11 or higher

mvn -version
# Should output Maven 3.6 or higher
```

### Step 2: Navigate to Project
```bash
cd d:\Java_Project_Practice\Java_Selenium_WebDriver_Testing
```

### Step 3: Install Dependencies
```bash
mvn clean install
```

### Step 4: Run Tests
```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=AutomationExerciseTest#testPositiveLogin
```

## Project Files Overview

### Core Files
| File | Purpose |
|------|---------|
| pom.xml | Maven configuration, dependencies |
| testng.xml | TestNG test suite configuration |
| BasePage.java | Reusable WebDriver methods |
| LoginPage.java | Login page object |
| ContactPage.java | Contact page object |
| AutomationExerciseTest.java | All test scenarios |

### Documentation Files
| File | Purpose |
|------|---------|
| README.md | Complete documentation |
| BEST_PRACTICES.md | Best practices guide |
| QUICK_START.md | This file |

## 15 Test Scenarios Included

### Login Tests (Positive, Negative, Edge Cases)
1. ✅ Positive Login - Valid credentials
2. ❌ Negative Login - Invalid credentials
3. ⚠️ Empty Email Field
4. ⚠️ Empty Password Field
5. 🛡️ SQL Injection in Email
6. 🛡️ SQL Injection in Password
7. 🔤 Special Characters in Credentials

### Contact Form Tests
8. ✅ Successful Form Submission
9. ⚠️ Empty Name Field
10. ⚠️ Invalid Email Format
11. ⚠️ Empty Message Field
12. 📝 Long Text Input
13. 🔤 Special Characters in Form
14. 🌍 Page Navigation

### Combined Flow Tests
15. 🔗 Login followed by Contact Form

## Key Features

### Page Object Model
- Organized page classes for each page
- Locators centralized in page objects
- Reusable methods for common actions

### Robust Waits
- Explicit WebDriverWait for dynamic elements
- No Thread.sleep() delays
- Smart wait strategies per element type

### Comprehensive Logging
- SLF4J with Logback configuration
- INFO, DEBUG, WARN, ERROR levels
- Console and file output

### Edge Case Testing
- SQL injection attempts
- Special character handling
- Empty field validation
- Large text input
- Invalid email format

### TestNG Features
- @BeforeMethod/@AfterMethod for setup/teardown
- @Test with descriptions
- Assertions with meaningful messages
- testng.xml configuration

## Troubleshooting

### Issue: ChromeDriver Version Mismatch
**Solution**: WebDriverManager auto-handles this. If issues persist:
```bash
# Clear Maven cache
mvn clean

# Reinstall
mvn install
```

### Issue: Browser Not Found
**Solution**: 
```bash
# Ensure Chrome is installed
# WebDriverManager will auto-download compatible driver
```

### Issue: Tests Fail on timeout
**Solution**: Increase timeout in BasePage or test setup:
```java
private static final int TIMEOUT = 15; // Increase from 10
```

### Issue: Locators Not Found
**Solution**: Update XPath in page classes based on website structure changes.

## File Structure
```
Java_Selenium_WebDriver_Testing/
├── pom.xml
├── testng.xml
├── README.md
├── BEST_PRACTICES.md
├── QUICK_START.md (this file)
├── logs/ (generated after test run)
└── src/
    ├── main/
    │   └── java/com/automation/
    │       ├── base/BasePage.java
    │       └── pages/
    │           ├── LoginPage.java
    │           └── ContactPage.java
    └── test/
        ├── java/com/automation/tests/
        │   └── AutomationExerciseTest.java
        └── resources/
            └── logback.xml
```

## Maven Commands Reference

```bash
# Clean build
mvn clean

# Install dependencies
mvn install

# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=AutomationExerciseTest

# Run specific test method
mvn test -Dtest=AutomationExerciseTest#testPositiveLogin

# Run with TestNG XML
mvn test -Dgroups="all"

# Skip tests
mvn install -DskipTests

# View test report
# Look in: target/surefire-reports/
```

## Next Steps

1. **Review Code**: Examine BasePage, LoginPage, ContactPage classes
2. **Run Tests**: Execute `mvn test` to see all tests in action
3. **Check Logs**: View logs in console and logs/ directory
4. **Modify Locators**: Update XPath if website structure changes
5. **Add Tests**: Extend AutomationExerciseTest with new scenarios
6. **Create Pages**: Add new page objects for additional pages

## Test Execution Expected Output

```
Running com.automation.tests.AutomationExerciseTest
testPositiveLogin ....................... PASSED
testNegativeLoginInvalidCredentials ...... PASSED
testLoginWithEmptyEmail .................. PASSED
testContactFormWithEmptyName ............. PASSED
testSuccessfulContactFormSubmission ...... PASSED
...
Tests run: 15, Failures: 0, Skipped: 0
```

## Important Notes

⚠️ **Before Running Tests**:
- Ensure internet connection (for WebDriverManager)
- Chrome browser should be installed
- No other instances of Chrome should be running
- Website https://automationexercise.com/ should be accessible

🔒 **Security**:
- Don't commit actual credentials to repository
- Use test accounts only
- Consider using environment variables for sensitive data

📊 **Reports**:
- TestNG reports: `target/surefire-reports/`
- View HTML report: Open `index.html` in browser

## Getting Help

### Common Resources
- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/)
- [WebDriverManager GitHub](https://github.com/bonigarcia/webdrivermanager)
- [Logback Documentation](http://logback.qos.ch/)

### Within This Project
1. Check README.md for complete documentation
2. Review BEST_PRACTICES.md for pattern implementation
3. Examine code comments in Java classes
4. Check logback.xml for logging configuration

---

**Happy Testing! 🚀**

For detailed information, see README.md and BEST_PRACTICES.md
