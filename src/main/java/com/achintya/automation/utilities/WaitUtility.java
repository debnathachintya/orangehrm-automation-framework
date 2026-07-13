package com.achintya.automation.utilities;

import com.achintya.automation.constants.FrameworkConstants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
    private final WebDriverWait wait;

    public WaitUtility(WebDriver driver) {
        wait = new WebDriverWait(driver, FrameworkConstants.EXPLICIT_WAIT);
    }

    public WebElement waitForVisibility(By locator) {
       return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForPresenceOfElement(By locator) {
       return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean waitForTitleContains(String title) {
        return wait.until(ExpectedConditions.titleContains(title));
    }

    public boolean waitForUrlContains(String url) {
        return wait.until(ExpectedConditions.urlContains(url));
    }
}
