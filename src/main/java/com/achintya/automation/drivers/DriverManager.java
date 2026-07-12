package com.achintya.automation.drivers;

import org.openqa.selenium.WebDriver;

public final class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static void setDriver(WebDriver driver) {
        DriverManager.driver.set(driver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void unloadDriver() {
        driver.remove();
    }
}
