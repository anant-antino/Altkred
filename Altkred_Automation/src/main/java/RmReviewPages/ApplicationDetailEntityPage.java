package RmReviewPages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApplicationDetailEntityPage extends BasePage {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	private By appStatus = By.xpath("//div[text()='Application Status']/following::div");
	private By appStage = By.xpath("//div[text()='Application Stage']/following-sibling::div");

	private By entityName1 = By.xpath("//h3[contains(.,'Basic Details of Entity')]");
	private By registeredAddress = By.xpath("//h3[contains(.,'Registered Address')]");
	private By contactAddress = By.xpath("//h3[contains(.,'Contact Address')]");
	private By requestTab = By.xpath("//span[normalize-space()='Request']");

	// ===== BASIC DETAILS =====

	@FindBy(xpath = "//p[normalize-space()='Entity Name']/following-sibling::p")
	WebElement entityName;

	@FindBy(xpath = "//p[normalize-space()='Account Type']/following-sibling::p")
	WebElement pan;

	@FindBy(xpath = "//p[normalize-space()='Entity Type']/following-sibling::p")
	WebElement entityType;

	@FindBy(xpath = "//p[normalize-space()='Date of Incorporation']/following-sibling::p")
	WebElement dateOfIncorp;

	// ===== REGISTERED ADDRESS =====
	@FindBy(xpath = "//div[@class='flex flex-col gap-4']//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Address Line 1']/following-sibling::p")
	WebElement regAddr1;

	@FindBy(xpath = "//div[@class='flex flex-col gap-4']//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Address Line 2']/following-sibling::p")
	WebElement regAddr2;

	@FindBy(xpath = "//div[@class='flex flex-col gap-4']//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='City']/following-sibling::p")
	WebElement regCity;

	@FindBy(xpath = "//div[@class='flex flex-col gap-4']//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='State']/following-sibling::p")
	WebElement regState;

	@FindBy(xpath = "//div[@class='flex flex-col gap-4']//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Pincode']/following-sibling::p")
	WebElement regPin;

	@FindBy(xpath = "//div[@class='flex flex-col gap-4']//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Country']/following-sibling::p")
	WebElement regCountry;

	// ===== CONTACT ADDRESS =====
	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Address Line 1'])[2]/following-sibling::p")
	WebElement contactName;

	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Mobile Number'])[2]/following-sibling::p")
	WebElement contactPhone;

	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Email ID'])[2]/following-sibling::p")
	WebElement contactEmail;

	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Address Line 1'])[2]/following-sibling::p")
	WebElement contactAddr1;

	@FindBy(xpath = "//h6[text()='CONTACT ADDRESS']/following::label[text()='Address Line 2']/following-sibling::p")
	WebElement contactAddr2;

	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='City'])[2]/following-sibling::p")
	WebElement contactCity;

	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='State'])[2]/following-sibling::p")
	WebElement contactState;

	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Pincode'])[2]/following-sibling::p")
	WebElement contactPin;

	@FindBy(xpath = "(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-[0.8125rem] !text-neutral-500'][normalize-space()='Country'])[2]/following-sibling::p")
	WebElement contactCountry;

	// ===== SAME AS REGISTERED ADDRESS CHECKBOX =====
	@FindBy(xpath = "//button[@role='checkbox']")
	WebElement sameAsRegisteredCheckbox;

	@FindBy(xpath = "//div[contains(text(),'Continue')]")
	WebElement countiueBtn;
	
	public ApplicationDetailEntityPage(WebDriver driver) {
		super(driver);
	}

	public RequestPage clickRequestTab() {
		driver.findElement(requestTab).click();
		return new RequestPage(driver);
	}


	// ===================== VERIFICATION METHODS =======================

	public boolean verifyBasicDetails(String expEntity, String expPAN, String expType, String expDOI) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// ENTITY NAME
		wait.until(ExpectedConditions.visibilityOf(entityName));
		scrollToElement(entityName);
		String uiEntity = entityName.getText().trim();

		// PAN
		wait.until(ExpectedConditions.visibilityOf(pan));
		scrollToElement(pan);
		String uiPAN = pan.getText().trim();

		// ENTITY TYPE
		wait.until(ExpectedConditions.visibilityOf(entityType));
		scrollToElement(entityType);
		String uiType = entityType.getText().trim();

		// DATE OF INCORPORATION
		wait.until(ExpectedConditions.visibilityOf(dateOfIncorp));
		scrollToElement(dateOfIncorp);
		String uiDOI = dateOfIncorp.getText().trim();

		System.out.println("===== BASIC DETAILS VERIFICATION =====");
		System.out.println("Entity     => UI: " + uiEntity + " | EXP: " + expEntity);
		System.out.println("PAN        => UI: " + uiPAN + " | EXP: " + expPAN);
		System.out.println("Type       => UI: " + uiType + " | EXP: " + expType);
		System.out.println("DOI        => UI: " + uiDOI + " | EXP: " + expDOI);
		System.out.println("======================================");

		return uiEntity.equalsIgnoreCase(expEntity) && uiPAN.equalsIgnoreCase(expPAN)
				&& uiType.equalsIgnoreCase(expType) && uiDOI.equalsIgnoreCase(expDOI);
	}

	// ===================== REGISTERED ADDRESS =======================

	public boolean verifyRegisteredAddress(String a1, String city, String state, String pin, String country) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(regAddr1));
		scrollToElement(regAddr1);
		String uiA1 = regAddr1.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(regAddr2));
		scrollToElement(regAddr2);
		String uiA2 = regAddr2.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(regCity));
		scrollToElement(regCity);
		String uiCity = regCity.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(regState));
		scrollToElement(regState);
		String uiState = regState.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(regPin));
		scrollToElement(regPin);
		String uiPin = regPin.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(regCountry));
		scrollToElement(regCountry);
		String uiCountry = regCountry.getText().trim();

		System.out.println("===== REGISTERED ADDRESS VERIFICATION =====");
		System.out.println("A1        => UI: " + uiA1 + " | EXP: " + a1);
//	    System.out.println("A2        => UI: " + uiA2 + " | EXP: " + a2);
		System.out.println("City      => UI: " + uiCity + " | EXP: " + city);
		System.out.println("State     => UI: " + uiState + " | EXP: " + state);
		System.out.println("Pin       => UI: " + uiPin + " | EXP: " + pin);
		System.out.println("Country   => UI: " + uiCountry + " | EXP: " + country);
		System.out.println("===========================================");

		return uiA1.equalsIgnoreCase(a1)
//	            && uiA2.equalsIgnoreCase(a2)
				&& uiCity.equalsIgnoreCase(city) && uiState.equalsIgnoreCase(state) && uiPin.equalsIgnoreCase(pin)
				&& uiCountry.equalsIgnoreCase(country);
	}

	// ===================== CONTACT ADDRESS =======================

	public boolean verifyContactAddress(String phone, String email, String a1, String city, String state, String pin,
			String country) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//	    wait.until(ExpectedConditions.visibilityOf(contactName));
//	    scrollToElement(contactName);
//	    String uiName = contactName.getText().trim();
//	    System.out.println("Name      => UI: " + uiName + " | EXP: " + name);

		wait.until(ExpectedConditions.visibilityOf(contactPhone));
		scrollToElement(contactPhone);
		String uiPhone = " " + contactPhone.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(contactEmail));
		scrollToElement(contactEmail);
		String uiEmail = contactEmail.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(contactAddr1));
		scrollToElement(contactAddr1);
		String uiA1 = contactAddr1.getText().trim();

//	    wait.until(ExpectedConditions.visibilityOf(contactAddr2));
//	    scrollToElement(contactAddr2);
//	    String uiA2 = contactAddr2.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(contactCity));
		scrollToElement(contactCity);
		String uiCity = contactCity.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(contactState));
		scrollToElement(contactState);
		String uiState = contactState.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(contactPin));
		scrollToElement(contactPin);
		String uiPin = contactPin.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(contactCountry));
		scrollToElement(contactCountry);
		String uiCountry = contactCountry.getText().trim();

		System.out.println("===== CONTACT ADDRESS VERIFICATION =====");
//	    System.out.println("Name      => UI: " + uiName + " | EXP: " + name);
		System.out.println("Phone     => UI: " + uiPhone + " | EXP: " + phone);
		System.out.println("Email     => UI: " + uiEmail + " | EXP: " + email);
		System.out.println("A1        => UI: " + uiA1 + " | EXP: " + a1);
//	    System.out.println("A2        => UI: " + uiA2 + " | EXP: " + a2);
		System.out.println("City      => UI: " + uiCity + " | EXP: " + city);
		System.out.println("State     => UI: " + uiState + " | EXP: " + state);
		System.out.println("Pin       => UI: " + uiPin + " | EXP: " + pin);
		System.out.println("Country   => UI: " + uiCountry + " | EXP: " + country);
		System.out.println("========================================");

		return uiEmail.equalsIgnoreCase(email)
//	    		&&uiPhone.equalsIgnoreCase(phone)	            
				&& uiA1.equalsIgnoreCase(a1)
//	            && uiA2.equalsIgnoreCase(a2)
				&& uiCity.equalsIgnoreCase(city) && uiState.equalsIgnoreCase(state) && uiPin.equalsIgnoreCase(pin)
				&& uiCountry.equalsIgnoreCase(country);
	}

	public boolean areBasicDetailsEmptyOrMissing() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(entityName));
		String uiEntity = entityName.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(pan));
		String uiPAN = pan.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(entityType));
		String uiType = entityType.getText().trim();

		wait.until(ExpectedConditions.visibilityOf(dateOfIncorp));
		String uiDOI = dateOfIncorp.getText().trim();

		System.out.println("===== NEGATIVE BASIC DETAILS CHECK =====");
		System.out.println("Entity => '" + uiEntity + "'");
		System.out.println("PAN    => '" + uiPAN + "'");
		System.out.println("Type   => '" + uiType + "'");
		System.out.println("DOI    => '" + uiDOI + "'");
		System.out.println("========================================");

		return uiEntity.isEmpty() || uiPAN.isEmpty() || uiType.isEmpty() || uiDOI.isEmpty();
	}
	
	public boolean verifyContactAddressCopiedFromRegistered() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    // ===== REGISTERED ADDRESS =====
	    wait.until(ExpectedConditions.visibilityOf(regAddr1));
	    scrollToElement(regAddr1);
	    String regA1 = regAddr1.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(regCity));
	    scrollToElement(regCity);
	    String regCityUI = regCity.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(regState));
	    scrollToElement(regState);
	    String regStateUI = regState.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(regPin));
	    scrollToElement(regPin);
	    String regPinUI = regPin.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(regCountry));
	    scrollToElement(regCountry);
	    String regCountryUI = regCountry.getText().trim();

	    // ===== CONTACT ADDRESS =====
	    wait.until(ExpectedConditions.visibilityOf(contactAddr1));
	    scrollToElement(contactAddr1);
	    String contactA1UI = contactAddr1.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(contactCity));
	    scrollToElement(contactCity);
	    String contactCityUI = contactCity.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(contactState));
	    scrollToElement(contactState);
	    String contactStateUI = contactState.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(contactPin));
	    scrollToElement(contactPin);
	    String contactPinUI = contactPin.getText().trim();

	    wait.until(ExpectedConditions.visibilityOf(contactCountry));
	    scrollToElement(contactCountry);
	    String contactCountryUI = contactCountry.getText().trim();

	    return regA1.equals(contactA1UI)
	        && regCityUI.equals(contactCityUI)
	        && regStateUI.equals(contactStateUI)
	        && regPinUI.equals(contactPinUI)
	        && regCountryUI.equals(contactCountryUI);
	}
	
	public boolean isSameAsRegisteredChecked() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(sameAsRegisteredCheckbox));

	    scrollToElement(sameAsRegisteredCheckbox);

	    String ariaChecked = sameAsRegisteredCheckbox.getAttribute("aria-checked");

	    System.out.println("✅ Checkbox aria-checked value: " + ariaChecked);

	    return "true".equalsIgnoreCase(ariaChecked);
	}

	public boolean validateContactAddressBasedOnCheckbox() {

	    boolean isChecked = isSameAsRegisteredChecked();

	    if (isChecked) {
	        System.out.println("✅ Checkbox is CHECKED & DISABLED → Contact Address MUST match Registered Address");
	        return verifyContactAddressCopiedFromRegistered();  // ✅ Must match
	    } 
	    else {
	        System.out.println("⚠️ Checkbox is UNCHECKED & DISABLED → Contact Address may be SAME or DIFFERENT");
	        return true;  // ✅ DO NOT FAIL test
	    }
	}

	public void clickContiue() {
		wait.until(ExpectedConditions.visibilityOf(countiueBtn));

	    scrollToElement(countiueBtn);
	    countiueBtn.click();
	}

}
