# Java Selenium Maven Project with TestNG and Page Object Model

This project demonstrates a complete Selenium WebDriver testing framework using Maven, TestNG, and the Page Object Model (POM) design pattern for testing the website https://automationexercise.com/.

## Project Structure

```
Java_Selenium_WebDriver_Testing/
├── pom.xml                                          # Maven configuration with dependencies
├── testng.xml                                       # TestNG test suite configuration
├── src/
│   ├── main/
│   │   └── java/com/automation/
│   │       ├── base/
│   │       │   └── BasePage.java                   # Base class with common WebDriver operations
│   │       └── pages/
│   │           ├── LoginPage.java                  # Login page object
│   │           └── ContactPage.java                # Contact page object
│   └── test/
│       ├── java/com/automation/tests/
│       │   └── AutomationExerciseTest.java         # Test class with all test scenarios
│       └── resources/
└── README.md                                        # This file
```

## Key Components

### 1. BasePage Class
- Provides reusable WebDriver methods with explicit waits
- Uses `WebDriverWait` for handling dynamic elements
- Includes methods for:
  - Waiting for elements visibility/clickability
  - Sending keys and getting text
  - Handling alerts and frames
  - JavaScript execution
  - Page navigation and URL checks
  - Element scrolling and attribute retrieval

### 2. LoginPage Class
- Page Object for login and signup functionality
- Methods for:
  - Navigating to login page
  - Entering credentials
  - Clicking login/signup buttons
  - Verifying success/error messages
  - Logout functionality

### 3. ContactPage Class
- Page Object for contact form functionality
- Methods for:
  - Navigating to contact page
  - Filling contact form fields
  - Submitting forms with alert handling
  - Verifying success messages
  - Getting form field values

### 4. Test Class (AutomationExerciseTest)
Contains 15 comprehensive test scenarios:

#### Login Tests (7 tests)
1. **testPositiveLogin** - Valid credentials login
2. **testNegativeLoginInvalidCredentials** - Invalid credentials handling
3. **testLoginWithEmptyEmail** - Empty email validation
4. **testLoginWithEmptyPassword** - Empty password validation
5. **testLoginWithSQLInjectionInEmail** - SQL injection in email field
6. **testLoginWithSQLInjectionInPassword** - SQL injection in password field
7. **testLoginWithSpecialCharacters** - Special characters handling

#### Contact Form Tests (7 tests)
8. **testSuccessfulContactFormSubmission** - Valid form submission
9. **testContactFormWithEmptyName** - Empty name validation
10. **testContactFormWithInvalidEmail** - Email format validation
11. **testContactFormWithEmptyMessage** - Empty message validation
12. **testContactFormWithLongText** - Large text input handling
13. **testContactFormWithSpecialCharacters** - Special characters in form
14. **testContactPageNavigation** - Page load verification

#### Combined Flow Tests (1 test)
15. **testLoginThenContactForm** - Login followed by contact form submission

## Prerequisites

- Java Development Kit (JDK) 11 or higher
- Maven 3.6 or higher
- Google Chrome browser
- Internet connection (for WebDriverManager auto-download)

## Dependencies

The project uses the following key dependencies:
- **Selenium WebDriver** 4.15.0 - Browser automation
- **TestNG** 7.9.0 - Testing framework
- **WebDriverManager** 5.6.3 - Automatic driver management
- **SLF4J & Logback** - Logging

## Installation & Setup

### 1. Clone or Extract the Project
```bash
cd Java_Selenium_WebDriver_Testing
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Verify Installation
```bash
mvn --version
java -version
```

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=AutomationExerciseTest
```

### Run Specific Test Method
```bash
mvn test -Dtest=AutomationExerciseTest#testPositiveLogin
```

### Run Tests from testng.xml
```bash
mvn test -Dgroups="all"
```

### Run with Surefire Plugin
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

## Test Execution Flow

1. **@BeforeMethod** - Executes before each test:
   - Sets up ChromeDriver using WebDriverManager
   - Configures implicit waits and page load timeout
   - Initializes page objects

2. **Test Methods** - Execute test scenarios:
   - Use page object methods for interactions
   - Assert expected outcomes
   - Handle waits and synchronization

3. **@AfterMethod** - Executes after each test:
   - Closes WebDriver and releases resources
   - Cleans up browser instances

## Best Practices Implemented

✅ **Page Object Model** - Separates locators and page actions from test logic
✅ **Explicit Waits** - Uses WebDriverWait instead of Thread.sleep()
✅ **DRY Principle** - Reusable methods in BasePage class
✅ **Logging** - SLF4J logging for better debugging
✅ **WebDriverManager** - Automatic driver management
✅ **TestNG Assertions** - Built-in assertion methods
✅ **Test Organization** - Logical grouping of test scenarios
✅ **Error Handling** - Try-catch blocks for exception handling
✅ **Configuration Externalization** - testng.xml for test configuration
✅ **Edge Case Testing** - Covers SQL injection, special characters, empty fields

## Test Data

The project uses test data for:
- **Valid Email**: test@example.com
- **Valid Password**: Test@123
- **Invalid Email**: invalid@example.com
- **Invalid Password**: WrongPassword123

**Note**: Update these credentials if the test website requires different credentials or use test account creation.

## Logging Configuration

Logging is configured using Logback (logback-classic). Logs are output to the console with the following format:
- Timestamp
- Log Level (INFO, WARN, ERROR)
- Class name
- Log message

## Common Issues & Solutions

### Issue: ChromeDriver not found
**Solution**: WebDriverManager will automatically download the compatible ChromeDriver. Ensure internet connection is active.

### Issue: Test timeout
**Solution**: Increase timeout values in BasePage constructor or test setup method:
```java
this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // Increase to 15 seconds
```

### Issue: StaleElementReferenceException
**Solution**: All waits in BasePage class use fresh element references through WebDriverWait, preventing stale element issues.

### Issue: Alert not handled
**Solution**: The test class includes try-catch for alerts. Update XPath locators if website structure changes.

## Updating Locators

If the website structure changes, update locators in page classes:

**Example - LoginPage.java:**
```java
private static final By LOGIN_EMAIL_INPUT = By.xpath("//new-xpath-here");
```

## Extending the Framework

To add new tests:

1. **Create a new Page Class** in `src/main/java/com/automation/pages/`
2. **Extend BasePage** and add page-specific methods
3. **Add Test Methods** in `AutomationExerciseTest.java`
4. **Use @Test annotation** and assert expected outcomes
5. **Update testng.xml** if creating new test classes

### Example:
```java
@Test(description = "My new test")
public void testNewFeature() {
    // Your test code here
}
```

## Browser Configuration

The project uses Chrome browser by default. To change to another browser:

1. Install WebDriver for your browser
2. Update setUp() method in AutomationExerciseTest:
```java
// For Firefox:
WebDriverManager.firefoxdriver().setup();
driver = new FirefoxDriver();
```

## Continuous Integration

For CI/CD pipelines, use:
```bash
mvn clean test -DskipITs=false -Dheadless=true
```

For headless Chrome, add options to setUp():
```java
ChromeOptions options = new ChromeOptions();
options.addArguments("--headless");
driver = new ChromeDriver(options);
```

## Documentation

- **Selenium Documentation**: https://www.selenium.dev/documentation/
- **TestNG Documentation**: https://testng.org/doc/
- **AutomationExercise Website**: https://automationexercise.com/
- **WebDriverManager**: https://bonigarcia.dev/webdrivermanager/

## Author & Version

- **Version**: 1.0-SNAPSHOT
- **GroupId**: com.automation
- **ArtifactId**: selenium-testng-pom

## License

This project is provided as-is for educational and testing purposes.

## Support

For issues or questions:
1. Check the logs in console output
2. Verify website structure (locators may need updates)
3. Ensure all dependencies are installed
4. Check internet connection for WebDriverManager

---

**Last Updated**: December 2025
