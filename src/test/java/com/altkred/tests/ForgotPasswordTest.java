package com.altkred.tests;

import com.altkred.base.BaseTest;
import com.altkred.pages.ForgotPasswordPage;
import com.altkred.pages.OTPVerificationPage;
import com.altkred.pages.SetNewPasswordPage;
import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;
import org.testng.annotations.Test;

public class ForgotPasswordTest extends BaseTest {

    @Test(priority = 3)
    public void verifyForgotPasswordFlow() throws InterruptedException {
        ExtentManager.getTest().info("Starting Forgot Password flow test...");

        ForgotPasswordPage forgot = new ForgotPasswordPage(driver);
        forgot.clickForgotPassword();
        forgot.enterEmail(ConfigReader.get("workEmail"));
        forgot.clickVerifyEmail();

        OTPVerificationPage otp = new OTPVerificationPage(driver);
        otp.enterMobileOtp(); // assuming single OTP flow for simplicity

        SetNewPasswordPage reset = new SetNewPasswordPage(driver);
        reset.setNewPassword("Alt@12345", "Alt@12345");
        reset.clickResetPassword();

        ExtentManager.getTest().pass("Forgot password flow completed successfully.");
    }
}
