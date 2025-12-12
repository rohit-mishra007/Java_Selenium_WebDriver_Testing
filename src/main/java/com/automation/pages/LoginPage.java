package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * LoginPage class - Page Object for Login functionality
 * Contains locators and methods related to login operations
 */
public class LoginPage extends BasePage {
    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);

    // Page URL
    private static final String LOGIN_URL = "https://automationexercise.com/login";

    // Locators for Login Section
    private static final By LOGIN_EMAIL_INPUT = By.name("email");
    private static final By LOGIN_PASSWORD_INPUT = By.name("password");
    private static final By LOGIN_BUTTON = By.xpath("//button[contains(text(), 'Login') or contains(text(), 'login')]");
    private static final By LOGIN_ERROR_MESSAGE = By.xpath("//p[contains(text(), 'Your email or password is incorrect')] | //div[contains(@class, 'alert')] | //span[@class='help-block']");
    private static final By LOGIN_HEADING = By.xpath("//h2");

    // Locators for Signup Section
    private static final By SIGNUP_NAME_INPUT = By.name("name");
    private static final By SIGNUP_EMAIL_INPUT = By.xpath("(//input[@name='email'])[2]");
    private static final By SIGNUP_BUTTON = By.xpath("//button[contains(text(), 'Signup') or contains(text(), 'signup')]");
    private static final By SIGNUP_HEADING = By.xpath("//h2");

    // Success indicators
    private static final By LOGOUT_LINK = By.xpath("//a[contains(text(), 'Logout') or contains(text(), 'logout')]");
    private static final By ACCOUNT_LINK = By.xpath("//a[contains(text(), 'Account') or contains(text(), ' account ')]");

    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        super(driver);
        logger.info("Initializing LoginPage");
    }

    /**
     * Navigate to login page
     */
    public void navigateToLoginPage() {
        logger.info("Navigating to login page: " + LOGIN_URL);
        navigateTo(LOGIN_URL);
        waitForPageLoad();
    }

    /**
     * Enter email for login
     * @param email Email address
     */
    public void enterLoginEmail(String email) {
        logger.info("Entering login email: " + email);
        waitAndSendKeys(LOGIN_EMAIL_INPUT, email);
    }

    /**
     * Enter password for login
     * @param password Password
     */
    public void enterLoginPassword(String password) {
        logger.info("Entering login password");
        waitAndSendKeys(LOGIN_PASSWORD_INPUT, password);
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        logger.info("Clicking login button");
        waitAndClick(LOGIN_BUTTON);
    }

    /**
     * Perform login with email and password
     * @param email Email address
     * @param password Password
     */
    public void login(String email, String password) {
        logger.info("Performing login with email: " + email);
        enterLoginEmail(email);
        enterLoginPassword(password);
        clickLoginButton();
    }

    /**
     * Get login error message
     * @return Error message text
     */
    public String getLoginErrorMessage() {
        logger.info("Getting login error message");
        return waitAndGetText(LOGIN_ERROR_MESSAGE);
    }

    /**
     * Check if login error message is displayed
     * @return true if error message is displayed
     */
    public boolean isLoginErrorMessageDisplayed() {
        logger.info("Checking if login error message is displayed");
        return isElementDisplayed(LOGIN_ERROR_MESSAGE);
    }

    /**
     * Check if login heading is displayed
     * @return true if heading is displayed
     */
    public boolean isLoginHeadingDisplayed() {
        logger.info("Checking if login heading is displayed");
        return isElementDisplayed(LOGIN_HEADING);
    }

    /**
     * Enter signup name
     * @param name Full name
     */
    public void enterSignupName(String name) {
        logger.info("Entering signup name: " + name);
        waitAndSendKeys(SIGNUP_NAME_INPUT, name);
    }

    /**
     * Enter signup email
     * @param email Email address
     */
    public void enterSignupEmail(String email) {
        logger.info("Entering signup email: " + email);
        waitAndSendKeys(SIGNUP_EMAIL_INPUT, email);
    }

    /**
     * Click signup button
     */
    public void clickSignupButton() {
        logger.info("Clicking signup button");
        waitAndClick(SIGNUP_BUTTON);
    }

    /**
     * Check if signup heading is displayed
     * @return true if heading is displayed
     */
    public boolean isSignupHeadingDisplayed() {
        logger.info("Checking if signup heading is displayed");
        return isElementDisplayed(SIGNUP_HEADING);
    }

    /**
     * Check if logout link is displayed (indicates successful login)
     * @return true if logout link is displayed
     */
    public boolean isLogoutLinkDisplayed() {
        logger.info("Checking if logout link is displayed");
        return isElementDisplayed(LOGOUT_LINK);
    }

    /**
     * Check if account link is displayed (indicates successful login)
     * @return true if account link is displayed
     */
    public boolean isAccountLinkDisplayed() {
        logger.info("Checking if account link is displayed");
        return isElementDisplayed(ACCOUNT_LINK);
    }

    /**
     * Perform logout
     */
    public void logout() {
        logger.info("Performing logout");
        waitAndClick(LOGOUT_LINK);
    }

    /**
     * Check if login form is displayed
     * @return true if login form is displayed
     */
    public boolean isLoginFormDisplayed() {
        logger.info("Checking if login form is displayed");
        return isElementPresent(LOGIN_EMAIL_INPUT);
    }

    /**
     * Get login page title
     * @return Page title
     */
    public String getPageTitle() {
        logger.info("Getting login page title");
        return super.getPageTitle();
    }

    /**
     * Get current URL
     * @return Current URL
     */
    public String getCurrentUrl() {
        logger.info("Getting current URL");
        return super.getCurrentUrl();
    }
}
