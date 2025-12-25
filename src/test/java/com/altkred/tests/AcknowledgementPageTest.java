package com.altkred.tests;

import com.altkred.base.BaseTest;
import com.altkred.pages.AcknowledgementPage;
import com.altkred.pages.BankAccountPage;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.EntityAddressPage;
import com.altkred.pages.EntityDetailsPage;
import com.altkred.pages.KYB_DocumentsPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;

import org.testng.Assert;
import org.testng.annotations.*;

public class AcknowledgementPageTest extends BaseTest {

    private AcknowledgementPage ack;
    EntityDetailsPage entityDetails;
    
    @BeforeMethod
    public void setupEntityDetailsPage() throws InterruptedException {
		ExtentManager.getTest().info("Starting Complete Onboarding Flow");

		ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);
		continuePage.clickContinueRegistration();
		Assert.assertTrue(continuePage.isResumePageDisplayed(), "Continue Registration page not displayed");
		// Use data from ConfigReader
		Thread.sleep(4000);
		continuePage.enterWorkEmail(ConfigReader.get("workEmail"));
		continuePage.selectEntityType(ConfigReader.get("entityIdType"));
		continuePage.enterEntityId(ConfigReader.get("entityIdNumber"));
		continuePage.enterMobileNumber(ConfigReader.get("mobileNumber"));
		continuePage.clickContinue();
		Thread.sleep(4000);
		OTPVerificationPage otp = new OTPVerificationPage(driver);
		Thread.sleep(4000);
		otp.enterMobileOtp();
		otp.enterEmailOtp();
		otp.verifyOTP();
//        otpPage.enterMobileOtp(ConfigReader.get("mobileOtp"));
//        otpPage.enterEmailOtp(ConfigReader.get("emailOtp"));
//        otpPage.submitOtp();

		 ack = new AcknowledgementPage(driver);
		 entityDetails = new EntityDetailsPage(driver);
		ExtentManager.getTest().info("Setup complete. Landed on Entity Details Page.");
	}

//
//    // ---------------------------
//    // 2. Negative Test - Save button disabled without selection
//    // ---------------------------
//    
//    @Test(priority = 2)
//    public void verifySaveButtonDisabledInitially() {
//        Assert.assertFalse(ack.isSaveAndContinueEnabled(),
//                "Save button should be disabled when no checkbox is selected.");
//    }
//
//    // ---------------------------
//    // 3. Negative Test - Enable only some checkboxes
//    // ---------------------------
//
//    @Test(description = "Verify Save & Continue button remains disabled if all checkboxes are NOT selected")
//    public void verifySaveButtonDisabledIfNotAllChecked() {
//
//        ExtentManager.getTest().info("===== Test Started: verifySaveButtonDisabledIfNotAllChecked =====");
//
//        try {
//
//            AcknowledgementPage ack = new AcknowledgementPage(driver);
//
//            ExtentManager.getTest().info("Step 1: Selecting only some checkboxes...");
//
//            // Select first 3 checkboxes only (example)
//            ack.clickCheckboxByIndex(0);
//            ack.clickCheckboxByIndex(1);
//            ack.clickCheckboxByIndex(2);
//
//            ExtentManager.getTest().pass("First 3 checkboxes selected successfully.");
//
//            ExtentManager.getTest().info("Step 2: Verifying Save & Continue button should be DISABLED...");
//
//            boolean isButtonEnabled = ack.isSaveAndContinueEnabled();
//
//            // ASSERT: Button must be disabled because not all checkboxes are checked
//            Assert.assertFalse(isButtonEnabled,
//                    "Save & Continue button should be DISABLED if all checkboxes are not selected!");
//
//            ExtentManager.getTest().pass("Save & Continue button is DISABLED as expected when not all checkboxes are checked.");
//
//        } catch (Exception e) {
//
//            ExtentManager.getTest().fail("Test Failed due to exception: " + e.getMessage());
//
//            // Optionally attach screenshot
//            // String path = ScreenshotUtils.capture(driver, "verifySaveButtonDisabledIfNotAllChecked");
//            // ExtentManager.getTest().addScreenCaptureFromPath(path);
//
//            Assert.fail("Test failed due to: " + e.getMessage());
//        }
//
//        ExtentManager.getTest().info("===== Test Completed: verifySaveButtonDisabledIfNotAllChecked =====");
//    }

//
//    // ---------------------------
//    // 4. Positive Test - Select all checkboxes
//    // ---------------------------
//    @Test(priority = 1)
//    public void verifySaveButtonEnabledAfterAllChecked() throws InterruptedException {
//        ack.clickAllCheckboxes();
//        System.out.println("check box clicked");
//
//        Assert.assertTrue(
//                ack.isSaveAndContinueEnabled(), 
//                "Save & Continue button should be enabled after selecting all checkboxes"
//            ); 
//        
//    }

    // ---------------------------
    // 5. Positive Test - Clicking save and continue
    // ---------------------------
    @Test(priority = 1)
    public void verifyUserCanClickSaveAndContinue() throws InterruptedException {
        ack.clickAllCheckboxes();

        Assert.assertTrue(ack.isSaveAndContinueEnabled());

        entityDetails.clickSaveAndContinue();

        // ASSERT NEXT PAGE using URL / title / success message
        Assert.assertTrue(driver.getCurrentUrl().contains("registration-review")
                || driver.getPageSource().contains("Registration Review"),
                "User should navigate to next page after clicking Save & Continue.");
        
        
    }
//
//    // ---------------------------
//    // 6. Edge Case - Click & uncheck randomly
//    // ---------------------------
//    @Test(priority = 6)
//    public void verifyUncheckingOneCheckboxDisablesSaveButton() {
//        ack.clickAllCheckboxes();
//
//        Assert.assertTrue(ack.isSaveAndContinueEnabled());
//
//        // Uncheck one checkbox (React toggle behavior)
//        ack.clickCheckboxByIndex(3);
//
//        Assert.assertFalse(ack.isSaveButtonEnabled(),
//                "Unchecking ANY checkbox must disable Save button.");
//    }
//    
//    @Test(priority = 6)
//    public void verifyButtonDisabledWhenOneUnchecked() throws Exception {
//        AcknowledgementPage ack = new AcknowledgementPage(driver);
//
//        ExtentManager.getTest().info("Selecting all checkboxes...");
//        ack.clickAllCheckboxes();
//
//        ExtentManager.getTest().info("Unchecking checkbox at index 3...");
//        ack.uncheckCheckboxByIndex(3);
//
//        boolean enabled = ack.isSaveAndContinueEnabled();
//
//        Assert.assertFalse(
//            enabled,
//            "Save & Continue button should be DISABLED when any checkbox is unchecked"
//        );
//
//        ExtentManager.getTest().pass("Verification completed: Button disabled as expected.");
//    }
//
//    @Test(description = "Verify Save & Continue button becomes disabled when any checkbox is unchecked")
//    public void verifyUncheckingOneCheckboxDisablesSaveButton() {
//        ExtentManager.getTest().info("===== Test Started: verifyUncheckingOneCheckboxDisablesSaveButton =====");
//
//        try {
//            AcknowledgementPage ack = new AcknowledgementPage(driver);
//
//            ExtentManager.getTest().info("Step 1: Clicking all checkboxes...");
//            ack.clickAllCheckboxes();
//
//            ExtentManager.getTest().pass("All checkboxes selected successfully.");
//
//            ExtentManager.getTest().info("Step 2: Unchecking checkbox at index 3...");
//            ack.uncheckCheckboxByIndex(3);
//
//            ExtentManager.getTest().pass("Checkbox at index 3 unchecked successfully.");
//
//            ExtentManager.getTest().info("Step 3: Verifying Save & Continue button becomes DISABLED...");
//
//            boolean isButtonEnabled = ack.isSaveAndContinueEnabled();
//
//            // ASSERTION
//            Assert.assertFalse(isButtonEnabled,
//                    "Save & Continue button should be DISABLED when a checkbox is unchecked!");
//
//            ExtentManager.getTest().pass("Save & Continue button is DISABLED as expected.");
//
//        } catch (Exception e) {
//
//            ExtentManager.getTest().fail("Test Failed due to exception: " + e.getMessage());
//
//            // Optional: attach screenshot on failure  
//            // String path = ScreenshotUtils.capture(driver, "VerifyCheckboxDisable");
//            // ExtentManager.getTest().addScreenCaptureFromPath(path);
//
//            Assert.fail("Test failed due to error: " + e.getMessage());
//
//        }
//
//        ExtentManager.getTest().info("===== Test Completed: verifyUncheckingOneCheckboxDisablesSaveButton =====");
//    }
//    
    
}
