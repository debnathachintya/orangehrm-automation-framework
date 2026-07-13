package com.achintya.automation.base;

import com.achintya.automation.drivers.DriverFactory;
import com.achintya.automation.drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected DriverFactory driverFactory;
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driverFactory = new DriverFactory();
        driverFactory.initializeDriver();
        driver = DriverManager.getDriver();
    }

    @AfterMethod
    public void tearDown() {
        //driverFactory.quitDriver();
    }
}
