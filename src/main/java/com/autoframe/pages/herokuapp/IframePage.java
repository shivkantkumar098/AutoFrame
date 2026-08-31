package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IframePage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/iframe";

    private final By iframeEl   = By.id("mce_0_ifr");
    private final By iframeBody = By.id("tinymce");
    private final By pageTitle  = By.tagName("h3");

    public IframePage open() {
        driver.get(URL);
        return this;
    }

    public boolean isIframePresent() {
        return isDisplayed(iframeEl);
    }

    @Step("Switch focus into TinyMCE iframe")
    public IframePage switchToIframe() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeEl));
        return this;
    }

    @Step("Type text in iframe: {text}")
    public IframePage typeInIframe(String text) {
        WebElement body = driver.findElement(iframeBody);
        body.clear();
        body.sendKeys(text);
        return this;
    }

    public String getIframeText() {
        return driver.findElement(iframeBody).getText();
    }

    @Step("Switch back to main document")
    public IframePage switchToDefault() {
        driver.switchTo().defaultContent();
        return this;
    }

    public String getMainPageTitle() {
        return getText(pageTitle);
    }
}
