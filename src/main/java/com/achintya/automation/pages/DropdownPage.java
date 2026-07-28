package com.achintya.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DropdownPage extends BasePage {
    private final By countryDropdown = By.id("country");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public DropdownPage selectCountry(String country) {
        selectByVisibleText(waitUtility.waitForVisibility(countryDropdown), country);
        return this;
    }

    public String getSelectedCountry() {
        return getSelectedOption(
                waitUtility.waitForVisibility(countryDropdown)
        );
    }

    public boolean isCountryDropdownMultiple() {
        return isMultiple(
                waitUtility.waitForVisibility(countryDropdown)
        );
    }
}
