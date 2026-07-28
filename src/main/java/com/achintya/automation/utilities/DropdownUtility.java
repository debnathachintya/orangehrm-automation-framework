package com.achintya.automation.utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public final class DropdownUtility {
    public void selectByVisibleText(WebElement element, String text) {
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public void selectByValue(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByValue(value);
    }

    public void selectByIndex(WebElement element, int index) {
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    public String getSelectedOption(WebElement element) {
        Select select = new Select(element);
        return select.getFirstSelectedOption().getText();
    }

    public boolean isMultiple(WebElement element) {
        Select select = new Select(element);
        return select.isMultiple();
    }
}
