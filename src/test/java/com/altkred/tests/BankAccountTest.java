package com.altkred.tests;

import com.altkred.base.BaseTest;
import com.altkred.pages.BankAccountPage;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.EntityAddressPage;
import com.altkred.pages.EntityDetailsPage;
//import com.altkred.pages.FinancialDetailsPage;
import com.altkred.pages.KYB_DocumentsPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;
import com.altkred.utils.OnboardingData;
import com.altkred.utils.OnboardingDataManager;
import com.aventstack.extentreports.ExtentTest;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BankAccountTest extends BaseTest {

	EntityAddressPage entityAddress;
	EntityDetailsPage entityDetails;
	KYB_DocumentsPage kybDoc;
	BankAccountPage fd;

	OnboardingData data;

	@BeforeMethod
	public void setupEntityDetailsPage() throws InterruptedException {

		// Load Excel data (first row i.e. index 0)
		data = OnboardingDataManager.getInstance().getDataByIndex(0);

		ExtentManager.getTest().info("Starting Complete Onboarding Flow using Excel Data → " + data.getWorkEmail());

		// Start Continue Registration Flow
		ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);
		continuePage.clickContinueRegistration();

		Assert.assertTrue(continuePage.isResumePageDisplayed(), "Continue Registration page not displayed");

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
//    @Test(priority = 1)
//    public void verifyFetchButtonEnabledOnlyWhenValidDataEntered() {
//        
//
////        fd.enterAccountNumber_0(ConfigReader.get("invalidAccount"));
////        fd.enterIFSC_0(ConfigReader.get("invalidIFSC"));
////        Assert.assertFalse(fd.isFetchEnabled(), "Fetch should be disabled for invalid data");
//
//        fd.enterAccountNumber(ConfigReader.get("accountNumber1"));
//        fd.enterIFSC(ConfigReader.get("ifscCode1"));
//        Assert.assertTrue(fd.isFetchEnabled(), "Fetch should enable for valid data");
//    }

////
//    @Test(priority = 1)
//    public void verifyFetchAutoFillsFieldsAndMissingFilledFromConfig() throws InterruptedException {
//        fd.enterAccountNumber_0(ConfigReader.get("accountNumber1"));
//        fd.enterIFSC_0(ConfigReader.get("ifscCode1"));
////      fd.clickFetch();
//
//        fd.selectAccountType(ConfigReader.get("accountType1"));
//
//        fd.fillMissingFields(
//                ConfigReader.get("bankName1"),
//                ConfigReader.get("branchName1"),
//                ConfigReader.get("branchAddress1"),
//                ConfigReader.get("mobile1"),
//                ConfigReader.get("accHolderName")
//        );
//
//        fd.addAccountStatement();
//        fd.selectStatementYear(ConfigReader.get("statementYear"));
//        fd.uploadFile(ConfigReader.get("statement"));
//        fd.isUploadSuccess();
//        fd.clickUpload();
//        fd.markSettlement(); // only account so auto-settlement validation
//
////        fd.clickSaveAndContinue();
//    }

//
//    @Test(priority = 1)
//    public void verifyAutoSettlementForSingleAccount() throws InterruptedException {
//        
//        fd.enterAccountNumber_0(ConfigReader.get("accountNumber1"));
//        fd.enterIFSC_0(ConfigReader.get("ifscCode1"));
////        fd.clickFetch();
//
//        fd.selectAccountType(ConfigReader.get("accountType1"));
//        
//                fd.fillMissingFields(
//                        ConfigReader.get("bankName1"),
//                        ConfigReader.get("branchName1"),
//                        ConfigReader.get("branchAddress1"),
//                        ConfigReader.get("mobile1"),
//                        ConfigReader.get("accHolderName")
//                );
//        
//                fd.addAccountStatement();
//                fd.selectStatementYear(ConfigReader.get("statementYear"));
//                fd.uploadFile(ConfigReader.get("statement"));
//                fd.isUploadSuccess();
//                fd.clickUpload();
//                fd.markSettlement(); // only account so auto-settlement validation
//        
////                fd.clickSaveAndContinue();
//        Assert.assertTrue(fd.isFetchEnabled());
//        // checkbox should be auto selected (you can assert selected)
//    }

	@Test(priority = 1)
	public void verifyMultipleAccountsSettlementChoice() throws InterruptedException {

		// FIRST ACCOUNT
		fd.enterAccountNumber_0(data.getAccountNumber1());
		fd.enterIFSC_0(data.getIfscCode1());
//        fd.clickFetch();

		fd.selectAccountType_0(ConfigReader.get("accountType1"));

		fd.fillMissingFields_0(ConfigReader.get("bankName1"), ConfigReader.get("branchName1"),
				ConfigReader.get("branchAddress1"), ConfigReader.get("mobile1"), ConfigReader.get("accHolderName"));

		fd.addAccountStatement_0();
		fd.selectStatementYear(ConfigReader.get("statementYear"));
		fd.uploadFile(ConfigReader.get("statement"));
		fd.isUploadSuccess();
		fd.clickUpload();
		fd.clickAddBankAccount();
//        fd.markSettlement(); // only account so auto-settlement validation

//        fd.clickSaveAndContinue();

		// SECOND ACCOUNT
		fd.enterAccountNumber_1(data.getAccountNumber2());

		fd.enterIFSC_1(data.getIfscCode2());
//        fd.clickFetch();
		fd.selectAccountType_1(ConfigReader.get("accountType2"));

		fd.fillMissingFields_1(ConfigReader.get("bankName2"), ConfigReader.get("branchName2"),
				ConfigReader.get("branchAddress2"), ConfigReader.get("mobile2"), ConfigReader.get("accHolderName"));

		fd.addAccountStatement_1();
		fd.selectStatementYear(ConfigReader.get("statementYear"));
		fd.uploadFile(ConfigReader.get("statement"));
		fd.isUploadSuccess();
		fd.clickUpload();
//        fd.clickAddBankAccount();
//        fd.markSettlement();

//        fd.markSettlement(); // mark the second account as settlement

		fd.clickSaveAndContinue();
	}
//

//    @Test(priority = 1)

//    public void negativeTest_InvalidData_ShouldShowErrors() {
//        ExtentTest test = ExtentManager.getInstance().createTest("Invalid IFSC Validation Test");
//
//        try {
//            // Enter invalid data from config
//            fd.enterAccountNumber_0(ConfigReader.get("invalidAccount"));
//            fd.enterIFSC_0(ConfigReader.get("invalidIFSC"));
//            test.info("Entered invalid account number and IFSC code");
//
//            // Validate IFSC error message is displayed
//            String ifscError = fd.getIFSCErrMsg();
//            test.info("Captured IFSC error message: " + ifscError);
//
//            Assert.assertTrue(ifscError.contains("Enter a valid IFSC code") || ifscError.contains("invalid"), 
//                    "IFSC error message not shown for invalid input");
//
//            // Validate Fetch button remains disabled
////            Assert.assertFalse(fd.isFetchEnabled(), 
////                    "Fetch button should be disabled for invalid IFSC");
////            
//            test.pass("Invalid IFSC validation working correctly");
//
//        } catch (Exception e) {
//            test.fail("Test failed due to exception: " + e.getMessage());
//            Assert.fail("Exception occurred: " + e.getMessage());
//        }
//    }
//
//    

}
