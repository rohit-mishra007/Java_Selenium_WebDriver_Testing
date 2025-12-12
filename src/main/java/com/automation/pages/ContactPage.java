package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * ContactPage class - Page Object for Contact Form functionality
 * Contains locators and methods related to contact form operations
 */
public class ContactPage extends BasePage {
    private static final Logger logger = LoggerFactory.getLogger(ContactPage.class);

    // Page URL
    private static final String CONTACT_URL = "https://automationexercise.com/contact_us";

    // Locators for Contact Form
    private static final By CONTACT_NAME_INPUT = By.name("name");
    private static final By CONTACT_EMAIL_INPUT = By.name("email");
    private static final By CONTACT_SUBJECT_INPUT = By.name("subject");
    private static final By CONTACT_MESSAGE_TEXTAREA = By.name("message");
    private static final By UPLOAD_FILE_INPUT = By.name("upload_file");
    private static final By SUBMIT_BUTTON = By.name("submit");
    private static final By SUCCESS_MESSAGE = By.xpath("//div[contains(@class, 'alert')] | //div[@class='alert alert-success']");
    private static final By CONTACT_HEADING = By.xpath("//h2 | //h2[@class='title text-center']");
    private static final By FORM_CONTAINER = By.xpath("//form | //div[@class='contact-form']");

    // Error messages
    private static final By ERROR_MESSAGE = By.xpath("//div[contains(@class, 'alert-danger')] | //div[@class='alert']");

    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public ContactPage(WebDriver driver) {
        super(driver);
        logger.info("Initializing ContactPage");
    }

    /**
     * Navigate to contact page
     */
    public void navigateToContactPage() {
        logger.info("Navigating to contact page: " + CONTACT_URL);
        navigateTo(CONTACT_URL);
        waitForPageLoad();
    }

    /**
     * Enter name in contact form
     * @param name Full name
     */
    public void enterName(String name) {
        logger.info("Entering name: " + name);
        waitAndSendKeys(CONTACT_NAME_INPUT, name);
    }

    /**
     * Enter email in contact form
     * @param email Email address
     */
    public void enterEmail(String email) {
        logger.info("Entering email: " + email);
        waitAndSendKeys(CONTACT_EMAIL_INPUT, email);
    }

    /**
     * Enter subject in contact form
     * @param subject Subject
     */
    public void enterSubject(String subject) {
        logger.info("Entering subject: " + subject);
        waitAndSendKeys(CONTACT_SUBJECT_INPUT, subject);
    }

    /**
     * Enter message in contact form
     * @param message Message
     */
    public void enterMessage(String message) {
        logger.info("Entering message: " + message);
        waitAndSendKeys(CONTACT_MESSAGE_TEXTAREA, message);
    }

    /**
     * Submit contact form
     */
    public void submitForm() {
        logger.info("Submitting contact form");
        // Handle alert after submission
        waitAndClick(SUBMIT_BUTTON);
        try {
            acceptAlert();
        } catch (Exception e) {
            logger.warn("No alert found after form submission");
        }
    }

    /**
     * Fill and submit contact form
     * @param name Name
     * @param email Email
     * @param subject Subject
     * @param message Message
     */
    public void fillAndSubmitForm(String name, String email, String subject, String message) {
        logger.info("Filling and submitting contact form");
        enterName(name);
        enterEmail(email);
        enterSubject(subject);
        enterMessage(message);
        submitForm();
    }

    /**
     * Get success message
     * @return Success message text
     */
    public String getSuccessMessage() {
        logger.info("Getting success message");
        return waitAndGetText(SUCCESS_MESSAGE);
    }

    /**
     * Check if success message is displayed
     * @return true if success message is displayed
     */
    public boolean isSuccessMessageDisplayed() {
        logger.info("Checking if success message is displayed");
        return isElementDisplayed(SUCCESS_MESSAGE);
    }

    /**
     * Check if contact heading is displayed
     * @return true if heading is displayed
     */
    public boolean isContactHeadingDisplayed() {
        logger.info("Checking if contact heading is displayed");
        return isElementDisplayed(CONTACT_HEADING);
    }

    /**
     * Check if contact form is displayed
     * @return true if form is displayed
     */
    public boolean isContactFormDisplayed() {
        logger.info("Checking if contact form is displayed");
        return isElementDisplayed(FORM_CONTAINER);
    }

    /**
     * Get error message
     * @return Error message text
     */
    public String getErrorMessage() {
        logger.info("Getting error message");
        return waitAndGetText(ERROR_MESSAGE);
    }

    /**
     * Check if error message is displayed
     * @return true if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        logger.info("Checking if error message is displayed");
        return isElementDisplayed(ERROR_MESSAGE);
    }

    /**
     * Clear contact form
     */
    public void clearForm() {
        logger.info("Clearing contact form");
        refreshPage();
    }

    /**
     * Get value from name field
     * @return Name field value
     */
    public String getNameFieldValue() {
        logger.info("Getting name field value");
        return getAttributeValue(CONTACT_NAME_INPUT, "value");
    }

    /**
     * Get value from email field
     * @return Email field value
     */
    public String getEmailFieldValue() {
        logger.info("Getting email field value");
        return getAttributeValue(CONTACT_EMAIL_INPUT, "value");
    }

    /**
     * Get value from subject field
     * @return Subject field value
     */
    public String getSubjectFieldValue() {
        logger.info("Getting subject field value");
        return getAttributeValue(CONTACT_SUBJECT_INPUT, "value");
    }

    /**
     * Get value from message field
     * @return Message field value
     */
    public String getMessageFieldValue() {
        logger.info("Getting message field value");
        return getAttributeValue(CONTACT_MESSAGE_TEXTAREA, "value");
    }

    /**
     * Get current URL
     * @return Current URL
     */
    public String getCurrentUrl() {
        logger.info("Getting current URL");
        return super.getCurrentUrl();
    }

    /**
     * Get page title
     * @return Page title
     */
    public String getPageTitle() {
        logger.info("Getting page title");
        return super.getPageTitle();
    }
}
