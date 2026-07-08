package com.achintya.automation.drivers;

import com.achintya.automation.config.ConfigReader;
import org.openqa.selenium.WebDriver;

public class DriverFactory {
    private WebDriver driver;

    public void initializeDriver() {
        ConfigReader config = ConfigReader.getInstance();
        String browserName = config.getBrowser();
        BrowserType browserType = BrowserType.valueOf(browserName.toUpperCase());
        BrowserFactory factory = new BrowserFactory();
        driver = factory.createDriver(browserType);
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
