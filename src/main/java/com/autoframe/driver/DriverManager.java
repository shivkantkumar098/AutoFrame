package com.autoframe.driver;

import org.openqa.selenium.WebDriver;

/**
 * ThreadLocal WebDriver holder — guarantees each parallel test thread
 * gets its own isolated driver instance without static field collisions.
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    private DriverManager() {}

    public static WebDriver getDriver() {
        return driverHolder.get();
    }

    public static void setDriver(WebDriver driver) {
        driverHolder.set(driver);
    }

    public static void unload() {
        driverHolder.remove();
    }
}
