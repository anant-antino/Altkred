package com.altkred.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.altkred.base.BaseTest;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.EntityAddressPage;
import com.altkred.pages.EntityDetailsPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;
import com.altkred.utils.OnboardingData;
import com.altkred.utils.OnboardingDataManager;

public class EntityAddressTest extends BaseTest {
	EntityAddressPage entityAddress;
	EntityDetailsPage entityDetails;

	   OnboardingData data;

    @BeforeMethod
    public void setupEntityDetailsPage() throws InterruptedException {

        // Load Excel data (first row i.e. index 0)
        data = OnboardingDataManager.getInstance().getDataByIndex(0);

        ExtentManager.getTest().info("Starting Complete Onboarding Flow using Excel Data → " + data.getWorkEmail());

        // Start Continue Registration Flow
        ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);
        continuePage.clickContinueRegistration();

        Assert.assertTrue(continuePage.isResumePageDisplayed(),
                "Continue Registration page not displayed");

        // Fill data from Excel
        continuePage.enterWorkEmail(data.getWorkEmail());
        continuePage.selectEntityType(data.getEntityIdType());
        continuePage.enterEntityId(data.getEntityIdNumber());
        continuePage.enterMobileNumber(data.getMobileNumber());

        continuePage.clickContinue();

        // OTP Page
        OTPVerificationPage otp = new OTPVerificationPage(driver);
        Thread.sleep(3000);
        otp.enterMobileOtp();
        otp.enterEmailOtp();
        otp.verifyOTP();

        entityDetails = new EntityDetailsPage(driver);
        entityAddress = new EntityAddressPage(driver);
        ExtentManager.getTest().info("Setup complete. Landed on Entity Details Page.");
    }  

	@Test(priority = 1, description = "Verify all Entity Address required fields with same as registred address check can be filled successfully")
	public void testP01_CompleteEntityAddressAllRequiredFieldsWithSameASRegistredAddress() throws InterruptedException {
//		Thread.sleep(3000);
		entityDetails.clickSaveAndContinue();
		// Required fields
		ExtentManager.getTest().info("Starting testP01: Complete all required fields for entity Address page.");
		Thread.sleep(3000);
			entityAddress.selectCountry(ConfigReader.get("entityRegisteredCountry"));

//		entityAddress.selectState(ConfigReader.get("entityRegisteredState"));
//
//		entityAddress.selectCity(ConfigReader.get("entityRegisteredCity"));
//
//		entityAddress.entityPinCode(ConfigReader.get("entityRegisteredPincode"));
//		entityAddress.entityAddressLine1(ConfigReader.get("entityRegisteredAddressLine1"));
//
//		
//		entityAddress.entityMobileNumber(ConfigReader.get("entityRegisteredMobileNumber"));
//		entityAddress.entityEmailId(ConfigReader.get("entityRegisteredEmailId"));
//		entityAddress.entityCIN(ConfigReader.get("entityCIN"));
//
//		entityAddress.clickSameAsRegisteredAddressCheck();
//
//		entityAddress.entityAddressLine1(ConfigReader.get("entityRegisteredAddressLine1"));
//
//		entityDetails.clickSaveAndContinue();
	}

//	@Test(priority = 2, description = "Verify all Entity Address required fields can be filled successfully with different contact details")
//
//	public void testP02_CompleteEntityAddressAllRequiredFields() throws InterruptedException {
//		ExtentManager.getTest().info(
//				"Starting test: Complete all required fields for entity Address page with different contact details.");
//		entityDetails.clickSaveAndContinue();
//		// Required fields
//		entityAddress.entityAddressLine1(ConfigReader.get("entityRegisteredAddressLine1"));
//		entityAddress.selectCountry(ConfigReader.get("entityRegisteredCountry"));
//
//		entityAddress.selectState(ConfigReader.get("entityRegisteredState"));
//
//		entityAddress.selectCity(ConfigReader.get("entityRegisteredCity"));
//
//		entityAddress.entityPinCode(ConfigReader.get("entityRegisteredPincode"));
//
//		entityAddress.entityMobileNumber(ConfigReader.get("entityRegisteredMobileNumber"));
//
//		entityAddress.entityEmailId(ConfigReader.get("entityRegisteredEmailId"));
//
//	}

//	
//	@Test(priority = 1, description = "Verify all Entity Address required fields Empty")
//
//	public void testP03_CompleteEntityAddressAllRequiredFields() throws InterruptedException {
//		ExtentManager.getTest().info("Starting testP01: Complete all required fields for entity Address page.");
//
//		// Action: Attempt to click Save and Continue without filling anything
//		entityDetails.clickSaveAndContinue();
//
//		// We expect validation messages to appear for all required fields.
//		// Based on the screenshot, there are 6 required fields:
//		// 1. Entity Name, 2. Account Type, 3. Entity Type, 4. Date of Incorporation,
//		// 5. Industry, 6. Nature of Business, 7. Product Type. (7 total)
//
//		int expectedRequiredCount = 14;
//
//		// Verify the count of "This field is required" messages
//		int actualRequiredCount = entityAddress.getRequiredFieldValidationCount();
//
//		Assert.assertEquals(actualRequiredCount, expectedRequiredCount, "Assertion Failed: Expected "
//				+ expectedRequiredCount + " required field validation messages, but found " + actualRequiredCount);
//
//		// Verify both key buttons are DISABLED
//		Assert.assertFalse(entityDetails.isAddEntityIdButtonEnabled(),
//				"Assertion Failed: 'Add Entity ID' button should be DISABLED.");
////      Assert.assertFalse(entityDetails.isSaveAndContinueButtonEnabled(), "Assertion Failed: 'Save and Continue' button should be DISABLED.");
//
//		ExtentManager.getTest()
//				.pass("✅ Required field validation is correctly displayed, and key buttons are disabled.");
//
//		// Required fields
//
//	}

}
