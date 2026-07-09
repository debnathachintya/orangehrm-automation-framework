package com.achintya.automation.base;

import com.achintya.automation.drivers.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected DriverFactory driverFactory;

    @BeforeMethod
    public void setUp() {
        driverFactory = new DriverFactory();
        driverFactory.initializeDriver();
    }

    @AfterMethod
    public void tearDown() {
        driverFactory.quitDriver();
    }
}
