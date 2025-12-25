package com.altkred.tests;

import com.altkred.base.BaseTest;
import com.altkred.pages.BankAccountPage;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.EntityAddressPage;
import com.altkred.pages.EntityDetailsPage;
import com.altkred.pages.FinancialDetailsPage;
import com.altkred.pages.KYB_DocumentsPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;
import com.altkred.utils.OnboardingData;
import com.altkred.utils.OnboardingDataManager;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FinancialDetailsTest extends BaseTest {
	
	EntityDetailsPage entityDetails;
	BankAccountPage bankAcc;
	FinancialDetailsPage fd;
	
	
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
        ExtentManager.getTest().info("Setup complete. Landed on Entity Details Page.");
    }
//
    @Test(priority = 1)
    public void positiveTest_FinancialDetails() throws InterruptedException {
    	Thread.sleep(3000);
    	entityDetails.clickSaveAndContinue();
//        FinancialDetailsPage fd = new FinancialDetailsPage(driver);

        fd.selectAnnualTurnoverYear("FY 2024-25");
        fd.enterAnnualTurnoverAmount("50.00");
//      fd.clickAnnualTurnoverUploadButton();
        fd.uploadFile(ConfigReader.get("validTurnoverFile"));

        fd.uploadBalanceSheet("FY 2024-25");
        
        fd.uploadAuditFile(ConfigReader.get("validBalanceSheet"));
        fd.clickSubmit();
        fd.selectNetWorthYear("FY 2024-25");
        fd.enterNetWorthAmount("75.00");
        fd.enterTotalDueCredit("123");
        entityDetails.clickSaveAndContinue();

        // Expected: no errors
        Assert.assertFalse(fd.isErrorDisplayed(), "Error message should NOT be displayed for valid data.");
    }

//    @Test(priority = 1)
//    public void negativeTest_MissingRequiredFields() throws InterruptedException {
//    	Thread.sleep(3000);
//    	entityDetails.clickSaveAndContinue();
//        // Missing Year + Amount
////        fd.uploadTurnoverProof(System.getProperty("user.dir") + "/testdata/turnover.pdf");
//    	Thread.sleep(3000);
//
//    	entityDetails.clickSaveAndContinue();
////        fd.clickSaveAndContinue();
//
//        Assert.assertTrue(fd.isErrorDisplayed(), "Error should be shown for missing required fields.");
//    }
////
//    @Test(priority = 1)
//    public void negativeTest_InvalidAmount() {
//
//    	entityDetails.clickSaveAndContinue();
//        fd.selectAnnualTurnoverYear("FY 2024-25");
//        fd.enterAnnualTurnoverAmount("-10");   // Negative amount
//
//        entityDetails.clickSaveAndContinue();
//
//        Assert.assertTrue(fd.isErrorDisplayed(), "Error should be displayed for invalid negative amount.");
//    }

//    @Test(priority = 1)
//    public void negativeTest_DifferentFileFormat() throws InterruptedException {
//    	entityDetails.clickSaveAndContinue();
//        fd.selectAnnualTurnoverYear("FY 2024-25");
//        fd.enterAnnualTurnoverAmount("10");
//
//        // Upload wrong format file
//        
//        fd.clickAnnualTurnoverUploadButton();
//        fd.uploadFile(ConfigReader.get("invalidFile"));
//
//        fd.clickSaveAndContinue();
//
//        Assert.assertTrue(fd.isErrorDisplayed(), "Error must appear for invalid file format.");
//    }
    
    
}
