package com.altkred.pages;

import com.altkred.utils.ExtentManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.DataInput;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class EntityDetailsPage {
	private WebDriver driver;
	private WebDriverWait wait;

	// ===== Locators =====
	private By crossButton = By.cssSelector("button.Toastify__close-button--light");
	private By entityName = By.xpath("//input[@id='entityName']");
	private By accountTypeDropdown = By.xpath("(//button[@role='combobox'])[2]");
	private By accountTypeOptions = By.xpath("(//select[@aria-hidden='true'])[2]");
	private By dateField = By.xpath(
			"//button[@class=\"inline-flex items-center justify-center gap-2 whitespace-nowrap rounded-md text-sm font-medium transition-all disabled:pointer-events-none disabled:opacity-50 [&_svg]:pointer-events-none [&_svg:not([class*='size-'])]:size-4 shrink-0 [&_svg]:shrink-0 outline-none focus-visible:border-ring focus-visible:ring-ring/50 focus-visible:ring-[3px] aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive hover:bg-accent hover:text-accent-foreground dark:hover:bg-accent/50 px-4 py-2 has-[>svg]:px-3 absolute top-1/2 right-2 size-6 -translate-y-1/2\"]");
	private By calendarButton = By.xpath("//button[@type='button' and @aria-haspopup='dialog']");

	private By entityTypeDropdown = By.xpath("//label[contains(text(),'Entity Type')]/following::button[1]");
	private By parentEntityName = By.id("parentEntityName");
	private By incorporationDate = By.xpath("//input[@type='date' or contains(@placeholder,'Date')]");
	private By natureOfBusinessDropdown = By
			.xpath("//label[contains(text(),'Nature of Business')]/following::button[1]");
	private By productTypeDropdown = By.xpath("//label[contains(text(),'Product Type')]/following::button[1]");
	private By activityDescription = By.xpath("//textarea[@placeholder='Add any specific activity details']");
	private By fetchDetailsButton = By.xpath("//button[contains(text(),'Fetch Details')]");
	private By saveAndContinueButton = By.xpath("//p[@class='text-base font-medium leading-5.25 text-white ']");

	// ===== Identity ID Section =====
	private By identityTypeDropdowns = By
			.xpath("//div[@class='identity-section']//select[contains(@id,'identityType')]");
	private By identityNumberInputs = By
			.xpath("//div[@class='identity-section']//input[contains(@id,'identityNumber')]");
	private By addIdentityButton = By.xpath("//button[contains(.,'Add Identity ID')]");

	private By monthSelect = By.xpath("//select[@aria-label='Choose the Month']/parent::span");
	private By yearSelect = By.xpath("//select[@aria-label='Choose the Year']/parent::span");

	private By activityDescriptionInput = By.xpath("//input[@id='activityDetails']");
	private By addEntityIdButton = By.xpath("//button[normalize-space()='Add Entity ID']");
	private By identityIdContainers = By.xpath("//button[@class=\"data-[placeholder]:text-muted-foreground [&_svg:not([class*='text-'])]:text-muted-foreground focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:bg-input/30 dark:hover:bg-input/50 flex items-center justify-between gap-2 rounded-md border px-3 py-2 whitespace-nowrap shadow-xs transition-[color,box-shadow] outline-none disabled:cursor-not-allowed disabled:opacity-50 data-[size=default]:h-9 data-[size=sm]:h-8 *:data-[slot=select-value]:line-clamp-1 *:data-[slot=select-value]:flex *:data-[slot=select-value]:items-center *:data-[slot=select-value]:gap-2 [&_svg]:pointer-events-none [&_svg]:shrink-0 [&_svg:not([class*='size-'])]:size-4 focus-visible:ring-0 border-border-20 w-[200px] bg-white cursor-pointer !font-regular !text-neutral-100 ! text-sm\"]");
// private By saveAndContinueButton = By.xpath("//button[contains(.,'Save and Continue')]");
	private By requiredFieldValidationMessages1 = By.cssSelector("p[class='text-error-100 text-sm mt-1']");
	private By requiredFieldValidationMessages2 = By
			.cssSelector("p[class='text-sm font-regular leading-5.25 text-neutral-100 !text-error-100 mt-1']");
	private By requiredFieldValidationMessages3 = By.cssSelector("p[class=\"text-error-100 text-sm px-1\"]");
	private By errorMessageLocator = By
			.xpath("//*[contains(text(),'Invalid') or contains(text(),'required') or contains(text(),'format')]");

	public EntityDetailsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	// ===== Actions =====
	public void enterEntityName(String name) throws InterruptedException {
		try {
			WebElement crossButtonClick = wait.until(ExpectedConditions.elementToBeClickable(crossButton));
			crossButtonClick.click();
		} catch (Exception e) {
			System.out.println(e);
		}

		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entityName));
		field.clear();
//		Thread.sleep(2000);
		field.sendKeys(name);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + name);
	}

	public void selectAccountType(String optionText) {
		// Click the dropdown button (the visible element)
		WebElement dropdownTrigger = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@role='combobox'])[2]")));
		dropdownTrigger.click();
		System.out.println("Account Type Dropdown clicked");

		// Wait for dropdown options to appear
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", optionText));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + optionText);
			ExtentManager.getTest().info("Selected Account Type: " + optionText);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", optionText))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + optionText);
		}
	}

	public void selectEntityType(String optionText) throws InterruptedException {
//		Thread.sleep(2000); // wait for page load or dropdown to be interactable

		// 1. Click the dropdown trigger button
		WebElement dropdownTrigger = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@role='combobox'])[3]")));
		dropdownTrigger.click();
		System.out.println("Entity Type Dropdown clicked");

		// 2. Wait for the options to be visible in the portal and click the desired
		// option
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", optionText));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + optionText);
			ExtentManager.getTest().info("Selected Entity Type: " + optionText);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options elsewhere
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", optionText))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + optionText);
		}
	}

	public void enterParentEntityName(String parent) throws InterruptedException {
		Thread.sleep(2000);
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(parentEntityName));
		field.clear();
		field.sendKeys(parent);
		System.out.println("Parent Entity Name Entered");
		ExtentManager.getTest().info("Entered Parent Entity Name: " + parent);
	}

	public void setDateOfIncorporation(String dateValue) {
		try {
			// Step 1: Parse the date from config (format: dd/MM/yyyy)
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate targetDate = LocalDate.parse(dateValue, formatter);

			int day = targetDate.getDayOfMonth(); // 15
			int month = targetDate.getMonthValue(); // 9
			int year = targetDate.getYear(); // 2020
			String monthName = targetDate.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH); // Sep

			System.out.println("Selecting date: " + day + " " + monthName + " " + year);

			// Step 2: Click on date field to open the calendar
			WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(dateField));
			dateInput.click();

			// Step 3: Click month dropdown and select month
			// Define locators separately
			By monthDropdownLocator = By.xpath("//select[@aria-label='Choose the Month']");
			By monthOptionLocator = By.xpath("//div[contains(@role,'option')]'" + month + "']");

			// Use wait.until with the locators
			WebElement monthDropdown = wait.until(ExpectedConditions.elementToBeClickable(monthSelect));
			monthDropdown.click();

			List<WebElement> monthOptions = driver
					.findElements(By.xpath("//select[@aria-label='Choose the Month']/option"));
			for (WebElement month1 : monthOptions) {
				System.out.println(month1.getText());
				if (month1.getText().equals(year)) {
					month1.click();
					System.out.println("Selected month: " + month1.getText());
					break;
				}
			}

//	        WebElement monthOption = wait.until(ExpectedConditions.elementToBeClickable(monthOptionLocator));
////	        Thread.sleep(3000);
////	        monthOption.click();
//	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", monthOption);

			// Step 4: Click year dropdown and select year
			// Define locators separately
			By yearDropdownLocator = By.xpath("//button[contains(@aria-label, 'Year')]");
			By yearOptionLocator = By.xpath("//div[contains(@role,'option')]//span[normalize-space()='" + year + "']");
			Thread.sleep(2000);
			// Use wait.until with the locators
			WebElement yearDropdown = wait.until(ExpectedConditions.elementToBeClickable(yearSelect));
			yearDropdown.click();

			List<WebElement> yearOptions = driver
					.findElements(By.xpath("//select[@aria-label='Choose the Year']/option"));
			for (WebElement month1 : monthOptions) {
				System.out.println(month1.getText());
				if (month1.getText().equals(month)) {
					month1.click();
					System.out.println("Selected month: " + month1.getText());
					break;
				}
			}

//	        WebElement yearOption = wait.until(ExpectedConditions.elementToBeClickable(yearOptionLocator));
//	        yearOption.click();

			// Step 5: Select the day
			// Define locator separately
			By dayButtonLocator = By.xpath("//table//button[normalize-space()='" + day + "']");

			// Use wait.until with the locator
			WebElement dayButton = wait.until(ExpectedConditions.elementToBeClickable(dayButtonLocator));
			dayButton.click();

			// Step 6: Log / report
			ExtentManager.getTest().info("Selected Date: " + dateValue);
			System.out.println("✅ Date selected successfully: " + dateValue);

		} catch (Exception e) {
			ExtentManager.getTest().fail("Failed to select date: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Date selection failed for: " + dateValue, e);
		}
	}


	public void selectIndustry(String optionText) throws InterruptedException {
		Thread.sleep(10000); // wait for page load or dropdown to be interactable

		// 1. Click the dropdown trigger button
		WebElement dropdownTrigger = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@role='combobox'])[4]")));
		dropdownTrigger.click();
		System.out.println("Industry Dropdown clicked");

		// 2. Wait for the options to be visible in the portal and click the desired
		// option
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", optionText));

		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + optionText);
			ExtentManager.getTest().info("Selected Industry : " + optionText);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options elsewhere
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", optionText))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + optionText);
		}
	}

	public void selectNatureOfBusiness(String... options) throws InterruptedException {
//		Thread.sleep(11000);
		By natureOfBusinessBtn = By.xpath("(//button[@type='button'])[7]");
//		selectMultiOptionFromRadixDropdown(natureOfBusinessBtn, options, "Nature of Business");
//		System.out.println(options);
		int maxRetries = 0; // Number of times to retry the full selection process
		int attempt = 0;
		boolean success = false;

		while (attempt == maxRetries) {
			attempt++;
			try {
				System.out.println("Attempt " + attempt + " to select Product Type options...");
				selectMultiOptionFromRadixDropdown(natureOfBusinessBtn, options, "Nature of Buisness");
				success = true;
				break;
			} catch (StaleElementReferenceException e) {
				System.out.println("StaleElementReferenceException on attempt " + attempt
						+ " while selecting Product Type dropdown");
				if (attempt == maxRetries) {
					System.out.println(
							"Failed after " + maxRetries + " attempts due to stale element: " + e.getMessage());
					ExtentManager.getTest().fail(
							"Failed to select Product Type after " + maxRetries + " retries due to stale element.");
					throw e; // rethrow after all retries
				} if (success) {
	                success = true;
	                System.out.println("All options selected successfully.");
	                break; // exit the loop
	            } else {
	                System.out.println("Not all options were selected, retrying...");
	                Thread.sleep(500);
	            }
			} catch (Exception e) {
				System.out.println(
						"Exception on attempt " + attempt + " while selecting Product Type: " + e.getMessage());
				if (attempt == maxRetries) {
					System.out.println("Failed to select Product Type after " + maxRetries + " attempts.");
					ExtentManager.getTest().fail(
							"Failed to select Product Type after " + maxRetries + " retries. Error: " + e.getMessage());
					throw e; // rethrow after all retries
				} else {
					Thread.sleep(500);
				}
			}
		}


	}

	private void selectMultiOptionFromRadixDropdownForNatureOfBusiness(By dropdownButton, String[] options,
			String dropdownName) {
		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(dropdownButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
		System.out.println(dropdownName + " dropdown opened");

		for (String optionText : options) {
			String trimmedOptionText = optionText.trim();

			// FIX: Use a robust XPath with contains(normalize-space()) on the option div
//            String xpathExpression = String.format("//div[@role='option'][contains(normalize-space(.), '%s')]", trimmedOptionText);
//            By optionLocator = By.xpath(xpathExpression);
			String trimmedAndLowerText = optionText.trim().toLowerCase();

			String xpathExpression = String.format(
					"//button[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s')]",
					trimmedAndLowerText);
			By optionLocator = By.xpath(xpathExpression);

			try {
				WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
				// Use JS click for reliability on floating/overlay elements
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
				System.out.println("Selected " + dropdownName + " option: " + optionText.trim());
				ExtentManager.getTest().info("Selected " + dropdownName + " option: " + optionText.trim());

			} catch (TimeoutException e) {
				System.out.println("Option not found for " + dropdownName + ": " + trimmedOptionText);
				ExtentManager.getTest().fail("Failed to select " + dropdownName + " option: " + trimmedOptionText);
			}
		}
		// Close the dropdown after selection (re-click the button)
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
	}

	public void selectProductType(String... options) throws InterruptedException {
		By productTypeDropdown = By.xpath("(//button[@type='button'])[8]");
		int maxRetries = 2; // Number of times to retry the full selection process
		int attempt = 0;
		boolean success = false;

		while (!success && attempt < maxRetries) {
			attempt++;
			try {
				System.out.println("Attempt " + attempt + " to select Product Type options...");
				selectMultiOptionFromRadixDropdown(productTypeDropdown, options, "Product Type");
				success = true;
				break;
			} catch (StaleElementReferenceException e) {
				System.out.println("StaleElementReferenceException on attempt " + attempt
						+ " while selecting Product Type dropdown");
				if (attempt == maxRetries) {
					System.out.println(
							"Failed after " + maxRetries + " attempts due to stale element: " + e.getMessage());
					ExtentManager.getTest().fail(
							"Failed to select Product Type after " + maxRetries + " retries due to stale element.");
					throw e; // rethrow after all retries
				} else {
					Thread.sleep(500); // Small wait before retry
				}
			} catch (Exception e) {
				System.out.println(
						"Exception on attempt " + attempt + " while selecting Product Type: " + e.getMessage());
				if (attempt == maxRetries) {
					System.out.println("Failed to select Product Type after " + maxRetries + " attempts.");
					ExtentManager.getTest().fail(
							"Failed to select Product Type after " + maxRetries + " retries. Error: " + e.getMessage());
					throw e; // rethrow after all retries
				} else {
					Thread.sleep(500);
				}
			}
		}
	}


	private void selectMultiOptionFromRadixDropdown(By dropdownButton, String[] options, String dropdownName)
			throws InterruptedException {
		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(dropdownButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button); // Open the dropdown
		System.out.println(dropdownName + " dropdown opened");
		Thread.sleep(1000);
		for (String optionText : options) {
			// Convert the input text to lowercase for case-insensitive comparison
			String trimmedAndLowerText = optionText.trim().toLowerCase();

			// FIX: Scoped XPath - targets <button> inside the open dialog
			String xpathExpression = String.format(
					"//button[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s')]",
					trimmedAndLowerText);
			By optionLocator = By.xpath(xpathExpression);
//			Thread.sleep(3000);

			try {
				// Wait for the option to be clickable (it may appear dynamically)
				WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
				// Use JS click for reliability on floating/overlay elements
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
				System.out.println("Selected " + dropdownName + " option: " + optionText.trim());
				ExtentManager.getTest().info("Selected " + dropdownName + " option: " + optionText.trim());
			} catch (TimeoutException e) {
				System.out.println("Option not found for " + dropdownName + ": " + optionText.trim());
				ExtentManager.getTest().fail("Failed to select " + dropdownName + " option: " + optionText.trim());
			}
		}
		// Close the dropdown after selection (re-click the button)
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
	}

	// Inside EntityDetailsPage.java (New Methods)

	public void enterActivityDescription(String description) throws InterruptedException {
		Thread.sleep(2000);
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(activityDescriptionInput));
		field.clear();
		field.sendKeys(description);
		ExtentManager.getTest().info("Entered Activity Description: " + description);
	}

	/**
	 * Checks if the 'Add Entity ID' button is enabled. Based on the requirement,
	 * this button should be active when required fields are filled.
	 */
	public boolean isAddEntityIdButtonEnabled() {
		By addEntityIdButton = By.xpath("//button[normalize-space()='Add Entity ID']");

		return wait.until(ExpectedConditions.presenceOfElementLocated(addEntityIdButton)).isEnabled();
	}

	public void clickAddEntityId() throws InterruptedException {
		Thread.sleep(5000); // Optional: initial wait
//	    By addEntityIdButton = By.xpath("/html/body/div[2]/div[2]/main/div/div[2]/div/form/div[2]/div/button");
		int attempts = 0;
		boolean clicked = false;

		while (attempts < 3 && !clicked) {
			try {
				WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addEntityIdButton));

				if (button.isEnabled()) {
					System.out.println("Attempt " + (attempts + 1) + ": Clicking button...");
					button.click();
					clicked = true;
					System.out.println("Button clicked successfully.");
					ExtentManager.getTest().info("Clicked 'Add Entity ID' button.");
				}
			} catch (Exception e) {
				attempts++;
				System.out.println("Attempt " + attempts + " failed: " + e.getMessage());
				Thread.sleep(1000); // wait before retry
			}
		}

		if (!clicked) {
			System.out.println("Failed to click 'Add Entity ID' button after 3 attempts.");
			ExtentManager.getTest().info("Failed to click 'Add Entity ID' button after 3 attempts.");
		}
	}

	
	public void addIdentityPAN(String optionText, String number) {
//		By dropdownTrigger = By.xpath("//button[@class=\"data-[placeholder]:text-muted-foreground [&_svg:not([class*='text-'])]:text-muted-foreground focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:bg-input/30 dark:hover:bg-input/50 flex items-center justify-between gap-2 rounded-md border px-3 py-2 whitespace-nowrap shadow-xs transition-[color,box-shadow] outline-none disabled:cursor-not-allowed disabled:opacity-50 data-[size=default]:h-9 data-[size=sm]:h-8 *:data-[slot=select-value]:line-clamp-1 *:data-[slot=select-value]:flex *:data-[slot=select-value]:items-center *:data-[slot=select-value]:gap-2 [&_svg]:pointer-events-none [&_svg]:shrink-0 [&_svg:not([class*='size-'])]:size-4 focus-visible:ring-0 border-border-20 w-[200px] bg-white cursor-pointer !font-regular !text-neutral-100 ! text-sm\"]");
		By dropdownTrigger = By.xpath("(//button[@role='combobox'])[5]");
		WebElement optionBtn = wait.until(ExpectedConditions.elementToBeClickable(dropdownTrigger));
		optionBtn.click();
		ExtentManager.getTest().info("Clicked to open dropdown");
		
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", optionText));
		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + optionText);
			ExtentManager.getTest().info("Selected Account Type: " + optionText);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", optionText))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + optionText);
		}
		
		//enter identity number
		By identityNumber = By.xpath("(//input[@placeholder='Enter your ID Number'])[1]");
		
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(identityNumber));
		field.clear();
//		Thread.sleep(2000);
		field.sendKeys(number);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + number);

		
	}


	public void addIdentityCIN(String optionText, String number) {
//		By dropdownTrigger = By.xpath("//button[@class=\"data-[placeholder]:text-muted-foreground [&_svg:not([class*='text-'])]:text-muted-foreground focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:bg-input/30 dark:hover:bg-input/50 flex items-center justify-between gap-2 rounded-md border px-3 py-2 whitespace-nowrap shadow-xs transition-[color,box-shadow] outline-none disabled:cursor-not-allowed disabled:opacity-50 data-[size=default]:h-9 data-[size=sm]:h-8 *:data-[slot=select-value]:line-clamp-1 *:data-[slot=select-value]:flex *:data-[slot=select-value]:items-center *:data-[slot=select-value]:gap-2 [&_svg]:pointer-events-none [&_svg]:shrink-0 [&_svg:not([class*='size-'])]:size-4 focus-visible:ring-0 border-border-20 w-[200px] bg-white cursor-pointer !font-regular !text-neutral-100 ! text-sm\"]");
		By dropdownTrigger = By.xpath("(//button[@role='combobox'])[6]");
		WebElement optionBtn = wait.until(ExpectedConditions.elementToBeClickable(dropdownTrigger));
		optionBtn.click();
		ExtentManager.getTest().info("Clicked to open dropdown");
		
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", optionText));
		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + optionText);
			ExtentManager.getTest().info("Selected Account Type: " + optionText);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", optionText))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + optionText);
		}
		
		//enter identity number
		By identityNumber = By.xpath("(//input[@placeholder='Enter your ID Number'])[2]");
		
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(identityNumber));
		field.clear();
//		Thread.sleep(2000);
		field.sendKeys(number);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + number);

		
	}
	

	public void addIdentityGSTIN(String optionText, String number) {
		By dropdownTrigger = By.xpath("(//button[@role='combobox'])[7]");
		
		WebElement optionBtn = wait.until(ExpectedConditions.elementToBeClickable(dropdownTrigger));
		optionBtn.click();
		ExtentManager.getTest().info("Clicked to open dropdown");
		
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", optionText));
		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + optionText);
			ExtentManager.getTest().info("Selected Account Type: " + optionText);
		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", optionText))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + optionText);
		}
		
		//enter identity number
		By identityNumber = By.xpath("(//input[@placeholder='Enter your ID Number'])[3]");
		
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(identityNumber));
		field.clear();
//		Thread.sleep(2000);
		field.sendKeys(number);
		System.out.println("Entity Name entered");
		ExtentManager.getTest().info("Entered Entity Name: " + number);

		
	}


	
	/**
	 * Checks if the 'Save and Continue' button is enabled.
	 */
	public boolean isSaveAndContinueButtonEnabled() {
		return wait.until(ExpectedConditions.presenceOfElementLocated(saveAndContinueButton)).isEnabled();
	}
	
	public int getRequiredFieldValidationCount() {
		// Use a short wait for non-existence, as we are counting currently visible
		// messages
		try {
			List<WebElement> messages1 = driver.findElements(requiredFieldValidationMessages1);
			List<WebElement> messages2 = driver.findElements(requiredFieldValidationMessages2);
			List<WebElement> messages3 = driver.findElements(requiredFieldValidationMessages3);
			System.out.println(messages1.size());
			System.out.println(messages2.size());
			System.out.println(messages3.size());
			System.out.println(messages1.size() + messages2.size() + messages3.size());
			return messages1.size() + messages2.size() + messages3.size();
		} catch (NoSuchElementException e) {
			return 0;
		}
	}

	public void clickFetchDetails() {
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(fetchDetailsButton));
		btn.click();
		ExtentManager.getTest().info("Clicked Fetch Details button");
	}

	


	/**
	 * Clicks the 'Save and Continue' button.
	 */
//	public void clickSaveAndContinue() {
//		wait.until(ExpectedConditions.elementToBeClickable(saveAndContinueButton)).click();
//		ExtentManager.getTest().info("Clicked 'Save and Continue'.");
//	}
	public void clickSaveAndContinue() {
	    try {
	        // Wait for the element to be present
	        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(saveAndContinueButton));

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


	/**
	 * Gets the number of validation messages ("This field is required") currently
	 * visible.
	 */

	//    public void clickSaveAndContinue() {
//        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(saveAndContinueButton));
//        btn.click();
//        ExtentManager.getTest().info("Clicked Save and Continue button");
//    }

	// ===== Helper Dropdown Selection =====
	private void selectDropdownOption(By dropdownLocator, String optionText, String fieldName) {
		WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
		dropdown.click();
		WebElement option = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", optionText))));
		option.click();
		ExtentManager.getTest().info("Selected " + fieldName + ": " + optionText);
	}

	// ===== Verification =====
	public boolean isEntityDetailsPageDisplayed() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(entityName)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}
}
