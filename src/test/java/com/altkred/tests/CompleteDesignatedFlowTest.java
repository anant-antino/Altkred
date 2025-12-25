package com.altkred.tests;

import com.altkred.base.BaseTest;
import com.altkred.pages.*;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CompleteDesignatedFlowTest extends BaseTest {

	EntityDetailsPage entityDetails;
	DesignatedAuthoritiesPage signatory;
	RepresentativeDesignatedAuthoritiesPage representative;

	@BeforeMethod
	public void completeSetup() throws InterruptedException {

		ExtentManager.getTest().info("Starting full onboarding flow...");

		ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);
		continuePage.clickContinueRegistration();
		Assert.assertTrue(continuePage.isResumePageDisplayed(), "Continue Registration page not displayed");

		Thread.sleep(4000);
		continuePage.enterWorkEmail(ConfigReader.get("workEmail"));
		continuePage.selectEntityType(ConfigReader.get("entityIdType"));
		continuePage.enterEntityId(ConfigReader.get("entityIdNumber"));
		continuePage.enterMobileNumber(ConfigReader.get("mobileNumber"));
		continuePage.clickContinue();

		OTPVerificationPage otp = new OTPVerificationPage(driver);
		otp.enterMobileOtp();
		otp.enterEmailOtp();
		otp.verifyOTP();

		entityDetails = new EntityDetailsPage(driver);
		signatory = new DesignatedAuthoritiesPage(driver);
		representative = new RepresentativeDesignatedAuthoritiesPage(driver);

		ExtentManager.getTest().info("Setup complete. Ready to start test flows.");
	}

	@Test
	public void runSignatoryAndRepresentativeFlow() throws Exception {

		/*
		 * -------------------------------------------- 
		 * 2. Run REPRESENTATIVE FLOW
		 * --------------------------------------------
		 */

		representative.clickAddRepresentative();
		representative.selectCinType("CIN");
		representative.enterCin("U12345MH2020PTC123456");

		representative.fillMissingField("Jane Doe", "dirar93538@okcdeals.com", "Female");
		representative.selectDOB_Above18();
		representative.enterMobile("9876543211");
		representative.enterTelephone("02256321146");
		representative.selectDesignation("Managing Director");

		representative.address1("Street 111");
		representative.country("India");
		representative.state("Maharashtra");
		representative.city("Mumbai");
		representative.pincode("400001");

		representative.identityProof("PAN Card");
		representative.IDnumber("CUPPP1234Q");
		representative.addressProof("Electricity Bill");
		Thread.sleep(2000);

		representative.uploadAddProof(ConfigReader.get("addProofFile"));
		representative.uploadIdProof(ConfigReader.get("idProofFile"));
		representative.clickSave();

		representative.enterMobileOtp();
		representative.enterEmailOtp();
		representative.submitOTP();

		ExtentManager.getTest().pass("Representative flow completed successfully!");
		/*
		 * -------------------------------------------- 
		 * 1. Run SIGNATORY FLOW
		 * --------------------------------------------
		 */
		Thread.sleep(3000);
		signatory.clickAddSignatory();
		signatory.selectCinType("CIN");
		signatory.enterCin("U12345MH2020PTC123456");

		signatory.fillMissingField("John Doe", "user2@yopmail.com", "Female");
		signatory.selectDOB_Above18();
		signatory.enterMobile("9876543210");
		signatory.enterTelephone("02256321145");
		signatory.selectDesignation("Managing Director");

		signatory.address1("House 222");
		signatory.country("India");
		signatory.state("Delhi");
		signatory.city("Rohini");
		signatory.pincode("122011");

		signatory.identityProof("PAN Card");
		signatory.IDnumber("CUPPP1234Q");
		signatory.addressProof("Electricity Bill");
		Thread.sleep(2000);

		signatory.uploadAddProof(ConfigReader.get("addProofFile"));
		signatory.uploadIdProof(ConfigReader.get("idProofFile"));
		signatory.clickSave();

		signatory.enterMobileOtp();
		signatory.enterEmailOtp();
		signatory.submitOTP();
		
		Thread.sleep(3000);
		
		entityDetails.clickSaveAndContinue();
		
		ExtentManager.getTest().pass("Signatory flow completed successfully!");

	}
}
