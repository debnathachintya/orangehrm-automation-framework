package com.achintya.tests.base;

import com.achintya.automation.base.BaseTest;
import com.achintya.automation.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LaunchTest extends BaseTest {
    @Test
    public void launchBrowser() {
        driverFactory.getDriver().get(ConfigReader.getInstance().getUrl());
        String title = driverFactory.getDriver().getTitle();
        System.out.println(title);
    }
}
