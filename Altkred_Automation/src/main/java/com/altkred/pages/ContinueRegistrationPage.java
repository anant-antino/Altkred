package com.altkred.pages;

import com.altkred.utils.ElementUtils;
import com.altkred.utils.ExtentManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ContinueRegistrationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By continueRegistrationLink = By.xpath("//a[normalize-space()='Continue Registration']");
    private By workEmail = By.id("email");
    private By entityTypeDropdown = By.xpath("//button[contains(@class,'rounded-md border bg-transparent')]");
    private By entityIdField = By.id("entityIdNumber");
    private By mobileNumberField = By.id("contactNumber");
    private By signInButton = By.xpath("//button[@type='submit']");

    public ContinueRegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // --- Updated methods using ElementUtils ---

    public void clickContinueRegistration() throws InterruptedException {
        ElementUtils.safeClick(driver, continueRegistrationLink);
        ExtentManager.getTest().info("Clicked on 'Continue Registration' link");
        Thread.sleep(2000); // Optional - allow small buffer for UI render
    }

    public void enterWorkEmail(String email) {
        ElementUtils.safeSendKeys(driver, workEmail, email);
        ExtentManager.getTest().info("Entered email: " + email);
    }

    public void selectEntityType(String type) {
        ElementUtils.safeSelect(driver, entityTypeDropdown, type);
        ExtentManager.getTest().info("Selected Entity Type: " + type);
    }

    public void enterEntityId(String id) {
        ElementUtils.safeSendKeys(driver, entityIdField, id);
        ExtentManager.getTest().info("Entered Entity ID: " + id);
    }

    public void enterMobileNumber(String mobile) {
        ElementUtils.safeSendKeys(driver, mobileNumberField, mobile);
        ExtentManager.getTest().info("Entered Mobile Number: " + mobile);
    }

    public void clickContinue() throws InterruptedException {
    	
    	Thread.sleep(3000);
        ElementUtils.safeClick(driver, signInButton);
        ExtentManager.getTest().info("Clicked on Continue / Sign In button");
    }

    public boolean isResumePageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workEmail)).isDisplayed();
    }
}
