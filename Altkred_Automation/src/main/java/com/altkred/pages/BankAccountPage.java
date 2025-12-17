package com.altkred.pages;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import com.altkred.utils.ExtentManager;

public class BankAccountPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public BankAccountPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	// Locators
	By accNum0= By.xpath("//input[@id='accountNumber-0']");
	By accNum1= By.xpath("//input[@id='accountNumber-1']");
	By ifsc0 = By.xpath("//input[@id='ifscCode-0']");
	By ifsc1 = By.xpath("//input[@id='ifscCode-1']");

	By fetchBtn = By.xpath("//button[text()='Fetch Details']");
	By updateBtn = By.xpath("//button[text()='Update Details']");
	
	By mobile0 = By.xpath("//input[@id='mobileNumberLinkedToAccount-0']");
	By mobile1 = By.xpath("//input[@id='mobileNumberLinkedToAccount-1']");

	By accountType = By.xpath("//div[contains(text(),'Select')]");
	By typeOption = By.xpath("//div[@role='option']");
	By bankName0 = By.xpath("//input[@id='bankName-0']");
	By bankName1 = By.xpath("//input[@id='bankName-1']");

	By branch0 = By.xpath("//input[@id='branchName-0']");
	By branch1 = By.xpath("//input[@id='branchName-1']");

	By branchAddress0 = By.xpath("//input[@id='branchAddress-0']");
	By branchAddress1 = By.xpath("//input[@id='branchAddress-1']");

	By accHolder0 = By.xpath("//input[@id='accountHolderName-0']");
	By accHolder1 = By.xpath("//input[@id='accountHolderName-1']");

	By addAccountBtn = By.xpath("//button[text()='Add Bank Account']");
	By settlementChk = By.xpath("//button[@id='useAsSettlementAccount-1']");
	By saveContinue = By.xpath("//p[@class='text-base font-medium leading-5.25 text-white ']");
	By accTypeDropdown0 =By.xpath("(//button[@role='combobox'])[2]");
	By accTypeDropdown1 =By.xpath("(//button[@role='combobox'])[4]");

	By addAccStatementBtn0 = By.xpath("(//button[normalize-space()='Add Account Statement'])[1]");
	By addAccStatementBtn1 = By.xpath("(//button[normalize-space()='Add Account Statement'])[2]");

	By uploadInput = By.xpath("//input[@type='file']");
	By accStatementYearDropdown =By.xpath("//div[@class='p-6']//div//div//button[@role='combobox']");
	By successMsg = By.xpath("//div[contains(text(),'uploaded successfully')]");
	By submitBtn = By.xpath("//button[normalize-space()='Submit']");
	By ifscErrorLocator = By.xpath("//p[contains(@class,'error')]");
	public void enterAccountNumber_0(String num) {
		try {
			WebElement accountNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(accNum0));
			accountNumber.clear();
			accountNumber.sendKeys(num);

			ExtentManager.getTest().pass("Entered Account Number: " + num);
			System.out.println("Account number entered");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to enter account number. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void enterAccountNumber_1(String num) {
		try {
			WebElement accountNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(accNum1));
			accountNumber.clear();
			accountNumber.sendKeys(num);

			ExtentManager.getTest().pass("Entered Account Number: " + num);
			System.out.println("Account number entered");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to enter account number. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void enterIFSC_0(String code) {
		try {
			WebElement ifscField = wait.until(ExpectedConditions.visibilityOfElementLocated(ifsc0));
			ifscField.clear();
			ifscField.sendKeys(code);

			ExtentManager.getTest().pass("Entered IFSC Code: " + code);
			System.out.println("IFSC code entered");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to enter IFSC. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void enterIFSC_1(String code) {
		try {
			WebElement ifscField = wait.until(ExpectedConditions.visibilityOfElementLocated(ifsc1));
			ifscField.clear();
			ifscField.sendKeys(code);

			ExtentManager.getTest().pass("Entered IFSC Code: " + code);
			System.out.println("IFSC code entered");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to enter IFSC. ERROR: " + e.getMessage());
			throw e;
		}
	}

	
	public boolean isFetchEnabled() {
		try {
			boolean enabled = wait.until(ExpectedConditions.visibilityOfElementLocated(fetchBtn)).isEnabled();
			ExtentManager.getTest().info("Fetch button enabled: " + enabled);
			return enabled;

		} catch (Exception e) {
			ExtentManager.getTest().fail("Unable to check Fetch button state. ERROR: " + e.getMessage());
			return false;
		}
	}

	public void clickFetch() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(fetchBtn)).click();
			ExtentManager.getTest().pass("Clicked Fetch Details button");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to click Fetch Details. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void selectAccountType_0(String type) {
		// Click the dropdown button (the visible element)
				WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(accTypeDropdown0));
				dropdownTrigger.click();
				System.out.println("Account Type Dropdown clicked");
				// Wait for dropdown options to appear
				By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", type));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + type);
			ExtentManager.getTest().fail("Account type not found: " + type);

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed selecting account type. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void selectAccountType_1(String type) {
		// Click the dropdown button (the visible element)
				WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(accTypeDropdown1));
				dropdownTrigger.click();
				System.out.println("Account Type Dropdown clicked");
				// Wait for dropdown options to appear
				By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", type));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + type);
			ExtentManager.getTest().fail("Account type not found: " + type);

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed selecting account type. ERROR: " + e.getMessage());
			throw e;
		}
	}

	
	public void fillMissingFields_0(String bank, String br, String addr, String mobileNum, String accHolderName) {
		try {
			if (driver.findElement(bankName0).getAttribute("value").isEmpty())
				driver.findElement(bankName0).sendKeys(bank);

			if (driver.findElement(branch0).getAttribute("value").isEmpty())
				driver.findElement(branch0).sendKeys(br);

			if (driver.findElement(branchAddress0).getAttribute("value").isEmpty())
				driver.findElement(branchAddress0).sendKeys(addr);

			if (driver.findElement(mobile0).getAttribute("value").isEmpty())
				driver.findElement(mobile0).sendKeys(mobileNum);
			
			if (driver.findElement(accHolder0).getAttribute("value").isEmpty())
				driver.findElement(accHolder0).sendKeys(accHolderName);

			ExtentManager.getTest().pass("Filled missing details: Bank, Branch, Address, Mobile");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to fill missing fields. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void fillMissingFields_1(String bank, String br, String addr, String mobileNum, String accHolderName) {
		try {
			if (driver.findElement(bankName1).getAttribute("value").isEmpty())
				driver.findElement(bankName1).sendKeys(bank);

			if (driver.findElement(branch1).getAttribute("value").isEmpty())
				driver.findElement(branch1).sendKeys(br);

			if (driver.findElement(branchAddress1).getAttribute("value").isEmpty())
				driver.findElement(branchAddress1).sendKeys(addr);

			if (driver.findElement(mobile1).getAttribute("value").isEmpty())
				driver.findElement(mobile1).sendKeys(mobileNum);
			
			if (driver.findElement(accHolder1).getAttribute("value").isEmpty())
				driver.findElement(accHolder1).sendKeys(accHolderName);

			ExtentManager.getTest().pass("Filled missing details: Bank, Branch, Address, Mobile");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to fill missing fields. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void addAccountStatement_0() {
		WebElement clickAddStatementButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(addAccStatementBtn0));
		clickAddStatementButton.click();
		
	}
	public void addAccountStatement_1() {
		WebElement clickAddStatementButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(addAccStatementBtn1));
		clickAddStatementButton.click();
		
	}
	public void selectStatementYear(String statementYear) {
		WebElement selectYearDropdown = wait
				.until(ExpectedConditions.visibilityOfElementLocated(accStatementYearDropdown));
		selectYearDropdown.click();
		By dropdownOption = By
				.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", statementYear));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + statementYear);
			ExtentManager.getTest().info("Selected statement Year: " + statementYear);

		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", statementYear))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + statementYear);
		}

	}

	
	
	public void uploadFile(String filePath) throws InterruptedException {
		File file = new File(filePath);

		// 🔹 Added: Print the absolute path for debugging
		System.out.println("Attempting to upload file: " + file.getAbsolutePath());

		// 🔹 Added: Validate existence
		if (!file.exists()) {
			throw new RuntimeException("File not found at path: " + file.getAbsolutePath());
		}

		// 🔹 Added: Explicit wait for the upload input
		WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(uploadInput));

		// 🔹 Added: Send absolute path to input
		fileInput.sendKeys(file.getAbsolutePath());
		Thread.sleep(4000);
		System.out.println("File successfully sent to input: " + file.getName());
	}

	public boolean isUploadSuccess() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}
	
	public void clickUpload() {
		wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
	}
	
	public void markSettlement() {
		try {
			WebElement chk = driver.findElement(settlementChk);
			chk.click();
//			if (!chk.isSelected())
//				chk.click();

			ExtentManager.getTest().pass("Marked settlement checkbox");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to mark settlement checkbox. ERROR: " + e.getMessage());
			throw e;
		}
	}
	public String getIFSCErrMsg() {
	    return driver.findElement(ifscErrorLocator).getText();
	}

	public void clickAddBankAccount() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(addAccountBtn)).click();
			ExtentManager.getTest().pass("Clicked Add Bank Account");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to click Add Bank Account. ERROR: " + e.getMessage());
			throw e;
		}
	}

	public void clickSaveAndContinue() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(saveContinue)).click();
			ExtentManager.getTest().pass("Clicked Save and Continue");

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to click Save and Continue. ERROR: " + e.getMessage());
			throw e;
		}
	}
}
