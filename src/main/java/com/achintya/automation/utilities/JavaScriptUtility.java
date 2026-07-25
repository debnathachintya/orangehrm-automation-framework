package com.achintya.automation.utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class JavaScriptUtility {
    private final JavascriptExecutor jsExecutor;

    public JavaScriptUtility(WebDriver driver) {
        this.jsExecutor = (JavascriptExecutor) driver;
    }

    /**
     * Performs a JavaScript click on the given element.
     * Use only when Selenium click is unreliable.
     */
    public void jsClick(WebElement element) {
        jsExecutor.executeScript("arguments[0].click();", element);
    }

    /**
     * Scrolls the given element into the center of the viewport.
     */
    public void scrollIntoView(WebElement element) {
        jsExecutor.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);
    }

    /**
     * Highlights the element with a red border for debugging.
     */
    public void highlightElement(WebElement element) {
        jsExecutor.executeScript("arguments[0].style.border='3px solid red';", element);
    }

    /**
     * Sets the value of an input field using JavaScript.
     * Use only when sendKeys() is not suitable.
     */
    public void setValue(WebElement element, String value) {
        jsExecutor.executeScript("arguments[0].value = arguments[1];", element, value);
    }
}
