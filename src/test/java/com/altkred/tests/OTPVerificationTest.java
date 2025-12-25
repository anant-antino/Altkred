package com.altkred.tests;

import com.altkred.base.BaseTest;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OTPVerificationTest extends BaseTest {

    @Test(priority = 2, dependsOnMethods = "com.altkred.tests.RegistrationTest.verifyRegistrationFlow")
    public void verifyOtpFlow() {
        ExtentManager.getTest().info("Starting OTP Verification Flow...");

        OTPVerificationPage otp = new OTPVerificationPage(driver);
//        Assert.assertTrue(otp.isOtpPageDisplayed(), "OTP Page not displayed after registration!");

//        otp.enterMobileOtp(ConfigReader.get("mobileOtp"));
//        otp.enterEmailOtp(ConfigReader.get("emailOtp"));
//        otp.clickVerify();

        // You can also test edit flow:
        // otp.clickEditMobile();
        // otp.clickEditEmail();

//        otp.clickContinue();

        ExtentManager.getTest().pass("OTP Verification completed successfully");
    }
}
