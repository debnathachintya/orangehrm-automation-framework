package com.achintya.tests;

import com.achintya.automation.base.BaseTest;
import com.achintya.automation.config.ConfigReader;
import com.achintya.automation.pages.DashboardPage;
import com.achintya.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void verifySuccessfulLogin() {
        driver.get(ConfigReader.getInstance().getUrl());

        LoginPage loginPage = new LoginPage(driver);

        DashboardPage dashboard = loginPage.loginAs(
                ConfigReader.getInstance().getUsername(),
                ConfigReader.getInstance().getPassword()
        );

        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard page should be displayed after successful login.");

        loginPage = dashboard.logout();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed after logout.");
    }
}
