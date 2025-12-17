package com.altkred.pages;

import com.altkred.utils.ExtentManager;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApplicationReceivedPage {

    private WebDriver driver;
    private WebDriverWait wait;
    
    private By acknowledegeSideTab = By.xpath("//button[5]");
    private By applicationNumber = By.xpath("//p//span[contains(.,'REG')]");

    @FindBy(xpath = "//h2[contains(.,'Application Recieved')]")
    private WebElement title;

//    @FindBy(xpath = "//p//span[contains(.,'REG')]")
//    private WebElement applicationNumber;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement doneBtn;
    
   
    
    public ApplicationReceivedPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public void acknowledgeSideTabClick() {
        try {
            ExtentManager.getTest().info("Trying to click on Acknowledgement side tab");

//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Wait for visibility
            WebElement tabElement = wait.until(ExpectedConditions.visibilityOfElementLocated(acknowledegeSideTab));

            // Scroll into view
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tabElement);

            // Wait until clickable
            WebElement tab= wait.until(ExpectedConditions.elementToBeClickable(tabElement));
            tab.click();
            ExtentManager.getTest().pass("Clicked on Acknowledgement side tab successfully");

        } catch (Exception e) {

            ExtentManager.getTest().fail("Failed to click Acknowledgement side tab: " + e.getMessage());

            // JS click as fallback
            try {
                WebElement tabElement = driver.findElement(acknowledegeSideTab);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tabElement);
                ExtentManager.getTest().info("Clicked using JavaScript fallback");
            } catch (Exception jsEx) {
                ExtentManager.getTest().fail("JS fallback also failed: " + jsEx.getMessage());
            }

            throw e;
        }
    }


//    public String getApplicationNumber() {
//        String appNum = applicationNumber.toString();
//        System.out.println("Application number "+ appNum);
//        ExtentManager.getTest().info("Captured Application Number from popup: " + appNum);
//        return appNum;
//    }
    
    public String getApplicationNumber() {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(applicationNumber)
        );

        String appNum = element.getText().trim();

        ExtentManager.getTest().pass("Application Number captured: " + appNum);

        return appNum;
    }

    

    public void clickDone() {
        ExtentManager.getTest().info("Clicking Done button");
        doneBtn.click();
    }

    public boolean isPopupDisplayed() {
        boolean status = title.isDisplayed();
        ExtentManager.getTest().info("Application Received popup visible: " + status);
        return status;
    }
}
