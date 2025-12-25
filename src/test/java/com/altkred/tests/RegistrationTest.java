package com.altkred.tests;

import com.altkred.base.BaseTest;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.pages.RegistrationPage;
import com.altkred.utils.ExtentManager;
import com.altkred.utils.OnboardingData;
import com.altkred.utils.OnboardingDataManager;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test(priority = 1)
    public void verifyRegistrationFlow() throws InterruptedException {
        OnboardingData user = OnboardingDataManager.getInstance().getDataByIndex(0); // first user from Excel

        ExtentManager.getTest().info("Launching Registration Flow for: " + user.getWorkEmail());

        RegistrationPage reg = new RegistrationPage(driver);
        reg.clickRegistrationLink();
        reg.enterWorkEmail(user.getWorkEmail());
        reg.selectEntityType(user.getEntityIdType());
        reg.enterEntityId(user.getEntityIdNumber());
        reg.enterMobileNumber(user.getMobileNumber());
        reg.acceptTerms();
//        reg.handleCaptcha(); // manually bypass for test env
        reg.clickSignUp();

        OTPVerificationPage otp = new OTPVerificationPage(driver);
        Thread.sleep(3000);
        otp.enterMobileOtp();
        otp.enterEmailOtp();
        otp.verifyOTP();

        ExtentManager.getTest().pass("Registration flow completed successfully for: " + user.getWorkEmail());
    }
}





//package com.altkred.tests;
//
//import com.altkred.base.BaseTest;
//import com.altkred.pages.OTPVerificationPage;
//import com.altkred.pages.RegistrationPage;
//import com.altkred.utils.ConfigReader;
//import com.altkred.utils.ExtentManager;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//public class RegistrationTest extends BaseTest {
//
//    @Test(priority = 1)
//    public void verifyRegistrationFlow() throws InterruptedException {
//        ExtentManager.getTest().info("Launching Registration Flow...");
//
//        RegistrationPage reg = new RegistrationPage(driver);
//        reg.clickRegistrationLink();
//        reg.enterWorkEmail(ConfigReader.get("workEmail"));
//        reg.selectEntityType(ConfigReader.get("entityIdType"));
//        reg.enterEntityId(ConfigReader.get("entityIdNumber"));
//        reg.enterMobileNumber(ConfigReader.get("mobileNumber"));
//        reg.acceptTerms();
//        reg.handleCaptcha();
//        // CAPTCHA cannot be automated; manually bypass or disable for test env
//        reg.clickSignUp();
//        
//        String title = reg.getPageTitle();
//        System.out.println("Page title after registration: " + title);
//        OTPVerificationPage otp = new OTPVerificationPage(driver);
////        Assert.assertTrue(otp.isOtpPageDisplayed(), "OTP Page not displayed!");
//        Thread.sleep(3000);
//        otp.enterMobileOtp();
//        otp.enterEmailOtp();
//        otp.isOtpPageDisplayed();
//        otp.verifyOTP();
////      
//        ExtentManager.getTest().pass("Registration flow completed successfully");
//        
//    }
//}
//
//
//
//
//
//
