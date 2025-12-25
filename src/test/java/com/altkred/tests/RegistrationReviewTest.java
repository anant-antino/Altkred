package com.altkred.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.altkred.base.BaseTest;
import com.altkred.pages.AcknowledgementPage;
import com.altkred.pages.ApplicationReceivedPage;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.EntityDetailsPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.pages.RegistrationReviewPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;

public class RegistrationReviewTest extends BaseTest {
	 private AcknowledgementPage ack;
	    EntityDetailsPage entityDetails;
	    ApplicationReceivedPage popup;
	    RegistrationReviewPage review;
	    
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
//	        otpPage.enterMobileOtp(ConfigReader.get("mobileOtp"));
//	        otpPage.enterEmailOtp(ConfigReader.get("emailOtp"));
//	        otpPage.submitOtp();

			popup = new ApplicationReceivedPage(driver);
			review = new RegistrationReviewPage(driver);
			entityDetails = new EntityDetailsPage(driver);
			ExtentManager.getTest().info("Setup complete. Landed on Entity Details Page.");
		}
   
	
	
	@Test(priority = 1,
          description = "Verify application number same on popup and registration review page")
    public void verifyApplicationNumberFlow() {
		popup.acknowledgeSideTabClick();
		entityDetails.clickSaveAndContinue();
//        Assert.assertTrue(popup.isPopupDisplayed(), "Application Received popup not displayed!");
        
       
        String popupAppNumber = popup.getApplicationNumber();
System.out.println("popupAppNumber "+popupAppNumber);
        popup.clickDone();

        
        String reviewAppNumber = review.getApplicationNumber();
        System.out.println("reviewAppNumber "+reviewAppNumber);

        ExtentManager.getTest().info("Popup App Number: " + popupAppNumber);
        ExtentManager.getTest().info("Review Page App Number: " + reviewAppNumber);
//
//        Assert.assertEquals(reviewAppNumber, popupAppNumber,
//                "Application number mismatch between Popup and Review Page!");
    }

//    @Test(priority = 2,
//          description = "Verify all stages, statuses, and remarks appear correctly")
//    public void verifyStagesStatusesRemarks() {
//
//        RegistrationReviewPage review = new RegistrationReviewPage(driver);
//
//        // ✔ Validate Stage Names
//     // capture once
//        List<String> stages = review.getStageNames();
//
//        // debug logs (console + Extent)
//        System.out.println("Captured stage count = " + stages.size());
//        ExtentManager.getTest().info("Captured stage count = " + stages.size());
//        ExtentManager.getTest().info("Captured stage names = " + stages);
//
//        // assertion — choose the correct check: >= 5 (minimum) or == 5 (exact)
//        Assert.assertEquals(stages.size(), 5, "Expected exactly 5 stages but found: " + stages.size());
//        // OR, if you expect at least 5 stages:
//        // Assert.assertTrue(stages.size() >= 5, "Expected minimum 5 stages but found: " + stages.size());
//        
////        System.out.println(review.getStageNames().size());
////        Assert.assertTrue(review.getStageNames().size() == 5,
////                "Expected minimum 5 stages but found less!");
//
//        // ✔ Validate Status = Under Review
//        Assert.assertTrue(review.getUnderReviewCount() >= 5,
//                "'Under Review' status count incorrect!");
//
//        // ✔ Validate Remarks = No action required
//        Assert.assertTrue(review.getRemarksCount() >= 5,
//                "'No action required' remarks missing!");
//
//        ExtentManager.getTest().pass("Stage, Status, Remark validation successful");
//    }

    

//    @Test(priority = 4,
//          description = "UI smoke validation for Review Page")
//    public void verifyUISmokeChecks() {
//
//        RegistrationReviewPage review = new RegistrationReviewPage(driver);
//
//        Assert.assertTrue(review.getStageNames().size() > 0, "Stage list must not be empty");
//
//        Assert.assertTrue(review.getUnderReviewCount() > 0, "Status must be visible");
//
//        Assert.assertTrue(review.getRemarksCount() > 0, "Remarks must be displayed");
//
//        ExtentManager.getTest().pass("UI smoke validation completed");
//    }
    }
