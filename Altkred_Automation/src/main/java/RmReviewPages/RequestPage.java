package RmReviewPages;

///package com.altkred.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.altkred.utils.ExtentManager;

public class RequestPage extends BasePage {

    private By activeRequestsTab = By.xpath("//button[contains(.,'Active Requests')]");

    private String applicationXpath = "//td[contains(text(),'%s')]";
    private String viewButtonXpath = "//td[contains(text(),'%s')]/following-sibling::td//button[contains(.,'View')]";

    public RequestPage(WebDriver driver) {
        super(driver);
    }

    public void clickActiveRequestsTab() {
        click(activeRequestsTab);
        ExtentManager.getTest().info("Active Requests tab clicked");
    }

    public void clickApplication(String applicationNo) {
        By app = By.xpath(String.format(applicationXpath, applicationNo));
        click(app);
        ExtentManager.getTest().info("Clicked Application No: " + applicationNo);
    }

    public ApplicationDetailEntityPage clickViewButton(String applicationNo) {
        By viewBtn = By.xpath(String.format(viewButtonXpath, applicationNo));
        click(viewBtn);
        ExtentManager.getTest().info("Clicked View button for " + applicationNo);
        return new ApplicationDetailEntityPage(driver);
    }
}
