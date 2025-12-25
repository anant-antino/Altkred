package rm_review_test;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.altkred.pages.LoginPage;
import com.altkred.utils.ExcelUtils;
import com.altkred.base.BaseTest;
import com.altkred.pages.RmReviewPage.*;
//import com.altkred.pages.DashboardPage;
//import com.altkred.pages.RequestPage;
import com.altkred.utils.ExtentManager;

import RmReviewPages.ApplicationDetailEntityPage;

import RmReviewPages.DashboardPage;
import RmReviewPages.RequestPage;
import org.testng.annotations.BeforeMethod;

public class ApplicationDetailsTest extends BaseTest {
	DashboardPage dashboard;
	RequestPage requestPage;
	ApplicationDetailEntityPage detailPage;

	String applicationNo = "REG0008";

	@BeforeMethod
	public void loginToDashboard() throws InterruptedException {

		LoginPage login = new LoginPage(driver);

		// Fetching login data directly — OR you can use Excel
		login.enterEmail("rm@altkred.com");
		login.enterPassword("Rm@12345");

		Assert.assertTrue(login.isLoginBtnEnabled(), "Login button not enabled");

		login.clickLogin();
		login.verifyOTP();
		login.clickSubmitBtn();

		dashboard = new DashboardPage(driver);
		requestPage = dashboard.clickRequestTab();

		detailPage = new ApplicationDetailEntityPage(driver);
	}

//    @Test(priority = 1)
//    public void verifyNavigationToApplicationDetails() {
//
//        ExtentManager.getTest().info("TEST STARTED: verify Navigation To Application Details");
//        
//        requestPage.clickActiveRequestsTab();
//        requestPage.clickApplication(applicationNo);
//
//        ApplicationDetailPage detailPage = requestPage.clickViewButton(applicationNo);
//
//        Assert.assertNotNull(detailPage.getApplicationStatus(), "Application Status is NULL");
//        System.out.println("Application Status"+detailPage.getApplicationStatus());
//        Assert.assertNotNull(detailPage.getApplicationStage(), "Application Stage is NULL");
//        System.out.println("Application Stage"+detailPage.getApplicationStage());
//        
//        ExtentManager.getTest().pass("Navigation & basic fields verification passed");
//    }

//	@Test(priority = 1)
//	public void verifyEntityDetails() throws InterruptedException {
//
//		ExtentManager.getTest().info("TEST STARTED: verifyRequiredFieldsHaveData");
//
//		requestPage.clickActiveRequestsTab();
//		Thread.sleep(2000);
//		requestPage.clickApplication(applicationNo);
//		requestPage.clickViewButton(applicationNo);
//
//		String excelPath = System.getProperty("user.dir") + "\\src\\main\\resources\\testData\\EntityDetails.xlsx";
//		int row = 1;
//
//		String expEntity = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 0);
//
//		String expPAN = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 1);
//		String expType = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 2);
//		String expDOI = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 3);
//
//		String regA1 = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 10);
//		String regA2 = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 11);
//		String regCity = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 12);
//		String regState = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 13);
//		String regPin = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 14);
//		String regCountry = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 11);
//
////		String conName = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 19);
//		String conPhone = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 26);
//		String conEmail = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 27);
//		String conA1 = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 19);
////		String conA2 = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 20);
//		String conCity = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 24);
//		String conState = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 23);
//		String conPin = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 25);
//		String conCountry = ExcelUtils.getCellData(excelPath, "EntityDetails", row, 22);
//
//
//		Assert.assertTrue(detailPage.verifyBasicDetails(expEntity, expPAN, expType, expDOI),
//				"Basic details verification FAILED");
//		Assert.assertTrue(detailPage.verifyRegisteredAddress(regA1, regCity, regState, regPin, regCountry));
//		Assert.assertTrue(detailPage.verifyContactAddress( conPhone, conEmail, conA1, conCity, conState,
//				conPin, conCountry));
//  ExtentManager.getTest().pass("All required fields verified");

//	}



//	@Test(priority = 1)
//	public void negativeTest_EmptyFieldsShouldFail() throws InterruptedException {
//
//	    ExtentManager.getTest().info("TEST STARTED: negativeTest_EmptyFieldsShouldFail");
//	    requestPage.clickActiveRequestsTab();
//		Thread.sleep(2000);
//		requestPage.clickApplication(applicationNo);
//		requestPage.clickViewButton(applicationNo);
//
//	    boolean isAnyFieldEmpty = detailPage.areBasicDetailsEmptyOrMissing();
//
//	    Assert.assertTrue(isAnyFieldEmpty,
//	            "❌ Negative Test Failed: Fields are NOT empty but expected to be empty");
//
//	    ExtentManager.getTest().pass("✅ Negative Test Passed: Empty field validation working correctly");
//	}
	
	@Test(priority = 5)
	public void verifySameAsRegisteredAddressCheckboxSmartValidation() throws InterruptedException {

	    ExtentManager.getTest().info("TEST STARTED: verifySameAsRegisteredAddressCheckboxSmartValidation");

	    requestPage.clickActiveRequestsTab();
	    Thread.sleep(2000);
	    requestPage.clickApplication(applicationNo);
	    requestPage.clickViewButton(applicationNo);

	    boolean finalValidation = detailPage.validateContactAddressBasedOnCheckbox();

	    Assert.assertTrue(finalValidation,
	        "❌ Validation failed: Address mismatch when checkbox is CHECKED");

	    ExtentManager.getTest().pass("✅ Smart checkbox validation passed successfully");
	}





}
