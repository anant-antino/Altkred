package com.altkred.pages;

import com.altkred.utils.ExtentManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ForgotPasswordPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By forgotPasswordLink = By.xpath("//a[normalize-space()='Forgot Password?']");
    private By emailField = By.id("email");
    private By verifyEmailButton = By.xpath("//button[contains(text(),'Verify Email ID')]");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickForgotPassword() {
        WebElement forgotLink = wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink));
        forgotLink.click();
        ExtentManager.getTest().info("Clicked 'Forgot Password?' link");
    }

    public void enterEmail(String email) {
        WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        emailBox.clear();
        emailBox.sendKeys(email);
        ExtentManager.getTest().info("Entered email for password reset: " + email);
    }

    public void clickVerifyEmail() {
        WebElement verifyBtn = wait.until(ExpectedConditions.elementToBeClickable(verifyEmailButton));
        verifyBtn.click();
        ExtentManager.getTest().info("Clicked 'Verify Email ID' button");
    }
}
