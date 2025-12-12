package com.automation.base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * BasePage class provides common WebDriver operations with WebDriverWait
 * Implements reusable methods for all page objects
 */
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final Logger logger = LoggerFactory.getLogger(BasePage.class);
    private static final int TIMEOUT = 10;

    /**
     * Constructor to initialize WebDriver and WebDriverWait
     * @param driver WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }

    /**
     * Wait for element to be visible and return WebElement
     * @param locator By locator
     * @return WebElement
     */
    protected WebElement waitForElementToBeVisible(By locator) {
        logger.info("Waiting for element to be visible: " + locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be clickable and click
     * @param locator By locator
     */
    protected void waitAndClick(By locator) {
        logger.info("Waiting for element to be clickable and clicking: " + locator);
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    /**
     * Wait for element to be present and send keys
     * @param locator By locator
     * @param text Text to send
     */
    protected void waitAndSendKeys(By locator, String text) {
        logger.info("Waiting for element and sending keys: " + locator);
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Clear and send keys to an element
     * @param element WebElement
     * @param text Text to send
     */
    protected void clearAndSendKeys(WebElement element, String text) {
        logger.info("Clearing and sending keys to element");
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get text from element with wait
     * @param locator By locator
     * @return Element text
     */
    protected String waitAndGetText(By locator) {
        logger.info("Waiting for element and getting text: " + locator);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }

    /**
     * Check if element is displayed
     * @param locator By locator
     * @return true if element is displayed, false otherwise
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            logger.info("Checking if element is displayed: " + locator);
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (TimeoutException e) {
            logger.warn("Element not displayed: " + locator);
            return false;
        }
    }

    /**
     * Check if element is present in DOM
     * @param locator By locator
     * @return true if element is present, false otherwise
     */
    protected boolean isElementPresent(By locator) {
        try {
            logger.info("Checking if element is present: " + locator);
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            logger.warn("Element not present: " + locator);
            return false;
        }
    }

    /**
     * Wait for element to be invisible
     * @param locator By locator
     */
    protected void waitForElementToBeInvisible(By locator) {
        logger.info("Waiting for element to be invisible: " + locator);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait for URL to contain specific text
     * @param urlPart URL part to match
     */
    protected void waitForUrlToContain(String urlPart) {
        logger.info("Waiting for URL to contain: " + urlPart);
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    /**
     * Switch to alert and accept
     */
    protected void acceptAlert() {
        logger.info("Accepting alert");
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    /**
     * Get alert text
     * @return Alert text
     */
    protected String getAlertText() {
        logger.info("Getting alert text");
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    /**
     * Hover over element
     * @param locator By locator
     */
    protected void hoverOverElement(By locator) {
        logger.info("Hovering over element: " + locator);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Actions(driver).moveToElement(element).perform();
    }

    /**
     * Navigate to URL
     * @param url URL to navigate
     */
    protected void navigateTo(String url) {
        logger.info("Navigating to URL: " + url);
        driver.navigate().to(url);
    }

    /**
     * Get current URL
     * @return Current URL
     */
    protected String getCurrentUrl() {
        logger.info("Getting current URL");
        return driver.getCurrentUrl();
    }

    /**
     * Get page title
     * @return Page title
     */
    protected String getPageTitle() {
        logger.info("Getting page title");
        return driver.getTitle();
    }

    /**
     * Refresh page
     */
    protected void refreshPage() {
        logger.info("Refreshing page");
        driver.navigate().refresh();
    }

    /**
     * Get attribute value
     * @param locator By locator
     * @param attributeName Attribute name
     * @return Attribute value
     */
    protected String getAttributeValue(By locator, String attributeName) {
        logger.info("Getting attribute value for: " + locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
                .getAttribute(attributeName);
    }

    /**
     * Wait for element and get attribute value
     * @param element WebElement
     * @param attributeName Attribute name
     * @return Attribute value
     */
    protected String getElementAttribute(WebElement element, String attributeName) {
        logger.info("Getting element attribute: " + attributeName);
        return element.getAttribute(attributeName);
    }

    /**
     * Switch to frame by index
     * @param frameIndex Frame index
     */
    protected void switchToFrameByIndex(int frameIndex) {
        logger.info("Switching to frame by index: " + frameIndex);
        driver.switchTo().frame(frameIndex);
    }

    /**
     * Switch to default content
     */
    protected void switchToDefaultContent() {
        logger.info("Switching to default content");
        driver.switchTo().defaultContent();
    }

    /**
     * Execute JavaScript
     * @param script JavaScript to execute
     * @return Result
     */
    protected Object executeJavaScript(String script) {
        logger.info("Executing JavaScript: " + script);
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        return jsExecutor.executeScript(script);
    }

    /**
     * Scroll element into view
     * @param locator By locator
     */
    protected void scrollToElement(By locator) {
        logger.info("Scrolling to element: " + locator);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Wait for document ready state
     */
    protected void waitForPageLoad() {
        logger.info("Waiting for page load");
        wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }
}
