package com.achintya.tests;

import com.achintya.automation.base.BaseTest;
import com.achintya.automation.config.ConfigReader;
import org.testng.annotations.Test;

public class LaunchTest extends BaseTest {
    @Test
    public void launchBrowser() {
        driver.get(ConfigReader.getInstance().getUrl());
        String title = driver.getTitle();
        System.out.println(title);
    }
}
