package com.achintya.automation.pages;

import com.achintya.automation.utilities.ActionsUtility;
import com.achintya.automation.utilities.JavaScriptUtility;
import com.achintya.automation.utilities.WaitUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected final WebDriver driver;
    protected final WaitUtility waitUtility;
    protected final ActionsUtility actionsUtility;
    protected final JavaScriptUtility javaScriptUtility;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtility = new WaitUtility(driver);
        this.actionsUtility = new ActionsUtility(driver);
        this.javaScriptUtility = new JavaScriptUtility(driver);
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

    protected void hover(WebElement element) {
        actionsUtility.moveToElement(element);
    }

    protected void doubleClick(WebElement element) {
        actionsUtility.doubleClick(element);
    }

    protected void rightClick(WebElement element) {
        actionsUtility.rightClick(element);
    }

    protected void dragAndDrop(WebElement source, WebElement target) {
        actionsUtility.dragAndDrop(source, target);
    }

    protected void jsClick(WebElement element) {
        javaScriptUtility.jsClick(element);
    }

    protected void scrollIntoView(WebElement element) {
        javaScriptUtility.scrollIntoView(element);
    }

    protected void highlightElement(WebElement element) {
        javaScriptUtility.highlightElement(element);
    }

    protected void setValue(WebElement element, String value) {
        javaScriptUtility.setValue(element, value);
    }
}
