package com.achintya.automation.drivers;

import com.achintya.automation.enums.BrowserType;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {
    public WebDriver createDriver(BrowserType browserType) {
        switch (browserType) {
            case CHROME:
                return new ChromeDriver();
            case EDGE:
                return new EdgeDriver();
            case FIREFOX:
                return new FirefoxDriver();
            default:
                throw new IllegalArgumentException("Unsupported Browser: "+browserType);
        }
    }
}
