package com.altkred.pages;

import com.altkred.utils.ExtentManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SetNewPasswordPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By newPasswordField = By.id("newPassword");
    private By confirmPasswordField = By.id("confirmPassword");
    private By resetButton = By.xpath("//button[contains(text(),'Reset Password')]");

    public SetNewPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void setNewPassword(String newPwd, String confirmPwd) {
        WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(newPasswordField));
        WebElement confirm = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField));
        pwd.clear();
        confirm.clear();
        pwd.sendKeys(newPwd);
        confirm.sendKeys(confirmPwd);
        ExtentManager.getTest().info("Entered new password and confirmed it");
    }

    public void clickResetPassword() {
        WebElement resetBtn = wait.until(ExpectedConditions.elementToBeClickable(resetButton));
        resetBtn.click();
        ExtentManager.getTest().info("Clicked 'Reset Password' button");
    }
}
