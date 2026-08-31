package com.autoframe.utils;

import com.autoframe.config.ConfigManager;
import com.autoframe.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitUtil {

    private static final int EXPLICIT_WAIT =
            ConfigManager.getInstance().getInt("wait.explicit.seconds");
    private static final int FLUENT_WAIT =
            ConfigManager.getInstance().getInt("wait.fluent.seconds");

    private WaitUtil() {}

    private static WebDriverWait stdWait() {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(EXPLICIT_WAIT));
    }

    public static WebElement waitForClickable(By locator) {
        return stdWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForClickable(WebElement element) {
        return stdWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    public static WebElement waitForVisible(By locator) {
        return stdWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForPresence(By locator) {
        return stdWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static boolean waitForInvisibility(By locator) {
        return stdWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static boolean waitForUrlContains(String fragment, int timeoutSec) {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(timeoutSec))
                .until(ExpectedConditions.urlContains(fragment));
    }

    public static void waitForPageLoad() {
        WebDriver driver = DriverManager.getDriver();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(d -> "complete".equals(
                        ((JavascriptExecutor) d).executeScript("return document.readyState")));
    }

    /**
     * Fluent wait — good for polling elements that appear after dynamic rendering.
     * Polls every 500 ms, swallowing NoSuchElementException during the wait window.
     */
    public static WebElement fluentWait(By locator) {
        return new FluentWait<>(DriverManager.getDriver())
                .withTimeout(Duration.ofSeconds(FLUENT_WAIT))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .until(d -> d.findElement(locator));
    }
}
