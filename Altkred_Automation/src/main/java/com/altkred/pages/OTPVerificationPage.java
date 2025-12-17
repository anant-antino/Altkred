package com.altkred.pages;

import com.altkred.utils.ExtentManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class OTPVerificationPage {
	private WebDriver driver;
	private WebDriverWait wait;

	private By crossButton = By.cssSelector("button.Toastify__close-button--light");
	private By otpMobilelocator = By.xpath("(//input[@type='text'])");
	private By otpEmaillocator = By.xpath("(//input[@type='text'])[7]");
	private By submitButtonLocator = By.xpath("//p[contains(@class,'text-base font-medium leading-5.25 text-white')]");

//    private By emailOtpField = By.xpath("//input[@id='emailOtp']");
	public OTPVerificationPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	public void enterMobileOtp() throws InterruptedException {
		System.out.println("Mobile OTP");
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
	
		WebElement otpMobile = wait.until(ExpectedConditions.elementToBeClickable(otpMobilelocator));
		otpMobile.sendKeys("111111");
		System.out.println("Mobile otp entered");

	}

	public void enterEmailOtp() throws InterruptedException {
		System.out.println("Mobile OTP");
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement otpEmail = wait.until(ExpectedConditions.elementToBeClickable(otpEmaillocator));
		otpEmail.sendKeys("111111");
		System.out.println("Email otp entered");

	}

	public void verifyOTP() throws InterruptedException {
		WebElement submitClick = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
		submitClick.click();
		System.out.println("Submit clicked");
		Thread.sleep(1000);
	}

//    public void clickEditMobile() {
//        WebElement edit = wait.until(ExpectedConditions.elementToBeClickable(editMobileLink));
//        edit.click();
//        ExtentManager.getTest().info("Clicked on Edit Mobile");
//    }
//
//    public void clickEditEmail() {
//        WebElement edit = wait.until(ExpectedConditions.elementToBeClickable(editEmailLink));
//        edit.click();
//        ExtentManager.getTest().info("Clicked on Edit Email");
//    }
//
//    public void clickContinue() {
//        WebElement cont = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
//        cont.click();
//        ExtentManager.getTest().info("Clicked on Continue");
//    }

	public boolean isOtpPageDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(otpMobilelocator)).isDisplayed();
	}
}
