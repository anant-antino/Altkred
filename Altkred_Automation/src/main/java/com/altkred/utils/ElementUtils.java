package com.altkred.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementUtils {
	
	private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    private static final int RETRIES = 3;
    private static final int TIMEOUT = 15;
    public ElementUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    // Safe click with stale element retry
    public static void safeClick(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        int attempts = 0;
        while (attempts < RETRIES) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                element.click();
                return; // click successful
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ Retrying click due to stale element: " + locator);
            } catch (ElementClickInterceptedException e) {
                System.out.println("⚠️ Click intercepted, retrying: " + locator);
            }
            attempts++;
        }
        throw new RuntimeException("❌ Failed to click element after retries: " + locator);
    }

    // Safe sendKeys with retry
    public static void safeSendKeys(WebDriver driver, By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        int attempts = 0;
        while (attempts < RETRIES) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                element.clear();
                element.sendKeys(text);
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ Retrying sendKeys due to stale element: " + locator);
            }
            attempts++;
        }
        throw new RuntimeException("❌ Failed to send keys after retries: " + locator);
    }

    // Safe select from dropdown (click + choose)
    public static void safeSelect(WebDriver driver, By dropdownLocator, String optionText) {
        safeClick(driver, dropdownLocator);
        By optionLocator = By.xpath(String.format("//span[normalize-space()='%s']", optionText));
        safeClick(driver, optionLocator);
    }

    /** Wait until element is visible */
    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    /** Wait until element is clickable */
    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    /** Safe click with retry in case of StaleElementReferenceException */
    public void click(By locator) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement element = waitForClickable(locator);
                element.click();
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying click due to stale element: " + locator);
                attempts++;
            }
        }
        throw new RuntimeException("Failed to click element after retries: " + locator);
    }

    /** Send keys safely (handles stale elements) */
    public void sendKeys(By locator, String text) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement field = waitForVisible(locator);
                field.clear();
                field.sendKeys(text);
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying sendKeys due to stale element: " + locator);
                attempts++;
            }
        }
        throw new RuntimeException("Failed to send keys to element after retries: " + locator);
    }
	/** Set value via JavaScript (for readonly/react inputs) */
    public void setValueByJS(By locator, String value) {
        WebElement element = waitForVisible(locator);
        js.executeScript("arguments[0].removeAttribute('readonly'); arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input'));", element, value);
    }

    /** Scroll into view */
    public void scrollIntoView(By locator) {
        WebElement element = waitForVisible(locator);
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

	  /** Click using JavaScript */
    public void jsClick(By locator) {
        WebElement element = waitForClickable(locator);
        js.executeScript("arguments[0].click();", element);
    }
    
    public static boolean isValidAppNumber(String appNumber) {
        return appNumber.matches("^REG\\d{4}$");
    }
    
}
