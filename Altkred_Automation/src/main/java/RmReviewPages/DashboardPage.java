package RmReviewPages;

//package com.altkred.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.altkred.utils.ExtentManager;

public class DashboardPage extends BasePage {

    private By requestTab = By.xpath("//span[normalize-space()='Request']");
    
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public RequestPage clickRequestTab() {
        click(requestTab);
        ExtentManager.getTest().info("Clicked Request side tab");
        return new RequestPage(driver);
    }
}

