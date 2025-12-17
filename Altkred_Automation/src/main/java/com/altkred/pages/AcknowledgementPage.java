package com.altkred.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.altkred.utils.ExtentManager;

public class AcknowledgementPage {

	private WebDriver driver;
    private WebDriverWait wait;

    private By allBox = By.xpath("//button[@role='checkbox']");
    private By saveAndContinueBtn = By.xpath("//button[contains(.,'Save') and contains(.,'Continue')]");
    
    public AcknowledgementPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }
    
    private List<WebElement> getCheckboxes() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allBox));
    }

    /**
     * Click all checkboxes
     * @throws InterruptedException 
     */
    public void clickAllCheckboxes() throws InterruptedException {
        List<WebElement> checkboxes = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(allBox, 0)
        );

        System.out.println("Total checkboxes found : " + checkboxes.size());

        for (int i = 0; i < checkboxes.size(); i++) {

            WebElement cb = wait.until(
                    ExpectedConditions.elementToBeClickable(checkboxes.get(i))
            );

            // Scroll into view (important for React UI)
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", cb);

            // Click with JS for React checkbox (more reliable)
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cb);

            Thread.sleep(300); // small stability wait
        }
    }

    /**
     * Returns true if Save & Continue button is enabled
     */
//    public boolean isSaveAndContinueEnabled() {
//        try {
//            WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(saveAndContinueBtn));
//            return btn.isEnabled();
//        } catch (Exception e) {
//            return false;
//        }
//    }
    
    public boolean isSaveAndContinueEnabled() {
        try {
            WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(saveAndContinueBtn));

            boolean status = btn.isEnabled();
            ExtentManager.getTest().info("Save & Continue button enabled state: " + status);

            if (status) {
                ExtentManager.getTest().pass("Save & Continue button is ENABLED.");
            } else {
                ExtentManager.getTest().warning("Save & Continue button is DISABLED.");
            }

            return status;

        } catch (Exception e) {
            ExtentManager.getTest().fail("Error checking Save & Continue button state: " + e.getMessage());
            return false;
        }
    }


    public void clickCheckboxByIndex(int index) {
        List<WebElement> checkboxes = getCheckboxes();

        if (index < 0 || index >= checkboxes.size()) {
        	 ExtentManager.getTest().fail("Invalid checkbox index: " + index);
            throw new IllegalArgumentException("Invalid checkbox index: " + index);
        }

        WebElement cb = checkboxes.get(index);
        
        ExtentManager.getTest().info("Clicking checkbox at index: " + index);
        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cb);

        // Click using JS for reliable React behavior
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cb);
        ExtentManager.getTest().pass("Checkbox at index " + index + " clicked successfully.");
        
    
    }
    
    public void uncheckCheckboxByIndex(int index) {
    	try {
        List<WebElement> checkboxes = getCheckboxes();

        if (index < 0 || index >= checkboxes.size()) {
            ExtentManager.getTest().fail("Invalid checkbox index for uncheck: " + index);
            throw new IllegalArgumentException("Invalid checkbox index: " + index);
        }

        WebElement cb = checkboxes.get(index);
        String state = cb.getAttribute("aria-checked");
        ExtentManager.getTest().info("Attempting to uncheck checkbox at index: " + index);

        // Only uncheck if it is already checked
        if ("true".equalsIgnoreCase(state)) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cb);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cb);
            ExtentManager.getTest().pass("Checkbox at index " + index + " unchecked successfully.");

        }else {
            ExtentManager.getTest().info("Checkbox at index " + index + " was already unchecked.");
        }
    	}catch(Exception e) {
    		ExtentManager.getTest().fail("Failed to uncheck checkbox index " + index + ": " + e.getMessage());
            throw e;
    	}
    }


    /**
     * Click save button
     */
//    public void clickSaveButton() {
//        wait.until(ExpectedConditions.elementToBeClickable(saveAndContinueBtn)).click();
//    }


}
