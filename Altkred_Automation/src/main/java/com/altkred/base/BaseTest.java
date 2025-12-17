package com.altkred.base;

import com.altkred.utils.ConfigReader;
import com.altkred.utils.ExtentManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;

    @BeforeSuite
    public void beforeSuite() {
        // Load config only once before the entire suite starts
        ConfigReader.loadConfig();
    }

    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setup(@Optional("") String browser) {
    	System.out.println("Browser"+ browser);
        String browserToUse = browser.isEmpty() ? ConfigReader.get("browser") : browser;
        driver = DriverManager.initDriver(browserToUse);

        ExtentManager.createTest(this.getClass().getSimpleName());

        // Load URL from config.properties
        driver.get(ConfigReader.get("app.url"));
    }

//    @AfterMethod(alwaysRun = true)
//    public void tearDown() {
//        DriverManager.quitDriver();
//        ExtentManager.flush();
//    }
}
