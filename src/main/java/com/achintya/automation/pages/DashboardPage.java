package com.achintya.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    private final By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private final By profileMenu = By.cssSelector(".oxd-userdropdown-tab");
    private final By logout = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeader);
    }

    public LoginPage logout() {
        click(profileMenu);
        click(logout);
        return new LoginPage(driver);
    }
}
