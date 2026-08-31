package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WindowHandlePage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/windows";

    private final By clickHereLink = By.linkText("Click Here");
    private final By pageHeading   = By.tagName("h3");

    public WindowHandlePage open() {
        driver.get(URL);
        return this;
    }

    public String getHeading() {
        return getText(pageHeading);
    }

    @Step("Click link that opens a new window")
    public WindowHandlePage clickOpenNewWindow() {
        String original = driver.getWindowHandle();
        int before = driver.getWindowHandles().size();
        click(clickHereLink);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.numberOfWindowsToBe(before + 1));
        return this;
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }

    @Step("Switch to the newest window")
    public WindowHandlePage switchToNewWindow() {
        List<String> handles = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(handles.get(handles.size() - 1));
        return this;
    }

    @Step("Switch back to the first window")
    public WindowHandlePage switchToFirstWindow() {
        List<String> handles = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(handles.get(0));
        return this;
    }

    @Step("Close current window and return to main")
    public WindowHandlePage closeCurrentWindow() {
        driver.close();
        switchToFirstWindow();
        return this;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
