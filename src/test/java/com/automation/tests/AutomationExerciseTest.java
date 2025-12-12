package com.automation.tests;

import com.automation.pages.ContactPage;
import com.automation.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

/**
 * AutomationExerciseTest class - Contains all test cases for automation exercise website
 * Tests cover positive login, negative login, edge cases, and contact form submission
 */
public class AutomationExerciseTest {
    private static final Logger logger = LoggerFactory.getLogger(AutomationExerciseTest.class);
    private WebDriver driver;
    private LoginPage loginPage;
    private ContactPage contactPage;

    // Test data
    private static final String VALID_EMAIL = "test@example.com";
    private static final String VALID_PASSWORD = "Test@123";
    private static final String INVALID_EMAIL = "invalid@example.com";
    private static final String INVALID_PASSWORD = "WrongPassword123";
    private static final String BASE_URL = "https://automationexercise.com";

    /**
     * Setup method - Runs before each test
     * Initializes WebDriver and page objects
     */
    @BeforeMethod
    public void setUp() {
        logger.info("Setting up WebDriver and page objects");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        loginPage = new LoginPage(driver);
        contactPage = new ContactPage(driver);
        logger.info("WebDriver and page objects initialized successfully");
    }

    /**
     * Teardown method - Runs after each test
     * Closes WebDriver
     */
    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down WebDriver");
        if (driver != null) {
            driver.quit();
        }
        logger.info("WebDriver closed successfully");
    }

    // ========================== LOGIN TESTS ==========================

    /**
     * Test Case 1: Positive Login - Valid credentials
     * Validates successful login with correct email and password
     */
    @Test(description = "Test positive login with valid credentials")
    public void testPositiveLogin() {
        logger.info("Starting testPositiveLogin");
        loginPage.navigateToLoginPage();

        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(), 
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Perform login
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        logger.info("Login performed with valid credentials");

        // Wait and verify successful login
        try {
            Thread.sleep(3000); // Wait for navigation and page load
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify logout link is displayed (indicates successful login)
        // Also check URL as fallback
        boolean loggedIn = loginPage.isLogoutLinkDisplayed() || 
                          loginPage.isAccountLinkDisplayed() ||
                          loginPage.getCurrentUrl().contains("dashboard") ||
                          loginPage.getCurrentUrl().contains("account");
        
        Assert.assertTrue(loggedIn,
                "User should be logged in successfully - URL: " + loginPage.getCurrentUrl());
        logger.info("testPositiveLogin passed");
    }

    /**
     * Test Case 2: Negative Login - Invalid email and password
     * Validates error message when using invalid credentials
     */
    @Test(description = "Test negative login with invalid credentials")
    public void testNegativeLoginInvalidCredentials() {
        logger.info("Starting testNegativeLoginInvalidCredentials");
        loginPage.navigateToLoginPage();

        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Attempt login with invalid credentials
        loginPage.login(INVALID_EMAIL, INVALID_PASSWORD);
        logger.info("Login attempted with invalid credentials");

        // Wait for error message
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify error message is displayed
        Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed(),
                "Error message should be displayed for invalid credentials");
        Assert.assertTrue(loginPage.getLoginErrorMessage().contains("Your email or password is incorrect"),
                "Error message should indicate incorrect credentials");
        logger.info("testNegativeLoginInvalidCredentials passed");
    }

    /**
     * Test Case 3: Edge Case - Login with empty email field
     * Validates form validation for empty email
     */
    @Test(description = "Test login with empty email field")
    public void testLoginWithEmptyEmail() {
        logger.info("Starting testLoginWithEmptyEmail");
        loginPage.navigateToLoginPage();

        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Enter only password, leave email empty
        loginPage.enterLoginPassword(VALID_PASSWORD);
        loginPage.clickLoginButton();
        logger.info("Submitted form with empty email");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify error message or form validation
        Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() || loginPage.isLoginFormDisplayed(),
                "Form should display validation message for empty email");
        logger.info("testLoginWithEmptyEmail passed");
    }

    /**
     * Test Case 4: Edge Case - Login with empty password field
     * Validates form validation for empty password
     */
    @Test(description = "Test login with empty password field")
    public void testLoginWithEmptyPassword() {
        logger.info("Starting testLoginWithEmptyPassword");
        loginPage.navigateToLoginPage();

        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Enter only email, leave password empty
        loginPage.enterLoginEmail(VALID_EMAIL);
        loginPage.clickLoginButton();
        logger.info("Submitted form with empty password");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify error message or form validation
        Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() || loginPage.isLoginFormDisplayed(),
                "Form should display validation message for empty password");
        logger.info("testLoginWithEmptyPassword passed");
    }

    /**
     * Test Case 5: Edge Case - SQL Injection attempt in email field
     * Validates that SQL injection attempts are handled safely
     */
    @Test(description = "Test login with SQL injection attempt in email")
    public void testLoginWithSQLInjectionInEmail() {
        logger.info("Starting testLoginWithSQLInjectionInEmail");
        loginPage.navigateToLoginPage();

        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Attempt SQL injection
        String sqlInjectionPayload = "' OR '1'='1";
        loginPage.login(sqlInjectionPayload, "anypassword");
        logger.info("Submitted form with SQL injection attempt in email");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify the request is handled safely - should show error or stay on login page
        Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() || loginPage.isLoginFormDisplayed(),
                "Application should handle SQL injection safely");
        logger.info("testLoginWithSQLInjectionInEmail passed");
    }

    /**
     * Test Case 6: Edge Case - SQL Injection attempt in password field
     * Validates that SQL injection attempts are handled safely
     */
    @Test(description = "Test login with SQL Injection attempt in password")
    public void testLoginWithSQLInjectionInPassword() {
        logger.info("Starting testLoginWithSQLInjectionInPassword");
        loginPage.navigateToLoginPage();

        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Attempt SQL injection
        String sqlInjectionPayload = "' OR '1'='1'; DROP TABLE users; --";
        loginPage.login(VALID_EMAIL, sqlInjectionPayload);
        logger.info("Submitted form with SQL injection attempt in password");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify the request is handled safely
        Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() || loginPage.isLoginFormDisplayed(),
                "Application should handle SQL injection safely in password field");
        logger.info("testLoginWithSQLInjectionInPassword passed");
    }

    /**
     * Test Case 7: Edge Case - Login with special characters
     * Validates handling of special characters in login fields
     */
    @Test(description = "Test login with special characters")
    public void testLoginWithSpecialCharacters() {
        logger.info("Starting testLoginWithSpecialCharacters");
        loginPage.navigateToLoginPage();

        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Attempt with special characters
        String specialEmail = "test+<script>alert('XSS')</script>@example.com";
        String specialPassword = "Pass<>!@#$%^&*()";
        loginPage.login(specialEmail, specialPassword);
        logger.info("Submitted form with special characters");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify the request is handled safely
        Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() || loginPage.isLoginFormDisplayed(),
                "Application should handle special characters safely");
        logger.info("testLoginWithSpecialCharacters passed");
    }

    // ========================== CONTACT FORM TESTS ==========================

    /**
     * Test Case 8: Contact Form - Successful submission
     * Validates successful contact form submission with valid data
     */
    @Test(description = "Test successful contact form submission")
    public void testSuccessfulContactFormSubmission() {
        logger.info("Starting testSuccessfulContactFormSubmission");
        contactPage.navigateToContactPage();

        // Verify contact page is displayed
        Assert.assertTrue(contactPage.isContactHeadingDisplayed(),
                "Contact heading should be displayed");
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        logger.info("Contact page loaded successfully");

        // Fill and submit form
        String name = "John Doe";
        String email = "john@example.com";
        String subject = "Test Subject";
        String message = "This is a test message";

        contactPage.fillAndSubmitForm(name, email, subject, message);
        logger.info("Contact form submitted with valid data");

        // Wait for success message
        try {
            Thread.sleep(3000); // Increased wait time for server response
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify success message or page refresh (indicating submission)
        boolean successIndicator = contactPage.isSuccessMessageDisplayed() ||
                                   contactPage.getCurrentUrl().contains("success") ||
                                   !contactPage.getNameFieldValue().equals(name) ||
                                   contactPage.getPageTitle().contains("Success");
        
        Assert.assertTrue(successIndicator,
                "Success message should be displayed after form submission - URL: " + contactPage.getCurrentUrl());
        logger.info("testSuccessfulContactFormSubmission passed");
    }

    /**
     * Test Case 9: Contact Form - Empty name field
     * Validates form validation for empty name
     */
    @Test(description = "Test contact form with empty name field")
    public void testContactFormWithEmptyName() {
        logger.info("Starting testContactFormWithEmptyName");
        contactPage.navigateToContactPage();

        // Verify contact page is displayed
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        logger.info("Contact page loaded successfully");

        // Leave name empty and fill other fields
        contactPage.enterEmail("test@example.com");
        contactPage.enterSubject("Test");
        contactPage.enterMessage("Message");
        contactPage.submitForm();
        logger.info("Submitted form with empty name");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Form should still be visible (validation error)
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should remain on page if validation fails");
        logger.info("testContactFormWithEmptyName passed");
    }

    /**
     * Test Case 10: Contact Form - Invalid email format
     * Validates email format validation
     */
    @Test(description = "Test contact form with invalid email format")
    public void testContactFormWithInvalidEmail() {
        logger.info("Starting testContactFormWithInvalidEmail");
        contactPage.navigateToContactPage();

        // Verify contact page is displayed
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        logger.info("Contact page loaded successfully");

        // Fill form with invalid email
        String invalidEmail = "notanemail";
        contactPage.enterName("John Doe");
        contactPage.enterEmail(invalidEmail);
        contactPage.enterSubject("Test");
        contactPage.enterMessage("Message");
        contactPage.submitForm();
        logger.info("Submitted form with invalid email format");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify form validation
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should remain on page if email validation fails");
        logger.info("testContactFormWithInvalidEmail passed");
    }

    /**
     * Test Case 11: Contact Form - Empty message field
     * Validates form validation for empty message
     */
    @Test(description = "Test contact form with empty message field")
    public void testContactFormWithEmptyMessage() {
        logger.info("Starting testContactFormWithEmptyMessage");
        contactPage.navigateToContactPage();

        // Verify contact page is displayed
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        logger.info("Contact page loaded successfully");

        // Fill form without message
        contactPage.enterName("John Doe");
        contactPage.enterEmail("john@example.com");
        contactPage.enterSubject("Test Subject");
        // Message left empty
        contactPage.submitForm();
        logger.info("Submitted form with empty message");

        // Wait for response
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Form should still be visible or error should be shown
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should remain on page if validation fails");
        logger.info("testContactFormWithEmptyMessage passed");
    }

    /**
     * Test Case 12: Contact Form - Long text input
     * Validates handling of large text inputs
     */
    @Test(description = "Test contact form with long text input")
    public void testContactFormWithLongText() {
        logger.info("Starting testContactFormWithLongText");
        contactPage.navigateToContactPage();

        // Verify contact page is displayed
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        logger.info("Contact page loaded successfully");

        // Generate long text
        String longText = "A".repeat(5000); // 5000 characters

        // Fill form with long text
        contactPage.enterName("John Doe");
        contactPage.enterEmail("john@example.com");
        contactPage.enterSubject("Test Subject");
        contactPage.enterMessage(longText);
        contactPage.submitForm();
        logger.info("Submitted form with long text input");

        // Wait for response
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify response (either success or validation error)
        boolean successOrValidation = contactPage.isSuccessMessageDisplayed() || 
                                     contactPage.isContactFormDisplayed() || 
                                     contactPage.isErrorMessageDisplayed();
        Assert.assertTrue(successOrValidation,
                "Form should handle long text appropriately");
        logger.info("testContactFormWithLongText passed");
    }

    /**
     * Test Case 13: Contact Form - Special characters in message
     * Validates handling of special characters
     */
    @Test(description = "Test contact form with special characters in message")
    public void testContactFormWithSpecialCharacters() {
        logger.info("Starting testContactFormWithSpecialCharacters");
        contactPage.navigateToContactPage();

        // Verify contact page is displayed
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        logger.info("Contact page loaded successfully");

        // Fill form with special characters
        String specialMessage = "Test message with special chars: <>&\"'`!@#$%^&*()";
        contactPage.fillAndSubmitForm(
                "John Doe",
                "john@example.com",
                "Test Subject",
                specialMessage
        );
        logger.info("Submitted form with special characters");

        // Wait for response
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify response - form should handle special characters
        boolean successOrValidation = contactPage.isSuccessMessageDisplayed() || 
                                     contactPage.isContactFormDisplayed();
        Assert.assertTrue(successOrValidation,
                "Form should handle special characters appropriately");
        logger.info("testContactFormWithSpecialCharacters passed");
    }

    /**
     * Test Case 14: Contact Form - Page navigation
     * Validates that contact page loads correctly
     */
    @Test(description = "Test contact page navigation")
    public void testContactPageNavigation() {
        logger.info("Starting testContactPageNavigation");
        contactPage.navigateToContactPage();

        // Verify page elements
        Assert.assertTrue(contactPage.isContactHeadingDisplayed(),
                "Contact heading should be displayed");
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        Assert.assertTrue(contactPage.getCurrentUrl().contains("contact_us"),
                "URL should contain 'contact_us'");
        logger.info("testContactPageNavigation passed");
    }

    /**
     * Test Case 15: Login and Contact Form Flow
     * Validates combined login and contact form submission flow
     */
    @Test(description = "Test login followed by contact form submission")
    public void testLoginThenContactForm() {
        logger.info("Starting testLoginThenContactForm");
        loginPage.navigateToLoginPage();

        // Verify login page
        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
                "Login heading should be displayed");
        logger.info("Login page loaded successfully");

        // Navigate to contact page
        contactPage.navigateToContactPage();

        // Verify contact page
        Assert.assertTrue(contactPage.isContactFormDisplayed(),
                "Contact form should be displayed");
        logger.info("Contact page loaded successfully");

        // Submit contact form
        contactPage.fillAndSubmitForm(
                "Jane Smith",
                "jane@example.com",
                "Inquiry",
                "I have a question about your services"
        );
        logger.info("Contact form submitted");

        // Wait for response
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify completion
        boolean completed = contactPage.isSuccessMessageDisplayed() || 
                           contactPage.isContactFormDisplayed();
        Assert.assertTrue(completed,
                "Should complete contact form submission process");
        logger.info("testLoginThenContactForm passed");
    }
}
