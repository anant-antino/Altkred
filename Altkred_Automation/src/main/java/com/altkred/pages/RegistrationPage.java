package com.altkred.pages;

import com.altkred.utils.ExtentManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class RegistrationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators (update IDs/XPaths based on actual page)
    private By registerLink = By.xpath("//a[normalize-space()='Register']");
    private By workEmail = By.cssSelector("#email");
    private By entityType = By.xpath("//button[@class=\"data-[placeholder]:text-muted-foreground [&_svg:not([class*='text-'])]:text-muted-foreground focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:bg-input/30 dark:hover:bg-input/50 flex items-center justify-between gap-2 rounded-md border bg-transparent px-3 py-2 text-sm whitespace-nowrap shadow-xs transition-[color,box-shadow] outline-none disabled:cursor-not-allowed disabled:opacity-50 data-[size=default]:h-10 data-[size=sm]:h-8 *:data-[slot=select-value]:line-clamp-1 *:data-[slot=select-value]:flex *:data-[slot=select-value]:items-center *:data-[slot=select-value]:gap-2 [&_svg]:pointer-events-none [&_svg]:shrink-0 [&_svg:not([class*='size-'])]:size-4 w-full focus-visible:ring-0 border-border-20\"]");
    private By entityIdNumber = By.xpath("//input[@id='entityIdNumber']");
    private By mobileNumber = By.xpath("//input[@id='contactNumber']");
    private By termsCheckbox = By.cssSelector("#acceptTerms");
    private By captchaFrame = By.xpath("//section[@aria-label='Notifications Alt+T']");
    private By captchaCheckbox = By.cssSelector(".recaptcha-checkbox-border");
    private By signUpButton = By.xpath("//button[@type='submit' or contains(.,'Sign Up')]");
   
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Click on Registration link
    public void clickRegistrationLink() throws InterruptedException {
//    	Thread.sleep(2000);
    	WebElement registration = wait.until(ExpectedConditions.elementToBeClickable(registerLink));
        registration.click();
        
        ExtentManager.getTest().info("Clicked on 'Register' link");
    }

    // Work Email
    public void enterWorkEmail(String email) throws InterruptedException {
        Thread.sleep(5000);

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(workEmail));
        emailField.clear();
        emailField.sendKeys(email);
        ExtentManager.getTest().info("Entered Work Email: " + email);
    }

    // Entity Type Dropdown
    public void selectEntityType(String type) {
    	WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(entityType));
    	option.click();
    	String dynamicXpath = String.format("//span[normalize-space()='%s']", type);
    	WebElement options = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath)));
    	options.click();
    	
    }

    // Entity ID
    public void enterEntityId(String id) {
        WebElement idField = wait.until(ExpectedConditions.visibilityOfElementLocated(entityIdNumber));
        idField.clear();
        idField.sendKeys(id);
        ExtentManager.getTest().info("Entered Entity ID Number: " + id);
    }

    // Mobile Number
    public void enterMobileNumber(String mobile) {
        WebElement mobileField = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileNumber));
        mobileField.clear();
        mobileField.sendKeys(mobile);
        ExtentManager.getTest().info("Entered Mobile Number: " + mobile);
    }

    // Accept Terms
    public void acceptTerms() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(termsCheckbox));
        if (!checkbox.isSelected()) checkbox.click();
        ExtentManager.getTest().info("Accepted terms and conditions");
    }

    // Handle CAPTCHA (manual or test-mode skip)
    public void handleCaptcha() {
        try {
//            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(captchaFrame));
            WebElement captchaBox = wait.until(ExpectedConditions.elementToBeClickable(captchaCheckbox));
            captchaBox.click();
            driver.switchTo().defaultContent();
            ExtentManager.getTest().info("Clicked on CAPTCHA checkbox (manual verification may still be needed)");
        } catch (TimeoutException e) {
            ExtentManager.getTest().warning("CAPTCHA not found or already verified, skipping step");
            driver.switchTo().defaultContent();
        }
    }

    // Click Sign Up
    public void clickSignUp() {
        WebElement signUp = wait.until(ExpectedConditions.elementToBeClickable(signUpButton));
        signUp.click();
        ExtentManager.getTest().info("Clicked 'Sign Up' button");
    }

    // Page title getter
    public String getPageTitle() {
        wait.until(ExpectedConditions.titleIs(driver.getTitle()));
        return driver.getTitle();
    }
    public boolean isErrorDisplayed(String errorText) {
        try {
            By errorLocator = By.xpath("//*[contains(text(),'" + errorText + "')]");
            return driver.findElement(errorLocator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    
}
