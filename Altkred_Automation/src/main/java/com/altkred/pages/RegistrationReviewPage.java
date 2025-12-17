package com.altkred.pages;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.altkred.utils.ExtentManager;

public class RegistrationReviewPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By applicationNumber = By.xpath("(//span[@class='text-blue-100 font-bold cursor-pointer'])");
    private By stageNames = By.xpath("//div[@class='flex flex-col py-2']//p[contains(@class,'text-sm font-medium leading-4.5 text-neutral-100')]");
    private By underReviewStatuses = By.xpath("(//p[contains(text(),'Under Review')])");
    private By reviewRemarks = By.xpath("(//p[contains(text(),'No action required')])");
    private By allBox = By.xpath("//button[@role='checkbox']");
    private By saveAndContinueBtn = By.xpath("//button[contains(.,'Save') and contains(.,'Continue')]");

    public RegistrationReviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getApplicationNumber() {
        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(applicationNumber));
        String appNum = ele.getText().trim();
        ExtentManager.getTest().info("Fetched Application Number: " + appNum);
        return appNum;
    }

    public List<String> getStageNames() {
        List<WebElement> stages = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(stageNames));
        System.out.println("number of stages"+stages.size());
        List<String> stageList = stages.stream().map(WebElement::getText).collect(Collectors.toList());
        ExtentManager.getTest().info("Stages found: " + stageList);
        return stageList;
    }

    public int getUnderReviewCount() {
        int count = driver.findElements(underReviewStatuses).size();
        ExtentManager.getTest().info("Under Review Count: " + count);
        return count;
    }

    public int getRemarksCount() {
        int count = driver.findElements(reviewRemarks).size();
        ExtentManager.getTest().info("Remarks Count: " + count);
        return count;
    }

    public int getTotalCheckboxes() {
        int size = driver.findElements(allBox).size();
        ExtentManager.getTest().info("Total Checkboxes: " + size);
        return size;
    }

    public void clickCheckboxByIndex(int index) {
        List<WebElement> boxes = driver.findElements(allBox);
        boxes.get(index).click();
        ExtentManager.getTest().info("Clicked checkbox at index: " + index);
    }

    // NEW: Uncheck checkbox (React toggles on click)
    public void uncheckCheckbox(int index) {
        List<WebElement> boxes = driver.findElements(allBox);
        boxes.get(index).click();
        ExtentManager.getTest().info("Unchecked checkbox at index: " + index);
    }

    public boolean isSaveButtonEnabled() {
        boolean status = driver.findElement(saveAndContinueBtn).isEnabled();
        ExtentManager.getTest().info("Save & Continue button enabled state: " + status);
        return status;
    }
}
