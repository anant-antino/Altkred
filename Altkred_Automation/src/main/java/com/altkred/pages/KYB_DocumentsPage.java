package com.altkred.pages;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.altkred.utils.ExtentManager;

public class KYB_DocumentsPage {
	private WebDriver driver;
	private WebDriverWait wait;

	private By requiredFieldValidationMessages = By
			.cssSelector("p[class='text-sm font-regular leading-5.25 text-neutral-100 !text-error-100 mb-[24px]']");
	private By addIndentityProofButtonLocator = By.xpath("(//button[normalize-space()='Add Identity Proof'])[1]");
	private By addAddressProofButtonLocator = By.xpath("(//button[normalize-space()='Add Address Proof'])[1]");
	private By addCretificateProofButtonLocator = By.xpath("//button[normalize-space()='Add Entity Certificate']");
	
	private By identityProofDropdown = By.xpath("(//button[@role='combobox'])[1]");
	private By uploadInput = By.xpath("//input[@type='file']");
	private By uploadBtn = By.xpath(".//p[normalize-space()='Upload']");
	private By errorMessage = By.xpath("//p[contains(@class,'error')]");
	private By successMsg = By.xpath("//div[contains(text(),'uploaded successfully')]");
	private By clickUploadFile = By.xpath("//label[@for='file-upload']");

	public KYB_DocumentsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

	public int getRequiredFieldValidationCount() {
		// Use a short wait for non-existence, as we are counting currently visible
		// messages
		try {
			List<WebElement> messages1 = driver.findElements(requiredFieldValidationMessages);
			System.out.println(messages1.size());
			return messages1.size();
		} catch (NoSuchElementException e) {
			return 0;
		}
	}

	public void clickAddIdentityProof() throws InterruptedException {
		Thread.sleep(3000);
		WebElement addIndentityProofButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(addIndentityProofButtonLocator));
		addIndentityProofButton.click();
	}
	
	public void clickAddAddressProof() throws InterruptedException {
		Thread.sleep(3000);
		WebElement addAddressProofButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(addAddressProofButtonLocator));
		addAddressProofButton.click();
	}
	public void clickAddCertificateProof() throws InterruptedException {
		Thread.sleep(3000);
		WebElement addcertificateProofButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(addCretificateProofButtonLocator));
		addcertificateProofButton.click();
	}

	public boolean isDocumentTypePresent(String docName) {
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", docName));

		if (docName.equalsIgnoreCase(dropdownOption.toString())) {
			return true;
		}

		return false;
	}

	public void clickdropdown() {
		WebElement clickIndentityProof = wait
				.until(ExpectedConditions.visibilityOfElementLocated(identityProofDropdown));
		clickIndentityProof.click();
		System.out.println("Identity Proof Dropdown clicked");

	}
	

	public void selectIdentityProof(String IndentityProof) {
		By dropdownOption = By
				.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", IndentityProof));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + IndentityProof);
			ExtentManager.getTest().info("Selected Identity Proof: " + IndentityProof);

		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", IndentityProof))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + IndentityProof);
		}

	}

	
	public void selectAddressProof(String AddressProof) {
		By dropdownOption = By
				.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", AddressProof));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + AddressProof);
			ExtentManager.getTest().info("Selected Identity Proof: " + AddressProof);

		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", AddressProof))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + AddressProof);
		}

	}
	
	public void selectEntityCertificate(String EntityCertificate) {
		By dropdownOption = By
				.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", EntityCertificate));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + EntityCertificate);
			ExtentManager.getTest().info("Selected Identity Proof: " + EntityCertificate);

		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", EntityCertificate))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + EntityCertificate);
		}

	}

	public void uploadFile(String filePath) throws InterruptedException {
		File file = new File(filePath);

		// 🔹 Added: Print the absolute path for debugging
		System.out.println("Attempting to upload file: " + file.getAbsolutePath());

		// 🔹 Added: Validate existence
		if (!file.exists()) {
			throw new RuntimeException("❌ File not found at path: " + file.getAbsolutePath());
		}

		// 🔹 Added: Explicit wait for the upload input
		WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(uploadInput));

		// 🔹 Added: Send absolute path to input
		fileInput.sendKeys(file.getAbsolutePath());
		Thread.sleep(4000);
		System.out.println("✅ File successfully sent to input: " + file.getName());
	}

	public boolean isUploadSuccess() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public void clickUpload() {
		wait.until(ExpectedConditions.elementToBeClickable(uploadBtn)).click();
	}

	public boolean isErrorVisibleForIdentityProof() {
		try {
			WebElement errorMsg = driver.findElement(By.xpath("//p[contains(text(),'Please upload')][1]"));
			return errorMsg.isDisplayed();
		} catch (NoSuchElementException e) {
			// If not found, it means the error message is gone — which is what we want
			return false;
		}
	}

	public String getErrorMessage() {
		try {
			System.out.println(driver.findElement(errorMessage).getText());
			return driver.findElement(errorMessage).getText();
		} catch (NoSuchElementException e) {
			return null;
		}

	}

}
