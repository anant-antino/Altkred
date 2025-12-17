package RmReviewPages;


import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class KYCDocumentsPage {

    WebDriver driver;
    WebDriverWait wait;

    public KYCDocumentsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ✅ GENERIC LOCATORS (YOUR REQUIRED FORMAT)
    private By documentType(String type) {
        return By.xpath("//h2[normalize-space()='" + type + "']");
    }

    private By documentName(String docName) {
        return By.xpath("//p[normalize-space()='" + docName + "']");
    }

    private By attachedFile(String docName) {
        return By.xpath(
            "//p[contains(text(),'" + docName + "')]");
    }

    // ✅ SCROLL METHOD
    public void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    // ✅ MASTER VALIDATION METHOD (WORKS FOR ALL ROWS)
    public boolean validateKycDocument(String docType, String docName, String expectedFileName) {

        try {
            // ✅ Scroll & validate Document Type
       
            By typeLocator = documentType(docType);
            wait.until(ExpectedConditions.visibilityOfElementLocated(typeLocator));
            scrollToElement(typeLocator);
            System.out.println("✅ Document Type   : " + docType);


            // ✅ Scroll & validate Document Name
            By nameLocator = documentName(docName);
            wait.until(ExpectedConditions.visibilityOfElementLocated(nameLocator));
            scrollToElement(nameLocator);
            System.out.println("✅ Document Name   : " + docName);

            // ✅ Validate File Name
            By fileLocator = attachedFile(docName);
            wait.until(ExpectedConditions.visibilityOfElementLocated(fileLocator));
            System.out.println("✅ Expected File   : " + expectedFileName);

            String actualFileName =
                    driver.findElement(fileLocator).getText().trim();
            System.out.println("✅ Actual File     : " + actualFileName);

            System.out.println("✅ Document Type   : " + docType);
            System.out.println("✅ Document Name   : " + docName);
            System.out.println("✅ Expected File   : " + expectedFileName);
            System.out.println("✅ Actual File     : " + actualFileName);

            return actualFileName.equalsIgnoreCase(expectedFileName);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
