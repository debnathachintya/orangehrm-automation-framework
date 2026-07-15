package com.achintya.automation.drivers;

import com.achintya.automation.config.ConfigReader;
import com.achintya.automation.constants.FrameworkConstants;
import com.achintya.automation.enums.BrowserType;
import org.openqa.selenium.WebDriver;

public class DriverFactory {

    public void initializeDriver() {
        ConfigReader config = ConfigReader.getInstance();
        String browserName = config.getBrowser();
        BrowserType browserType = BrowserType.valueOf(browserName.toUpperCase());
        BrowserFactory browserFactory = new BrowserFactory();
        WebDriver driver = browserFactory.createDriver(browserType);
        DriverManager.setDriver(driver);
        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().manage().timeouts()
                        .pageLoadTimeout(FrameworkConstants.PAGE_LOAD_TIMEOUT);
        DriverManager.getDriver().manage().deleteAllCookies();
    }

    public void quitDriver() {
        if(DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit();
            DriverManager.unloadDriver();
        }
    }
}
