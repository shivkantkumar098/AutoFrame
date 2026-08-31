package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DynamicControlsPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/dynamic_controls";

    private final By checkbox          = By.cssSelector("#checkbox input");
    private final By removeAddBtn      = By.cssSelector("#checkbox-example button");
    private final By enableDisableBtn  = By.cssSelector("#input-example button");
    private final By textInput         = By.cssSelector("#input-example input");
    private final By message           = By.id("message");

    public DynamicControlsPage open() {
        driver.get(URL);
        return this;
    }

    public boolean isCheckboxPresent() {
        return isDisplayed(checkbox);
    }

    @Step("Click Remove/Add checkbox button")
    public DynamicControlsPage toggleCheckbox() {
        click(removeAddBtn);
        // wait for the loading indicator to disappear
        waitForInvisibility(By.id("loading"));
        return this;
    }

    public boolean isCheckboxGone() {
        return !isDisplayed(checkbox);
    }

    public String getMessage() {
        return getText(message);
    }

    public boolean isTextInputEnabled() {
        return find(textInput, com.autoframe.enums.WaitStrategy.PRESENCE).isEnabled();
    }

    @Step("Click Enable/Disable input button")
    public DynamicControlsPage toggleInput() {
        click(enableDisableBtn);
        waitForInvisibility(By.id("loading"));
        return this;
    }
}
