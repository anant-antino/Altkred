package com.altkred.tests;

import com.altkred.base.BaseTest;

import com.altkred.pages.*;
import com.altkred.utils.ConfigReader;
//import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OnboardingFlowTest extends BaseTest {
	EntityDetailsPage entityDetails;
	
	@BeforeMethod
    public void setupEntityDetailsPage()  throws InterruptedException {
        ExtentManager.getTest().info("Starting Complete Onboarding Flow");
     
        ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);
        continuePage.clickContinueRegistration();
        Assert.assertTrue(continuePage.isResumePageDisplayed(), "Continue Registration page not displayed");
     // Use data from ConfigReader
        continuePage.enterWorkEmail(ConfigReader.get("workEmail"));
        continuePage.selectEntityType(ConfigReader.get("entityIdType"));
        continuePage.enterEntityId(ConfigReader.get("entityIdNumber"));
        continuePage.enterMobileNumber(ConfigReader.get("mobileNumber"));
        continuePage.clickContinue();
        OTPVerificationPage otp = new OTPVerificationPage(driver);
        otp.enterMobileOtp();
        otp.enterEmailOtp();
        otp.verifyOTP();
//        otpPage.enterMobileOtp(ConfigReader.get("mobileOtp"));
//        otpPage.enterEmailOtp(ConfigReader.get("emailOtp"));
//        otpPage.submitOtp();

        entityDetails = new EntityDetailsPage(driver);
        ExtentManager.getTest().info("Setup complete. Landed on Entity Details Page.");
    }
    
    @Test(priority = 1, description = "Verify all required fields can be filled successfully")
    public void testP01_CompleteAllRequiredFields() throws Exception {
        ExtentManager.getTest().info("Starting testP01: Complete all required fields.");

    	driver.navigate().refresh();
        ExtentManager.getTest().info("Refresh the page and restart.");
        
     // Required fields
        entityDetails.enterEntityName(ConfigReader.get("entityName"));

        entityDetails.selectAccountType(ConfigReader.get("accountType"));
        
        entityDetails.selectEntityType(ConfigReader.get("entityType"));
        entityDetails.setDateOfIncorporation(ConfigReader.get("incorporationDate"));

        entityDetails.selectIndustry(ConfigReader.get("industry"));

        entityDetails.selectNatureOfBusiness(ConfigReader.get("natureOfBusiness").split(","));
        entityDetails.selectProductType(ConfigReader.get("productType").split(","));

//        Thread.sleep(3000);
        // Optional fields
//      entityDetails.enterParentEntityName(ConfigReader.get("parentEntityName"));
//      entityDetails.enterActivityDescription("Testing automation flow"); 

       

//        ExtentManager.getTest().pass("✅ Onboarding Flow completed successfully");
        
        // ACT & ASSERT: Identity ID and Save/Continue
        Assert.assertTrue(entityDetails.isAddEntityIdButtonEnabled(), "Assertion Failed: 'Add Entity ID' button should be ENABLED after filling required fields.");
        entityDetails.clickAddEntityId();
        entityDetails.addIdentityPAN(ConfigReader.get("identityPAN"),ConfigReader.get("IdentityNumberPAN"));
        entityDetails.clickAddEntityId();
        entityDetails.addIdentityCIN(ConfigReader.get("identityCIN"),ConfigReader.get("IdentityNumberCIN"));
        entityDetails.clickAddEntityId();
        entityDetails.addIdentityGSTIN(ConfigReader.get("identityGSTIN"),ConfigReader.get("IdentityNumberGSTIN"));
        entityDetails.clickSaveAndContinue();
        
        
        
//        
//        Assert.assertTrue(entityDetails.isSaveAndContinueButtonEnabled(), "Assertion Failed: 'Save and Continue' button should be ENABLED.");
//        ExtentManager.getTest().pass("✅ All fields filled, buttons enabled, and data entered successfully.");
//        entityDetails.enterActivityDescription(ConfigReader.get("activityDescription")); 

    
    }
//    
//    @Test(priority = 2, description = "Verify form validation when all required fields are empty")
//    public void testN01_RequiredFieldsValidation() {
//        ExtentManager.getTest().info("Starting testN01: Required fields validation.");
//        
//        // Action: Attempt to click Save and Continue without filling anything
//        entityDetails.clickSaveAndContinue();
//        
//        // We expect validation messages to appear for all required fields.
//        // Based on the screenshot, there are 6 required fields:
//        // 1. Entity Name, 2. Account Type, 3. Entity Type, 4. Date of Incorporation, 
//        // 5. Industry, 6. Nature of Business, 7. Product Type. (7 total)
//        
//        int expectedRequiredCount = 7; 
//        
//        // Verify the count of "This field is required" messages
//        int actualRequiredCount = entityDetails.getRequiredFieldValidationCount();
//        
//        Assert.assertEquals(actualRequiredCount, expectedRequiredCount, 
//            "Assertion Failed: Expected " + expectedRequiredCount + " required field validation messages, but found " + actualRequiredCount);
//        
//        // Verify both key buttons are DISABLED
//        Assert.assertFalse(entityDetails.isAddEntityIdButtonEnabled(), "Assertion Failed: 'Add Entity ID' button should be DISABLED.");
////        Assert.assertFalse(entityDetails.isSaveAndContinueButtonEnabled(), "Assertion Failed: 'Save and Continue' button should be DISABLED.");
//
//        ExtentManager.getTest().pass("✅ Required field validation is correctly displayed, and key buttons are disabled.");
//    }
//    @Test(priority = 3, description = "Verify button activation when one required field is missing")
//    public void testN02_MissingOneRequiredField() throws InterruptedException {
//        ExtentManager.getTest().info("Starting testN02: Missing one required field (Entity Name).");
//        
//        // Fill all required fields *except* Entity Name
//        // entityDetails.enterEntityName(ConfigReader.get("entityName")); // OMITTED
//        entityDetails.selectAccountType(ConfigReader.get("accountType"));
//        entityDetails.selectEntityType(ConfigReader.get("entityType"));
//        entityDetails.selectIndustry(ConfigReader.get("industry"));
//        entityDetails.selectNatureOfBusiness(ConfigReader.get("natureOfBusiness").split(","));
//        entityDetails.selectProductType(ConfigReader.get("productType").split(","));
//        entityDetails.setDateOfIncorporation(ConfigReader.get("incorporationDate"));
//        
//        // Optional fields
//        entityDetails.enterActivityDescription("Testing partial flow"); 
//        
//        // ACT: Attempt to click Save and Continue
//        entityDetails.clickSaveAndContinue();
//
//        // ASSERT: Buttons should be DISABLED as one required field is missing
//        Assert.assertFalse(entityDetails.isAddEntityIdButtonEnabled(), "Assertion Failed: 'Add Entity ID' button should be DISABLED.");
//        Assert.assertFalse(entityDetails.isSaveAndContinueButtonEnabled(), "Assertion Failed: 'Save and Continue' button should be DISABLED.");
//        
//        // ASSERT: Only one validation message should appear (for Entity Name)
//        int actualRequiredCount = entityDetails.getRequiredFieldValidationCount();
//        Assert.assertTrue(actualRequiredCount >= 1, 
//            "Assertion Failed: Expected at least one validation message, but found " + actualRequiredCount);
//        
//        ExtentManager.getTest().pass("✅ Buttons correctly remain disabled when a required field is missing.");
//    }
//    @Test(priority = 4, description = "Verify that Save and Continue is disabled if Identity IDs are added but empty")
//    public void testR01_EmptyIdentityIDValidation() throws InterruptedException {
//        ExtentManager.getTest().info("Starting testR01: Empty Identity ID validation.");
//        
//        // Fill ALL required fields (to enable the Add Entity ID button)
//        entityDetails.enterEntityName(ConfigReader.get("entityName"));
//        entityDetails.selectAccountType(ConfigReader.get("accountType"));
//        entityDetails.selectEntityType(ConfigReader.get("entityType"));
//        entityDetails.selectIndustry(ConfigReader.get("industry"));
//        entityDetails.selectNatureOfBusiness(ConfigReader.get("natureOfBusiness").split(","));
//        entityDetails.selectProductType(ConfigReader.get("productType").split(","));
//        entityDetails.setDateOfIncorporation(ConfigReader.get("incorporationDate"));
//        
//        Assert.assertTrue(entityDetails.isAddEntityIdButtonEnabled(), "Pre-check Failed: 'Add Entity ID' button should be ENABLED.");
//        
//        // Action: Add a new Identity ID row (e.g., CIN) but leave the number empty
//        entityDetails.clickAddEntityId();
//        // Skip entering the number: entityDetails.enterIdentityId(1, "CIN", "");
//        
//        // The Identity ID fields themselves are likely validated.
//        // ACT & ASSERT: 'Save and Continue' should be DISABLED if any identity number is empty
//        entityDetails.clickSaveAndContinue(); // To trigger validation
//        
//        Assert.assertFalse(entityDetails.isSaveAndContinueButtonEnabled(), 
//            "Assertion Failed: 'Save and Continue' button should be DISABLED if an added Identity ID is missing the number.");
//
//        ExtentManager.getTest().pass("✅ Save and Continue correctly disabled when an Identity ID is added but left empty.");
//    }
//    
}
