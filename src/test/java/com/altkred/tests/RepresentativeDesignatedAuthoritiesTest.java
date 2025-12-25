package com.altkred.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.altkred.base.BaseTest;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.DesignatedAuthoritiesPage;
import com.altkred.pages.EntityDetailsPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.pages.RepresentativeDesignatedAuthoritiesPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;

public class RepresentativeDesignatedAuthoritiesTest extends BaseTest{
	EntityDetailsPage entityDetails;
	RepresentativeDesignatedAuthoritiesPage da;
//	DesignatedAuthoritiesPage da;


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
//		Thread.sleep(4000);
		OTPVerificationPage otp = new OTPVerificationPage(driver);
//		Thread.sleep(4000);
		otp.enterMobileOtp();
		otp.enterEmailOtp();
		otp.verifyOTP();
//        otpPage.enterMobileOtp(ConfigReader.get("mobileOtp"));
//        otpPage.enterEmailOtp(ConfigReader.get("emailOtp"));
//        otpPage.submitOtp();

		entityDetails = new EntityDetailsPage(driver);
//		da = new DesignatedAuthoritiesPage(driver);

		da = new RepresentativeDesignatedAuthoritiesPage(driver);
		ExtentManager.getTest().info("Setup complete. Landed on Entity Details Page.");
	}
	


//	 @Test(priority = 1)
//   public void negativeTest_missingMandatoryFields() throws InterruptedException {
//
//   da.clickAddSignatory();
//   da.fillMissingField("John Doe", "neha.patel@test.com", "Female");
//   da.selectCinType("CIN");
//	da.enterCin("U12345MH2020PTC123456");
//	da.enterMobile("9876598989");
//	da.enterTelephone("02256321145");//
////	da.selectDOB_Above18();
//	da.selectDesignation("Managing Director");
//	da.address1("house number 222");
//	da.country("India");
//	da.state("Delhi");
//	da.city("Rohini");
//	da.pincode("122011");
//   da.identityProof("PAN Card");
//	da.IDnumber("CUPPP1234Q");
//	da.addressProof("Electricity Bill");
//	Thread.sleep(2000);
//	da.uploadAddProof(ConfigReader.get("addProofFile"));
//
//	da.uploadIdProof(ConfigReader.get("idProofFile"));
//
////	da.clickSave();//
//	
//	Assert.assertFalse(da.isSaveButtonEnabled(), "Save and Continue button should be disabled");
////       Assert.assertTrue(da.isErrorDisplayed(), "Error should appear for missing required fields.");
//   }
//
////	@Test(priority = 2)
//   public void negativeTest_invalidEmailFormat() {
//	da.clickAddSignatory();
//   da.fillMissingField("John Doe", "neha.pateltest.com", "Female");
//	da.selectDOB_Above18();
//	da.enterMobile("9876587698");
//	da.enterTelephone("02256321145");//
//	da.selectDesignation("Managing Director");
//	da.address1("house number 222");
//	da.country("India");
//	da.state("Delhi");
//	da.city("Rohini");
//	da.pincode("122011");
//   da.clickSave();
//   da.identityProof("PAN Card");
//	da.IDnumber("CUPPP1234Q");
//	da.addressProof("Electricity Bill");
//	Thread.sleep(2000);
//	da.uploadAddProof(ConfigReader.get("addProofFile"));
//	da.uploadIdProof(ConfigReader.get("idProofFile"));
//
//	Assert.assertFalse(da.isSaveButtonEnabled(), "Save and Continue button should be disabled");

//   }
//
//	@Test(priority = 3)
//	public void negativeTest_invalidMobileNumber() throws InterruptedException {
//
//		da.clickAddSignatory();
//		da.fillMissingField("John Doe", "neha.patel@test.com", "Female");
//		da.selectDOB_Above18();
//		da.enterMobile("98765");
//		da.enterTelephone("02256321145");//
//		da.selectDesignation("Managing Director");
//		da.address1("house number 222");
//		da.country("India");
//		da.state("Delhi");
//		da.city("Rohini");
//		da.pincode("122011");
//		da.clickSave();
//		da.identityProof("PAN Card");
//		da.IDnumber("CUPPP1234Q");
//		da.addressProof("Electricity Bill");
//		Thread.sleep(2000);
//		da.uploadAddProof(ConfigReader.get("addProofFile"));
//		da.uploadIdProof(ConfigReader.get("idProofFile"));
//		Assert.assertFalse(da.isSaveButtonEnabled(), "Save and Continue button should be disabled");
//	}

//   @Test(priority = 4)
//   public void negativeTest_invalidCINNumber() {
//
//       DesignatedAuthoritiesPage da = new DesignatedAuthoritiesPage(driver);
//
//       da.clickAddSignatory();
//       da.enterCin("ABC123"); // wrong CIN format
//       da.clickFetchDetails();
//       
//       
//
//       Assert.assertTrue(da.isErrorDisplayed(), "Invalid CIN should show error.");
//   }

//	
	@Test(priority = 5)
	public void positiveTest_addRepresentativeSuccessfully() throws InterruptedException {

		da.clickAddRepresentative();
		da.selectCinType("CIN");
		da.enterCin("U12345MH2020PTC123456");
//       da.clickFetchDetails();

		da.fillMissingField("John Doe", "neha@test.com", "Female");
		da.selectDOB_Above18();
		da.enterMobile("9876543210");
		da.enterTelephone("02256321145");
//
		da.selectDesignation("Managing Director");
//       da.enterFax("9876543210");

		// Contact details
		da.address1("house number 222");
		da.country("India");
		da.state("Delhi");
		da.city("Rohini");
		da.pincode("122011");

		// KYC documents
//		
		da.identityProof("PAN Card");
		da.IDnumber("CUPPP1234Q");
		da.addressProof("Electricity Bill");
		Thread.sleep(2000);
		da.uploadAddProof(ConfigReader.get("addProofFile"));

		da.uploadIdProof(ConfigReader.get("idProofFile"));
		da.clickSave();
		Thread.sleep(3000);
		da.enterMobileOtp();
		da.enterEmailOtp();
		da.submitOTP();
//       Assert.assertFalse(da.isErrorDisplayed(), "Form should submit successfully.");

	}


}

