package com.altkred.pages;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.altkred.utils.ExtentManager;
import com.altkred.utils.WaitUtils;

public class RepresentativeDesignatedAuthoritiesPage {
	private WebDriver driver;
	private WebDriverWait wait;

	public RepresentativeDesignatedAuthoritiesPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
	}

	// MAIN BUTTON
		private By addRepresentativeBtn = By.xpath("(//div[@class='flex flex-col items-center justify-center'])[2]");

		// POPUP ELEMENTS
		private By cinDropdown = By.xpath(
				"(//button[@class=\"data-[placeholder]:text-muted-foreground [&_svg:not([class*='text-'])]:text-muted-foreground focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:bg-input/30 dark:hover:bg-input/50 flex items-center justify-between gap-2 rounded-md border bg-transparent px-3 py-2 text-sm whitespace-nowrap transition-[color,box-shadow] outline-none disabled:cursor-not-allowed data-[size=default]:h-10 data-[size=sm]:h-8 *:data-[slot=select-value]:line-clamp-1 *:data-[slot=select-value]:flex *:data-[slot=select-value]:items-center *:data-[slot=select-value]:gap-2 [&_svg]:pointer-events-none [&_svg]:shrink-0 [&_svg:not([class*='size-'])]:size-4 w-32 focus-visible:ring-0 border-border-20 font-medium shadow-none disabled:bg-neutral-5 disabled:opacity-100 disabled:border-neutral-200 disabled:text-neutral-500\"])[1]");
		private By cinInput = By.xpath("(//input[@placeholder='Enter CIN number'])[1]");
		private By fetchDetailsBtn = By.xpath("//button[normalize-space()='Fetch Details']");

		private By directorNameDropdown = By.xpath("(//button[@role='combobox'])[2]");

		private By fullName = By.xpath("//input[@placeholder='Enter Full Name']");
		private By email = By.xpath("//input[@placeholder='Enter email address']");
		private By gender = By.xpath("(//button[@role='combobox'])[3]");
		private By dateInputField = By.xpath(
				"(//button[@class=\"inline-flex items-center justify-center gap-2 whitespace-nowrap rounded-md text-sm font-medium transition-all disabled:pointer-events-none disabled:opacity-50 [&_svg]:pointer-events-none [&_svg:not([class*='size-'])]:size-4 shrink-0 [&_svg]:shrink-0 outline-none focus-visible:border-ring focus-visible:ring-ring/50 focus-visible:ring-[3px] aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive hover:bg-accent hover:text-accent-foreground dark:hover:bg-accent/50 px-4 py-2 has-[>svg]:px-3 absolute top-1/2 right-2 size-6 -translate-y-1/2\"])[1]");
		private By mobile = By.xpath("//input[contains(@placeholder,'mobile number')]");
		private By telephone = By.xpath("//input[contains(@placeholder,'10-digit number')]");

		private By designation = By.xpath("(//button[@role='combobox'])[5]");
		private By otherDesignation = By.xpath("//input[contains(@id,'otherDesignation')]");

		private By fax = By.xpath("//input[contains(@placeholder,'Fax')]");

		//Contact details locator
		private By address1= By.xpath("(//input[@id='addressLine1'])[1]");
		private By country = By.xpath("(//button[@role='combobox'])[6]");
		private By state =By.xpath("(//button[@role='combobox'])[7]");
		private By city = By.xpath("(//button[@role='combobox'])[8]");
		private By pincode = By.xpath("(//input[@id='areaCode'])[1]");
		
		//KYC documents
		private By idProof = By.xpath("(//button[@role='combobox'])[9]");
		private By addProof = By.xpath("(//button[@role='combobox'])[10]");
		private By saveBtn = By.xpath("//button[contains(text(),'Save')]");
		private By errorMsg = By.xpath("//p[contains(@class,'text-red')]");
		private By IdNumber = By.xpath("(//input[@id='identityIdNumber'])[1]");
		private By otpMobilelocator = By.xpath("(//input[@type='text'])[1]");
		private By otpEmaillocator = By.xpath("(//input[@type='text'])[7]");
		private By submitButtonLocator = By.xpath("(//button[normalize-space()='Submit'])[1]");

		// ACTIONS
		public void clickAddRepresentative() {

		    By locator = addRepresentativeBtn;  // Correct locator

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		    WebElement element;

		    try {
		        // Wait until element is present
		        element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		     // Wait until visible
		        element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

//		        // Scroll into center viewport
//		        ((JavascriptExecutor) driver)
//		                .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

		        
		        // Wait until clickable
		        element = wait.until(ExpectedConditions.elementToBeClickable(locator));

		        // Click
		        element.click();

		        ExtentManager.getTest().pass("Add Representative button clicked");

		    } catch (StaleElementReferenceException ex) {

		        // Retry once if element went stale
		        element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		        element.click();
		        ExtentManager.getTest().pass("Add Representative button clicked (after retry)");
		    }
		}


		public void selectCinType(String type) {
			WebElement cinID = WaitUtils.waitForElement(driver, cinDropdown);
			cinID.click();
			By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", type));
			WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
			option.click();
			ExtentManager.getTest().pass("CIN option is selected");

		}

		public void enterCin(String cin) {
			WaitUtils.waitForElement(driver, cinInput).sendKeys(cin);
			ExtentManager.getTest().pass("CIN number is entered");

		}

		public void clickFetchDetails() {
			WaitUtils.waitForElement(driver, fetchDetailsBtn).click();
			ExtentManager.getTest().pass("Fetch Details button is clicked");

		}

		public void selectDirector(String director) {
			WebElement directorName = WaitUtils.waitForElement(driver, directorNameDropdown);
			directorName.click();
			By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", director));
			WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
			option.click();
			ExtentManager.getTest().pass("Selected the directory from dromdown");

		}

		public void fillMissingField(String daFullName, String daEmail, String daGender) {
			try {
				if (driver.findElement(fullName).getAttribute("value").isEmpty())
					WaitUtils.waitForElement(driver, fullName).sendKeys(daFullName);

				if (driver.findElement(email).getAttribute("value").isEmpty())
					WaitUtils.waitForElement(driver, email).sendKeys(daEmail);

				if (driver.findElement(gender).getAttribute("value").isEmpty()) {
					WebElement s = WaitUtils.waitForElement(driver, gender);
					s.click();
					By dropdownOption = By
							.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", daGender));
					WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
					option.click();

				}

				ExtentManager.getTest().pass("Entered: Full Name, Email, Gender");

			} catch (Exception e) {
				ExtentManager.getTest().fail("Failed fields. ERROR: " + e.getMessage());
				throw e;
			}
		}

		public void selectDOB_Above18() throws InterruptedException {
			// 1. Click date of birth field to open date picker
			WebElement selectDOB = WaitUtils.waitForElement(driver, dateInputField);
			selectDOB.click();
			// 2. Calculate DOB for 18+ years
			LocalDate today = LocalDate.now();
			LocalDate dob18 = today.minusYears(18);

			int targetYear = dob18.getYear();
			int targetMonth = dob18.getMonthValue(); // 1-12
			int targetDay = dob18.getDayOfMonth();
			System.err.println(targetMonth - 1 + " " + targetDay);

			// 3. Locate calendar controls
			WebElement yearDropdown = driver.findElement(By.xpath("(//select[@aria-label='Choose the Year'])[1]"));
			WebElement monthDropdown = driver.findElement(By.xpath("(//select[@aria-label='Choose the Month'])[1]"));

			// 4. Select Year
			yearDropdown.click();
			Thread.sleep(3000);

			Select yearSelect = new Select(yearDropdown);
			yearSelect.selectByVisibleText(String.valueOf(targetYear));

			// 5. Select Month
//	        monthDropdown.click();
//	        Thread.sleep(3000);
	//
//	        Select monthSelect = new Select(monthDropdown);
//	        monthSelect.selectByIndex(targetMonth); // Months start from 0
//	        monthDropdown.click();
////	        
////	        // 6. Select Day
			Thread.sleep(3000);

			driver.findElement(By.xpath("//button[normalize-space()='" + targetDay + "']")).click();
			ExtentManager.getTest().pass("Selected DOB");

		}

		public void enterMobile(String number) {
			WaitUtils.waitForElement(driver, mobile).sendKeys(number);
			ExtentManager.getTest().pass("Entered Mobile number");

		}

		public void enterTelephone(String number) {
			WaitUtils.waitForElement(driver, telephone).sendKeys(number);
		}

		public void selectDesignation(String text) {
			WebElement dropdown = WaitUtils.waitForElement(driver, designation);
			dropdown.click();

			// 2. Build XPath for the option
			By option = By.xpath("//div[@role='option' and normalize-space()='" + text + "']");

			// 3. Wait and click the option
			WebElement opt = WaitUtils.waitForElement(driver, option);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", opt);
			opt.click();

			ExtentManager.getTest().pass("Selected Designation");

		}

		public void enterOtherDesignation(String text) {
			WaitUtils.waitForElement(driver, otherDesignation).sendKeys(text);
		}

		public void enterFax(String number) {
			WaitUtils.waitForElement(driver, fax).sendKeys(number);
		}

		// Contact details

		public void address1(String add) {
			WaitUtils.waitForElement(driver, address1).sendKeys(add);

		}

		public void country(String countryContact) {
			WebElement s = WaitUtils.waitForElement(driver, country);
			s.click();
			By dropdownOption = By
					.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", countryContact));
			WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
			option.click();
		}

		public void state(String stateContact) {
			WebElement s = WaitUtils.waitForElement(driver, state);
			s.click();
			By dropdownOption = By
					.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", stateContact));
			WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
			option.click();
		}

		public void city(String cityContact) {
			WebElement s = WaitUtils.waitForElement(driver, city);
			s.click();
			By dropdownOption = By
					.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", cityContact));
			WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
			option.click();
		}

		public void pincode(String pincodeContact) {
			WaitUtils.waitForElement(driver, pincode).sendKeys(pincodeContact);

		}
		
		//KYC Documents
		public void identityProof(String IDproof) {
			WebElement s = WaitUtils.waitForElement(driver, idProof);
			s.click();
			By dropdownOption = By
					.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", IDproof));
			WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
			option.click();
		}
		
		public void addressProof(String addresspProof) {
			WebElement s = WaitUtils.waitForElement(driver, addProof);
			s.click();
			By dropdownOption = By
					.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", addresspProof));
			WebElement option = WaitUtils.waitForElement(driver, dropdownOption);
			option.click();
		}

		public void IDnumber(String idNumber) {
			WaitUtils.waitForElement(driver, IdNumber).sendKeys(idNumber);

		}

		public void clickSave() {
			WaitUtils.waitForElement(driver, saveBtn).click();
		}
		
		 public boolean isSaveButtonEnabled() {
		        try {
		            WebElement button = driver.findElement(saveBtn);
		            return button.isEnabled();
		        } catch (Exception e) {
		            System.out.println("Save button not found: " + e.getMessage());
		            return false;
		        }
		    }

		public void uploadIdProof(String filePath) {
	    File file = new File(filePath);

	    if (!file.exists()) {
	        throw new RuntimeException("File not found: " + file.getAbsolutePath());
	    }

	    WebElement uploadBtn = driver.findElement(By.xpath("//button[contains(.,'Upload Document')]"));
	    WebElement hiddenInput = driver.findElement(By.xpath("//input[@type='file' and @class='hidden']"));

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Step 1 → Make hidden input visible so Selenium can interact
	    js.executeScript("arguments[0].style.display='block'; arguments[0].style.visibility='visible';", hiddenInput);

	    // Step 2 → Send the file
	    hiddenInput.sendKeys(file.getAbsolutePath());
	    System.out.println("File attached: " + file.getAbsolutePath());

	    // Step 3 → Dispatch the change event (VERY IMPORTANT)
//	    js.executeScript(
//	        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", 
//	        hiddenInput
//	    );

	    // Step 4 → Wait until the file name or icon appears in UI
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//*[contains(text(),'Uploaded') or contains(text(),'file') or contains(@class,'uploaded')]")
	        ));
	        System.out.println("UI updated — file visible.");
	    } catch (Exception e) {
	        throw new RuntimeException("❌ File sent, but UI did not update. Upload is NOT accepted.");
	    }
	}
		
		public void uploadAddProof(String filePath) throws InterruptedException {

		    File file = new File(filePath);
		    if (!file.exists()) {
		        throw new RuntimeException("File not found: " + file.getAbsolutePath());
		    }

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		    JavascriptExecutor js = (JavascriptExecutor) driver;

		    int attempts = 0;

		    while (attempts < 3) {
		        try {

		            // 1. Always re-find upload button
		            WebElement uploadBtn = wait.until(ExpectedConditions.elementToBeClickable(
		                    By.xpath("(//button[@type='button'][normalize-space()='Upload Document'])[2]"))
		            );
//		            uploadBtn.click();

		            // 2. Always re-find file input AFTER popup loads
		            WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(
		                    By.xpath("(//button[normalize-space()='Upload Document'])[2]/preceding-sibling::input[@type='file']")
		            ));

		            // 3. Make file input visible
//		            js.executeScript(
//		                "arguments[0].style.display='block'; arguments[0].style.visibility='visible'; " +
//		                "arguments[0].style.opacity='1'; arguments[0].style.position='relative'; arguments[0].style.zIndex='9999';",
//		                fileInput
//		            );

		            // 4. Upload file
		            fileInput.sendKeys(file.getAbsolutePath());

		            Thread.sleep(500); // IMPORTANT: Give React time to re-render

		            // ❗5. Re-fetch input AGAIN (React recreated the node)
		            WebElement freshInput = driver.findElement(
		                By.xpath("(//button[normalize-space()='Upload Document'])[2]/preceding-sibling::input[@type='file']")
		            );

		            // 6. Fire change event on the FRESH element (NOT stale one)
//		            js.executeScript(
//		                "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
//		                "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
//		                freshInput
//		            );

		            // 7. Wait for UI confirmation
		            wait.until(ExpectedConditions.or(
		                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Uploaded')]")),
		                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'.pdf')]"))
		            ));

		            System.out.println("Upload successful!");
		            return;

		        } catch (StaleElementReferenceException ex) {
		            System.out.println("Stale detected, retry: " + attempts);
		            attempts++;
		            Thread.sleep(300);
		        } catch (Exception ex) {
		            ex.printStackTrace();
		            attempts++;
		        }
		    }

		    throw new RuntimeException("Upload failed even after retries.");
		}
		

		public void enterMobileOtp() throws InterruptedException {
			System.out.println("Mobile OTP");
			Thread.sleep(3000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			JavascriptExecutor js = (JavascriptExecutor) driver;
//			WebElement crossButtonClick = wait.until(ExpectedConditions.elementToBeClickable(crossButton));
//			crossButtonClick.click();
//			System.out.println("click");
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

		public void submitOTP() throws InterruptedException {
			WebElement submitClick = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
			submitClick.click();
			System.out.println("Submit clicked");
			Thread.sleep(1000);
		}


		public boolean isErrorDisplayed() {
			try {
				return driver.findElement(errorMsg).isDisplayed();
			} catch (Exception e) {
				return false;
			}
		}
}
