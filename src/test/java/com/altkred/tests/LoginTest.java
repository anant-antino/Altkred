package com.altkred.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.altkred.base.BaseTest;
import com.altkred.pages.LoginPage;
import com.altkred.utils.ExcelUtils;

public class LoginTest extends BaseTest {

	String excelPath = System.getProperty("user.dir") + "\\src\\main\\resources\\testData\\LoginData.xlsx";

	@DataProvider(name = "loginData")
	public Object[][] getData() {

		return new Object[][] { { ExcelUtils.getCellData(excelPath, "Sheet1", 1, 1),
				ExcelUtils.getCellData(excelPath, "Sheet1", 1, 2), ExcelUtils.getCellData(excelPath, "Sheet1", 1, 3)
//            },
//            { ExcelUtils.getCellData(excelPath, "Sheet1", 2, 1),
//              ExcelUtils.getCellData(excelPath, "Sheet1", 2, 2),
//              ExcelUtils.getCellData(excelPath, "Sheet1", 2, 3)
////            },
//            { ExcelUtils.getCellData(excelPath, "Sheet1", 3, 1),
//              ExcelUtils.getCellData(excelPath, "Sheet1", 3, 2),
//              ExcelUtils.getCellData(excelPath, "Sheet1", 3, 3)
//            },
//            { ExcelUtils.getCellData(excelPath, "Sheet1", 4, 1),
//              ExcelUtils.getCellData(excelPath, "Sheet1", 4, 2),
//              ExcelUtils.getCellData(excelPath, "Sheet1", 4, 3)
				} };
	}

	@Test(dataProvider = "loginData")
	public void verifyLogin(String email, String password, String expected) throws InterruptedException {

		LoginPage login = new LoginPage(driver);

		login.enterEmail(email);
		login.enterPassword(password);
		Thread.sleep(3000);
//		System.out.println("login button"+login.isLoginBtnEnabled());
		Assert.assertTrue(login.isLoginBtnEnabled(), "Login button should be enabled");
		System.out.println("LogIn button clicked");
		login.clickLogin();
		login.verifyOTP();
		login.clickSubmitBtn();
		if (expected.equalsIgnoreCase("Success")) {
			Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		} else {
			Assert.assertTrue(driver.getPageSource().contains("Invalid"));
		}
	}
}
