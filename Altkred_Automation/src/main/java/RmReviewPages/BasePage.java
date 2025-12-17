package RmReviewPages;

import com.altkred.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);   // ⭐ VERY IMPORTANT
    }

    // ⭐ Scroll to element using WebElement
    public void scrollToElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
            Thread.sleep(400);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ⭐ Scroll to element using By locator
    public WebElement scrollToElement(By locator) {
        WebElement element = WaitUtils.waitForElementVisible(driver, locator);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);

        return element;
    }

    // ⭐ CLICK Wrapper + scroll
    public void click(By locator) {
        WebElement element = scrollToElement(locator);
        element.click();
    }

    // ⭐ TYPE Wrapper + scroll
    public void type(By locator, String text) {
        WebElement element = scrollToElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    // ⭐ Get Text Wrapper + scroll
    public String getText(By locator) {
        WebElement element = scrollToElement(locator);
        return element.getText().trim();
    }

    public boolean isDisplayed(By locator) {
        WebElement element = scrollToElement(locator);
        return element.isDisplayed();
    }
}
