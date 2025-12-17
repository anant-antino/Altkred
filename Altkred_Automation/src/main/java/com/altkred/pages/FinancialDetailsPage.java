package com.altkred.pages;

import com.altkred.utils.ExtentManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class FinancialDetailsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By annualTurnoverYear = By.xpath("//div[@class='w-full']//div//button[@role='combobox']");
    private By annualTurnoverAmount = By.xpath("(//input[@name='turnovers.0.amount'])[1]");
    private By totalDueCredit = By.xpath("//input[@name='dueCredit.0.value']");
    private By turnoverUploadBtn = By.xpath("(//button[contains(@type,'button')][normalize-space()='Upload Document'])[1]");

    private By balanceSheetUploadBtn = By.xpath("//button[@class=\"inline-flex items-center justify-center gap-2 whitespace-nowrap text-sm font-medium transition-all disabled:pointer-events-none disabled:opacity-50 [&_svg]:pointer-events-none [&_svg:not([class*='size-'])]:size-4 shrink-0 [&_svg]:shrink-0 outline-none focus-visible:border-ring focus-visible:ring-ring/50 focus-visible:ring-[3px] aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive border bg-background shadow-xs dark:bg-input/30 dark:border-input dark:hover:bg-input/50 h-9 px-4 py-2 has-[>svg]:px-3 border-blue-100 text-blue-100 cursor-pointer rounded-full hover:bg-white hover:text-blue\"][normalize-space()='Upload Document']");
    private By auditBlanceSheetDropdown= By.xpath("(//button[@role='combobox'])[3]");
    
    private By netWorthYear = By.xpath("(//button[@role='combobox'])[2]");
    private By netWorthAmount = By.xpath("(//input[@name='netWorth.0.amount'])[1]");

    private By saveAndContinueBtn = By.xpath("//button[contains(text(),'Save and Continue')]");

    private By errorMsg = By.xpath("//p[contains(@class,'error')]");
	private By uploadInput = By.xpath("//input[@type='file']");
	private By uploadAuditFile= By.xpath("//input[@id='file-upload']");
	private By submitBtn= By.xpath("//button[normalize-space()='Submit']");
	
    public FinancialDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void selectAnnualTurnoverYear(String year) {
        WebElement ddl = wait.until(ExpectedConditions.visibilityOfElementLocated(annualTurnoverYear));
        ddl.click();
//        ddl.findElement(By.xpath("//option[contains(text(),'" + year + "')]")).click();
		By dropdownOption = By.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", year));
		WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
		option.click();
		
    }

    public void enterAnnualTurnoverAmount(String amount) {
        WebElement amt = wait.until(ExpectedConditions.visibilityOfElementLocated(annualTurnoverAmount));
        amt.clear();
        amt.sendKeys(amount);
    }

    public void clickAnnualTurnoverUploadButton() {
        WebElement clickAnnualTurnoverBtn = wait.until(ExpectedConditions.presenceOfElementLocated(turnoverUploadBtn));
//        clickAnnualTurnoverBtn.click();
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

    public void uploadAuditFile(String filePath) throws InterruptedException {
		File file = new File(filePath);

		// 🔹 Added: Print the absolute path for debugging
		System.out.println("Attempting to upload file: " + file.getAbsolutePath());

		// 🔹 Added: Validate existence
		if (!file.exists()) {
			throw new RuntimeException("File not found at path: " + file.getAbsolutePath());
		}

		// 🔹 Added: Explicit wait for the upload input
		WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(uploadAuditFile));

		// 🔹 Added: Send absolute path to input
		fileInput.sendKeys(file.getAbsolutePath());
		Thread.sleep(4000);
		System.out.println("File successfully sent to input: " + file.getName());
	}

    public void uploadBalanceSheet(String aduitYear) {
        WebElement clickUploadDocument = wait.until(ExpectedConditions.presenceOfElementLocated(balanceSheetUploadBtn));
        clickUploadDocument.click();
        
        WebElement selectYearDropdown = wait
				.until(ExpectedConditions.visibilityOfElementLocated(auditBlanceSheetDropdown));
		selectYearDropdown.click();
		By dropdownOption = By
				.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", aduitYear));
		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + aduitYear);
			ExtentManager.getTest().info("Selected Audit Year: " + aduitYear);

		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", aduitYear))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + aduitYear);
		}
        
    }
    public void clickSubmit() {
		wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
	}

    public void selectNetWorthYear(String netWorthyear) {
        WebElement ddl = wait.until(ExpectedConditions.visibilityOfElementLocated(netWorthYear));
        ddl.click();
        
//        WebElement dropdown = ddl.findElement(By.xpath("//option[contains(text(),'" + year + "')]")).click();
//        WebElement selectYearDropdown = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(auditBlanceSheetDropdown));
//		selectYearDropdown.click();
		By dropdownOption = By
				.xpath(String.format("//div[@role='option']//span[normalize-space()='%s']", netWorthyear));
		try {
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(dropdownOption));
			option.click();
			System.out.println("Option selected: " + netWorthyear);
			ExtentManager.getTest().info("Selected Audit Year: " + netWorthyear);

		} catch (TimeoutException e) {
			// fallback: sometimes Radix renders options inside a portal div
			WebElement fallbackOption = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath(String.format("//span[normalize-space()='%s']", netWorthyear))));
			fallbackOption.click();
			System.out.println("Option selected via fallback: " + netWorthyear);
		}
    }
    
    public void enterTotalDueCredit(String amount) {
        WebElement amt = wait.until(ExpectedConditions.visibilityOfElementLocated(totalDueCredit));
        amt.clear();
        amt.sendKeys(amount);
    }

    public void enterNetWorthAmount(String amount) {
        WebElement amt = wait.until(ExpectedConditions.visibilityOfElementLocated(netWorthAmount));
        amt.clear();
        amt.sendKeys(amount);
    }

    public void clickSaveAndContinue() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(saveAndContinueBtn));
        btn.click();
    }

    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(errorMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
