package com.altkred.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.altkred.utils.ExtentManager;

public class EntityAddressPage {
	private WebDriver driver;
	private WebDriverWait wait;

	private By entityCIN = By.xpath("(//input[@placeholder='Enter CIN number'])[1]");
	private By entityAddressLine1 = By.xpath("(//input[@id='register-addressLine1'])[1]");
	private By entityCountry = By.xpath("(//button[@role='combobox'])[3]");
	private By entityState = By.xpath("(//button[@role='combobox'])[4]");
	private By entityCity = By.xpath("(//button[@role='combobox'])[5]");
	private By entityPinCode = By.id("register-pincode");
	private By entityMobileNumber = By.id("register-mobileNumber");
	private By entityEmailId = By.id("register-email");
	private By checkBox = By.xpath("//button[@id='contact-sameAsRegistered']");
	private By entityContactAddress1 = By.xpath("(//input[@id='contact-addressLine1'])[1]");
	private By entityContactAddressLine1 = By.xpath("(//input[@id='register-addressLine1'])[1]");
	private By entityContactCountry = By.xpath("(//button[@role='combobox'])[9]");
	private By entityContactState = By.xpath("(//button[@role='combobox'])[10]");
	private By entityContactCity = By.xpath("(//button[@role='combobox'])[11]");
	private By entityContactPinCode = By.id("contact-pincode");
	private By entityContactMobileNumber = By.id("contact-mobileNumber");
	private By entityContactEmailId = By.id("contact-email");
	private By requiredFieldValidationMessages = By.className(".text-error-100.text-sm");
	
	
	
		public EntityAddressPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}
	public void entityCIN(String address1) throws InterruptedException {
		Thread.sleep(3000);
//		By entityAddressLine1 = By.xpath("(//input[@id='register-addressLine1'])[1]");
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityCIN));
//		field.click();
//		field.clear();
	
		field.sendKeys(address1);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + address1);

	}


	public void entityAddressLine1(String address1) throws InterruptedException {
		Thread.sleep(3000);
//		By entityAddressLine1 = By.xpath("(//input[@id='register-addressLine1'])[1]");
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityAddressLine1));
//		field.click();
//		field.clear();
	
		field.sendKeys(address1);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + address1);

	}

	public void selectCountry(String country) {
		// Click the dropdown button (the visible element)
		WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(entityCountry));
		dropdownTrigger.click();
		System.out.println("Account Type Dropdown clicked");

		// Wait for dropdown options to appear
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", country));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + country);
			ExtentManager.getTest().info("Selected Account Type: " + country);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", country))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + country);
		}
	}

	public void selectState(String state) {
		// Click the dropdown button (the visible element)
		WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(entityState));
		dropdownTrigger.click();
		System.out.println("Account Type Dropdown clicked");

		// Wait for dropdown options to appear
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", state));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + state);
			ExtentManager.getTest().info("Selected Account Type: " + state);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", state))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + state);
		}
	}

	public void selectCity(String city) throws InterruptedException {
		// Click the dropdown button (the visible element)
		WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(entityCity));
		dropdownTrigger.click();
		System.out.println("Account Type Dropdown clicked");

		// Wait for dropdown options to appear
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", city));

		try {
			Thread.sleep(3000);
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + city);
			ExtentManager.getTest().info("Selected Account Type: " + city);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", city))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + city);
		}
	}
	
	public void entityPinCode(String pincode) {
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityPinCode));
		field.clear();
		field.sendKeys(pincode);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + pincode);

	}

	public void entityMobileNumber(String mobileNumber) {
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityMobileNumber));
		field.clear();
		field.sendKeys(mobileNumber);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + mobileNumber);

	}

	public void entityEmailId(String emailId) {
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityEmailId));
		field.clear();
		field.sendKeys(emailId);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + emailId);

	}
	

	public void clickSameAsRegisteredAddressCheck() {
	    try {
	        // Wait for the element to be present
	        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(checkBox));

	        // Scroll until the element is in view
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
	        ExtentManager.getTest().info("Scrolled to 'Save and Continue' button.");

	        // Wait until the element is clickable and then click
	        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	        ExtentManager.getTest().info("Clicked 'Save and Continue'.");

	    } catch (Exception e) {
	        ExtentManager.getTest().fail("Failed to click 'Save and Continue': " + e.getMessage());
	        throw e;
	    }
	}
	
	public void entityConatctAddressLine1(String address1) throws InterruptedException {
		Thread.sleep(3000);
//		By entityAddressLine1 = By.xpath("(//input[@id='register-addressLine1'])[1]");
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityContactAddress1));
//		field.click();
//		field.clear();
	
		field.sendKeys(address1);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + address1);

	}

	public void selectContactCountry(String country) {
		// Click the dropdown button (the visible element)
		WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(entityContactCountry));
		dropdownTrigger.click();
		System.out.println("Account Type Dropdown clicked");

		// Wait for dropdown options to appear
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", country));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + country);
			ExtentManager.getTest().info("Selected Account Type: " + country);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", country))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + country);
		}
	}

	public void selectContactState(String state) {
		// Click the dropdown button (the visible element)
		WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(entityContactState));
		dropdownTrigger.click();
		System.out.println("Account Type Dropdown clicked");

		// Wait for dropdown options to appear
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", state));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + state);
			ExtentManager.getTest().info("Selected Account Type: " + state);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", state))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + state);
		}
	}

	public void selectContactCity(String city) {
		// Click the dropdown button (the visible element)
		WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(entityContactCity));
		dropdownTrigger.click();
		System.out.println("Account Type Dropdown clicked");

		// Wait for dropdown options to appear
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", city));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + city);
			ExtentManager.getTest().info("Selected Account Type: " + city);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", city))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + city);
		}
	}
	
	public void entityContactPinCode(String pincode) {
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityContactPinCode));
		field.clear();
		field.sendKeys(pincode);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + pincode);

	}

	public void entityContactMobileNumber(String mobileNumber) {
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityContactMobileNumber));
		field.clear();
		field.sendKeys(mobileNumber);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + mobileNumber);

	}

	public void entityContactEmailId(String emailId) {
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityContactEmailId));
		field.clear();
		field.sendKeys(emailId);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + emailId);

	}
	public int getRequiredFieldValidationCount() {
		// Use a short wait for non-existence, as we are counting currently visible
		// messages
		try {
			List<WebElement> messages1 = driver.findElements(requiredFieldValidationMessages);
			System.out.println(messages1.size());
			
			System.out.println(messages1.size() );
			return messages1.size();
		} catch (NoSuchElementException e) {
			return 0;
		}
	}

	
	
}
