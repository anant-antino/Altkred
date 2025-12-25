package com.altkred.tests;

import com.altkred.base.BaseTest;
//import com.altkred.model.OnboardingData;
import com.altkred.pages.ContinueRegistrationPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.utils.ExtentManager;
import com.altkred.utils.OnboardingData;
import com.altkred.utils.OnboardingDataManager;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ContinueRegistrationTest extends BaseTest {

    @Test(priority = 1)
    public void verifyContinueRegistrationFlow() throws InterruptedException {

        // Fetch Excel data from OnboardingDataManager
        OnboardingData data = OnboardingDataManager.getInstance().getDataByIndex(0);

        ExtentManager.getTest().info("Starting Continue Registration for " + data.getWorkEmail());

        ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);

        continuePage.clickContinueRegistration();
        Assert.assertTrue(
                continuePage.isResumePageDisplayed(),
                "Continue Registration page not displayed"
        );

        // Fill details from Excel file
        continuePage.enterWorkEmail(data.getWorkEmail());
        continuePage.selectEntityType(data.getEntityIdType());
        continuePage.enterEntityId(data.getEntityIdNumber());

        Thread.sleep(2000);
        continuePage.enterMobileNumber(data.getMobileNumber());
        continuePage.clickContinue();

        // OTP Page Flow
        OTPVerificationPage otpPage = new OTPVerificationPage(driver);
        otpPage.enterMobileOtp();
        otpPage.enterEmailOtp();
        otpPage.verifyOTP();

        ExtentManager.getTest().pass(
                "Continue Registration completed successfully for → " + data.getWorkEmail()
        );
    }
}

















//package com.altkred.tests;
//
//import com.altkred.base.BaseTest;
//import com.altkred.dataproviders.RegistrationDataProvider;
//import com.altkred.model.UserData;
//import com.altkred.pages.ContinueRegistrationPage;
//import com.altkred.pages.OTPVerificationPage;
//import com.altkred.utils.ExtentManager;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//public class ContinueRegistrationTest extends BaseTest {
//
//    @Test(priority = 1, dataProvider = "registrationUsers",
//          dataProviderClass = RegistrationDataProvider.class)
//    public void verifyContinueRegistrationFlow(UserData user) throws InterruptedException {
//
//        if (!user.isRegistered) {
//            ExtentManager.getTest().warning(
//                "User NOT registered → Skipping Continue Registration: " + user.workEmail
//            );
//            return;
//        }
//
//        ExtentManager.getTest().info("Starting Continue Registration for " + user.workEmail);
//
//        ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);
//
//        continuePage.clickContinueRegistration();
//        Assert.assertTrue(continuePage.isResumePageDisplayed(),
//                "Continue Registration page not displayed");
//
//        continuePage.enterWorkEmail(user.workEmail);
//        continuePage.selectEntityType(user.entityType);
//        continuePage.enterEntityId(user.entityId);
//
//        Thread.sleep(2000);
//        continuePage.enterMobileNumber(user.mobileNumber);
//        continuePage.clickContinue();
//
//        OTPVerificationPage otp = new OTPVerificationPage(driver);
//        otp.enterMobileOtp();
//        otp.enterEmailOtp();
//        otp.verifyOTP();
//
//        ExtentManager.getTest().pass(
//                "Continue Registration completed for: " + user.workEmail
//        );
//    }
//}
//
//
//
//
//
//
//
//
////package com.altkred.tests;
////
////import com.altkred.base.BaseTest;
////import com.altkred.pages.ContinueRegistrationPage;
////import com.altkred.pages.OTPVerificationPage;
////import com.altkred.utils.ConfigReader;
////import com.altkred.utils.ExtentManager;
////import org.testng.Assert;
////import org.testng.annotations.Test;
////
////public class ContinueRegistrationTest extends BaseTest {
////
////    @Test(priority = 1)
////    public void verifyContinueRegistrationFlow() throws InterruptedException {
////        ExtentManager.getTest().info("Starting Continue Registration flow...");
////
////        ContinueRegistrationPage continuePage = new ContinueRegistrationPage(driver);
////        continuePage.clickContinueRegistration();
////        Assert.assertTrue(continuePage.isResumePageDisplayed(), "Continue Registration page not displayed");
////
////        continuePage.enterWorkEmail(ConfigReader.get("workEmail"));
////        continuePage.selectEntityType(ConfigReader.get("entityIdType"));
////        continuePage.enterEntityId(ConfigReader.get("entityIdNumber"));
////        Thread.sleep(2000);
////        continuePage.enterMobileNumber(ConfigReader.get("mobileNumber"));
////        continuePage.clickContinue();
////
////        OTPVerificationPage otp = new OTPVerificationPage(driver);
////        otp.enterMobileOtp();
////        otp.enterEmailOtp();
////        otp.verifyOTP();
////
////        ExtentManager.getTest().pass("Continue Registration flow completed successfully");
////    }
////}
