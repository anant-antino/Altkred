package com.altkred.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScrollUtils {

    /**
     * Scrolls inside a dropdown listbox until the target element becomes visible.
     * Works for custom dropdowns (role='listbox', role='option').
     */
    public static void scrollUntilVisible(WebDriver driver, By locator) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // the scrollable container of the dropdown
        By scrollContainer = By.xpath("//div[@role='listbox']");

        WebElement container = driver.findElement(scrollContainer);

        int maxScroll = 20;  // prevent infinite loops

        for (int i = 0; i < maxScroll; i++) {
            try {
                WebElement option = driver.findElement(locator);
                if (option.isDisplayed()) {
                    return;  // found and visible → stop scrolling
                }
            } catch (Exception ignored) {}

            // perform scroll
            js.executeScript(
                    "arguments[0].scrollTop = arguments[0].scrollTop + 200;", 
                    container
            );

            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }

        throw new RuntimeException("Element not found even after scrolling: " + locator.toString());
    }
}
