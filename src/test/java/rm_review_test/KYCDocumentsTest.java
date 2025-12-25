package rm_review_test;


import com.altkred.base.BaseTest;
import com.altkred.pages.LoginPage;
import com.altkred.utils.ExcelUtils;

import RmReviewPages.ApplicationDetailEntityPage;
import RmReviewPages.DashboardPage;
import RmReviewPages.KYCDocumentsPage;
//import RmReviewPages.KYBDocumentsPage;
//import RmReviewPages.KYCDocumentsPage;
import RmReviewPages.RequestPage;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class KYCDocumentsTest extends BaseTest {
	DashboardPage dashboard;
	RequestPage requestPage;
	ApplicationDetailEntityPage detailPage;
//	KYCDocumentsPage page;
	KYCDocumentsPage page;

	String applicationNo = "REG0008";

	@BeforeMethod
	public void loginToDashboard() throws InterruptedException {

		LoginPage login = new LoginPage(driver);

		// Fetching login data directly — OR you can use Excel
		login.enterEmail("smita@antino.com");
		login.enterPassword("Rm@12345");

		Assert.assertTrue(login.isLoginBtnEnabled(), "Login button not enabled");

		login.clickLogin();
		login.verifyOTP();
		login.clickSubmitBtn();

		dashboard = new DashboardPage(driver);
		requestPage = dashboard.clickRequestTab();

		detailPage = new ApplicationDetailEntityPage(driver);
//		page = new KYCDocumentsPage(driver);
	}

//
//    @Test(priority = 1)
//    public void validateKYCDocumentPreviewAndDownloadForAllDocs() throws Exception {
//
//
//        requestPage.clickActiveRequestsTab();
//	    Thread.sleep(2000);
//	    requestPage.clickApplication(applicationNo);
//	    requestPage.clickViewButton(applicationNo);
//	    detailPage.clickContiue();
//	    KYCDocumentsPage page = new KYCDocumentsPage(driver);
//
//	    String sheetName = "Sheet1";
//	    int row = 1;
//        String excelPath = System.getProperty("user.dir") + "\\src\\main\\resources\\testdata\\KYBDocumentData.xlsx";
//        while (true) {
//
//            String testCase = ExcelUtils.getCellData(excelPath, "Sheet1", row, 1);
//
//            // ✅ Stop execution when blank row is hit
//            if (testCase == null || testCase.trim().isEmpty()) {
//                System.out.println("✅ No more test data. Stopping execution.");
//                break;
//            }
//
//            String documentName     = ExcelUtils.getCellData(excelPath, "Sheet1", row, 2);
//            System.out.println("Executing TestCase: " + testCase);
//            String fileName         = ExcelUtils.getCellData(excelPath, "Sheet1", row, 3);
//            System.out.println("Document Name: " + documentName);
//            String section          = ExcelUtils.getCellData(excelPath, "Sheet1", row, 4);
//            System.out.println("File Name: " + fileName);
//            String previewExpected  = ExcelUtils.getCellData(excelPath, "Sheet1", row, 5);
//            System.out.println("Preview Expected: " + previewExpected);
//            String downloadExpected = ExcelUtils.getCellData(excelPath, "Sheet1", row, 6);
//            System.out.println("Download Expected: " + downloadExpected);
//
//            System.out.println("\n========================================");
//            System.out.println("Executing TestCase: " + testCase);
//            System.out.println("Document Name: " + documentName);
//            System.out.println("File Name: " + fileName);
//            System.out.println("Section: " + section);
//            System.out.println("Preview Expected: " + previewExpected);
//            System.out.println("Download Expected: " + downloadExpected);
//            System.out.println("========================================\n");
//
//            boolean isPreviewExpected  = previewExpected.equalsIgnoreCase("YES");
//            boolean isDownloadExpected = downloadExpected.equalsIgnoreCase("YES");
//
//            page.validatePreviewAndDownload(
//                    documentName,
//                    fileName,
//                    section,
//                    isPreviewExpected,
//                    isDownloadExpected
//            );
//
//            row++; // ✅ Move to next row
//        }
//    }
//    @Test
//    public void verifyKYBDocumentsFromExcel() throws InterruptedException {
//    	requestPage.clickActiveRequestsTab();
//	    Thread.sleep(2000);
//	    requestPage.clickApplication(applicationNo);
//	    requestPage.clickViewButton(applicationNo);
//	    detailPage.clickContiue();
//        page = new KYCDocumentsPage(driver);
//
//        String excelPath = System.getProperty("user.dir") + "\\src\\main\\resources\\testdata\\kyb_documents.xlsx";
//        String sheetName = "KYB";
//
//        for (int i = 1; i <= 4; i++) {
//
//            String section = ExcelUtils.getCellData(excelPath, sheetName, i, 0);
//            String docType = ExcelUtils.getCellData(excelPath, sheetName, i, 1);
//            String docName = ExcelUtils.getCellData(excelPath, sheetName, i, 2);
//            String fileName = ExcelUtils.getCellData(excelPath, sheetName, i, 3);
//
//            boolean result = page.validateKycDocument(section, docType, fileName);
//
//            
//            Assert.assertTrue(result, 
//                "❌ Verification Failed for: " + section + " | " + docType + " | " + fileName);
//
//            System.out.println("✅ Verified: " + section + " → " + docType + " → " + fileName);
//        }
//    }
    
//
//    @Test(priority = 2)
//    public void verifyPreviewAndDownloadForAllKYCDocuments() throws InterruptedException {
//
//        requestPage.clickActiveRequestsTab();
//        Thread.sleep(2000);
//        requestPage.clickApplication(applicationNo);
//        requestPage.clickViewButton(applicationNo);
//        detailPage.clickContiue();
//
//        KYCDocumentsPage page = new KYCDocumentsPage(driver);
//        page.verifyPreviewAndDownloadForAllDocuments();
//    }

	@Test(priority = 3)
	public void verifyDownloadDoesNotStartForInvalidDocuments() throws Exception {

	    requestPage.clickActiveRequestsTab();
	    Thread.sleep(2000);
	    requestPage.clickApplication(applicationNo);
	    requestPage.clickViewButton(applicationNo);
	    detailPage.clickContiue();

	    KYCDocumentsPage page = new KYCDocumentsPage(driver);

	    boolean downloadStatus = page. validateDownloadForAllDocuments();

	    Assert.assertFalse(downloadStatus,
	            "❌ Download started for invalid document!");
	}

}
