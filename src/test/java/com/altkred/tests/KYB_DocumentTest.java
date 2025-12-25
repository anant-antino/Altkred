package com.altkred.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.altkred.base.BaseTest;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.EntityAddressPage;
import com.altkred.pages.EntityDetailsPage;
import com.altkred.pages.KYB_DocumentsPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;
import com.altkred.utils.OnboardingData;
import com.altkred.utils.OnboardingDataManager;

public class KYB_DocumentTest extends BaseTest {

	EntityAddressPage entityAddress;
	EntityDetailsPage entityDetails;
	KYB_DocumentsPage kybDoc;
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

//	@Test(priority = 1, description = "Verify pages without attaching any document")
//
//	public void testP01_FilesNotAtteched() throws InterruptedException {
//		ExtentManager.getTest().info("Starting testP01: Click the Save and contiune butoon wilthout any atteched file");
//		Thread.sleep(3000);
//
//		// Action: Attempt to click Save and Continue without filling anything
//		entityDetails.clickSaveAndContinue();
//
//		
//		int expectedRequiredCount = 3;
//
//		// Verify the count of "This field is required" messages
//		int actualRequiredCount = kybDoc.getRequiredFieldValidationCount();
//
//		Assert.assertEquals(actualRequiredCount, expectedRequiredCount, "Assertion Failed: Expected "
//				+ expectedRequiredCount + " required field validation messages, but found " + actualRequiredCount);
//
//		// Verify both key buttons are DISABLED
////		Assert.assertFalse(entityDetails.isAddEntityIdButtonEnabled(),
////				"Assertion Failed: 'Add Entity ID' button should be DISABLED.");
//////      Assert.assertFalse(entityDetails.isSaveAndContinueButtonEnabled(), "Assertion Failed: 'Save and Continue' button should be DISABLED.");
//
//		ExtentManager.getTest()
//				.pass("✅ Required field validation is correctly displayed, and all the error message shown correctly");
//
//		// Required fields
//
//	}

	@Test(priority = 2, description = "Complete with all required attached files")

//	public void testP02_attechedAllFiels() throws InterruptedException {
//		Thread.sleep(3000);
//		ExtentManager.getTest().info("Starting testP02: Complete with all required atteched file");
//		Thread.sleep(3000);
//		entityDetails.clickSaveAndContinue();
//		boolean isErrorStillVisible = kybDoc.isErrorVisibleForIdentityProof();
//		while(isErrorStillVisible) {
//			kybDoc.clickAddIdentityProof();
//			if(ConfigReader.get("CompanyPan").equalsIgnoreCase("Company PAN")) {
//			kybDoc.selectIdentityProof(ConfigReader.get("CompanyPan"));
//			kybDoc.uploadFile(ConfigReader.get("companyPAN"));
//			kybDoc.clickUpload();
//			}
//			else if(ConfigReader.get("CertificateOfIncorporation").equalsIgnoreCase("Certificate of Incorporation")) {
//				Thread.sleep(3000);
//				kybDoc.selectIdentityProof(ConfigReader.get("CertificateOfIncorporation"));
//				kybDoc.uploadFile(ConfigReader.get("companyPAN"));
//				kybDoc.clickUpload();
//			}
////			kybDoc.clickAddIdentityProof();
////			kybDoc.selectDocumentType(ConfigReader.get("Company_PAN"));
//		
//		        
//			Assert.assertTrue(kybDoc.isUploadSuccess(), "Upload success message not visible!");
//
//		}
//	    Assert.assertFalse(isErrorStillVisible, "Error message is still displayed even after uploading required document!");
//		
//	}

	public void testP02_attechedAllFiels() throws InterruptedException {
		ExtentManager.getTest().info("Starting testP02: Complete with all required attached files");
		Thread.sleep(3000);

		// Step 1: Try clicking Save and Continue first
		entityDetails.clickSaveAndContinue();

		// Step 2: Check if error is visible for missing document
		boolean isErrorStillVisible = kybDoc.isErrorVisibleForIdentityProof();

		// Step 3: Define array of documents from config (comma-separated list)
		String[] docTypes = ConfigReader.get("docTypes").split(",");
		String[] docFiles = ConfigReader.get("docFiles").split(",");
		System.out.println(docTypes.length);
		int index = 0;

		// Step 4: While error is visible → upload next available document
		while (isErrorStillVisible && index < docTypes.length) {
			String currentDocType = docTypes[index].trim();
			String currentDocFile = docFiles[index].trim();
			System.out.println(currentDocType);
			ExtentManager.getTest().info("Trying to upload document: " + currentDocType);
//			Thread.sleep(2000);
			kybDoc.clickAddIdentityProof();
//			Thread.sleep(2000);
			kybDoc.clickdropdown();
//			Thread.sleep(2000);
			kybDoc.selectIdentityProof(currentDocType);
			kybDoc.uploadFile(currentDocFile);
			kybDoc.clickUpload();
			Thread.sleep(3000);
			entityDetails.clickSaveAndContinue();

			// Step 5: Check if the dropdown actually contains this document type
//	        if (kybDoc.isDocumentTypePresent(currentDocType)) {
//	        	System.out.println(currentDocType);
//	        	Thread.sleep(2000);
//	        	
//
//	            Assert.assertTrue(kybDoc.isUploadSuccess(), "Upload success message not visible for " + currentDocType);
//	        } 
////	        else {
////	            ExtentManager.getTest().warning("Document type not found in dropdown: " + currentDocType + ". Trying next...");
////	        }

			// Step 6: Click Save and Continue again to verify if error still exists
			Thread.sleep(1500);
			isErrorStillVisible = kybDoc.isErrorVisibleForIdentityProof();

			index++;
		}

		kybDoc.clickAddAddressProof();
		kybDoc.clickdropdown();
//		Thread.sleep(2000);
		kybDoc.selectAddressProof(ConfigReader.get("addressTypes"));
		kybDoc.uploadFile(ConfigReader.get("addressFiles"));
		kybDoc.clickUpload();
		Thread.sleep(3000);
		// Step 7: Final validation
		int cIndex = 0;
		String[] certificateTypes = ConfigReader.get("certificateTypes").split(",");
		String[] certificateFiles = ConfigReader.get("certificateFiles").split(",");

		while (isErrorStillVisible && cIndex < docTypes.length) {
			String currentDocType = certificateTypes[cIndex].trim();
			String currentDocFile = certificateFiles[cIndex].trim();
			System.out.println(currentDocType);
			ExtentManager.getTest().info("Trying to upload document: " + currentDocType);
//			Thread.sleep(2000);
			kybDoc.clickAddCertificateProof();
//			Thread.sleep(2000);
			kybDoc.clickdropdown();
//			Thread.sleep(2000);
			kybDoc.selectEntityCertificate(currentDocType);
			kybDoc.uploadFile(currentDocFile);
			kybDoc.clickUpload();
			Thread.sleep(3000);
			entityDetails.clickSaveAndContinue();

			// Step 5: Check if the dropdown actually contains this document type
//	        if (kybDoc.isDocumentTypePresent(currentDocType)) {
//	        	System.out.println(currentDocType);
//	        	Thread.sleep(2000);
//	        	
//
//	            Assert.assertTrue(kybDoc.isUploadSuccess(), "Upload success message not visible for " + currentDocType);
//	        } 
////	        else {
////	            ExtentManager.getTest().warning("Document type not found in dropdown: " + currentDocType + ". Trying next...");
////	        }

			// Step 6: Click Save and Continue again to verify if error still exists
			Thread.sleep(1500);
			isErrorStillVisible = kybDoc.isErrorVisibleForIdentityProof();

			index++;
		}

		Assert.assertFalse(isErrorStillVisible,
				"Error message is still displayed even after uploading all required documents!");
		ExtentManager.getTest().pass("All required documents uploaded successfully.");
	}

}
