package com.achintya.automation.pages;

import com.achintya.automation.utilities.WaitUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected final WebDriver driver;
    protected final WaitUtility waitUtility;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtility = new WaitUtility(driver);
    }

    public void click(By locator) {
        waitUtility.waitForClickable(locator)
                .click();
    }

    public void enterText(By locator, String text) {
        WebElement element = waitUtility.waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
       return waitUtility.waitForVisibility(locator).getText();
    }

    public void clear(By locator) {
        waitUtility.waitForVisibility(locator).clear();
    }

    public boolean isDisplayed(By locator) {
        return waitUtility.waitForVisibility(locator).isDisplayed();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
