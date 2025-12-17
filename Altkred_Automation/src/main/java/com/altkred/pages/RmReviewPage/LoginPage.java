package com.altkred.pages.RmReviewPage;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	private By emailOTP = By.xpath("(//input[@type='text'])[1]");
	private By submitButtonLocator = By.xpath("//p[contains(@class,'text-base font-medium leading-5.25 text-white')]");

	@FindBy(xpath = "//input[@id='email']")
	WebElement emailTxt;

	@FindBy(xpath = "//input[@id='password']")
	WebElement passwordTxt;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement loginBtn;

	@FindBy(xpath = "//p[contains(text(),'Welcome Back!')]")
	WebElement welcomeText;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		}

	public void enterEmail(String email) {

		if (email == null || email.trim().isEmpty()) {
			throw new RuntimeException("❌ Email value is NULL or empty. Check Excel/TestData.");
		}

		emailTxt.clear();
		System.out.println("email entered");
		emailTxt.sendKeys(email);
	}

	public void enterPassword(String pwd) {
		passwordTxt.clear();
		passwordTxt.sendKeys(pwd);
	}

	public void clickLogin() {
		loginBtn.click();
	}

	public void verifyOTP() {
		System.out.println("Mobile OTP");
//		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement otpMobile = wait.until(ExpectedConditions.elementToBeClickable(emailOTP));
		otpMobile.sendKeys("111111");
		System.out.println("Mobile otp entered");
	}

	public void clickSubmitBtn() throws InterruptedException {
		WebElement submitClick = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
		submitClick.click();
		System.out.println("Submit clicked");
		Thread.sleep(1000);
	}

	public boolean isLoginBtnEnabled() {
		return loginBtn.isEnabled();
	}
}
