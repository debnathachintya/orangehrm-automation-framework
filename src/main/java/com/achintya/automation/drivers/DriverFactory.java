package com.achintya.automation.drivers;

import com.achintya.automation.config.ConfigReader;
import com.achintya.automation.enums.BrowserType;
import org.openqa.selenium.WebDriver;

public class DriverFactory {
    private WebDriver driver;

    public void initializeDriver() {
        ConfigReader config = ConfigReader.getInstance();
        String browserName = config.getBrowser();
        BrowserType browserType = BrowserType.valueOf(browserName.toUpperCase());
        BrowserFactory browserFactory = new BrowserFactory();
        driver = browserFactory.createDriver(browserType);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void quitDriver() {
        if(driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
