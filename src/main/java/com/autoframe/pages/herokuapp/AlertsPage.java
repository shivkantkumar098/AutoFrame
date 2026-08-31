package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/javascript_alerts";

    private final By jsAlertBtn    = By.xpath("//button[text()='Click for JS Alert']");
    private final By jsConfirmBtn  = By.xpath("//button[text()='Click for JS Confirm']");
    private final By jsPromptBtn   = By.xpath("//button[text()='Click for JS Prompt']");
    private final By resultText    = By.id("result");

    public AlertsPage open() {
        driver.get(URL);
        return this;
    }

    @Step("Trigger JS Alert")
    public AlertsPage triggerJsAlert() {
        click(jsAlertBtn);
        return this;
    }

    @Step("Trigger JS Confirm")
    public AlertsPage triggerJsConfirm() {
        click(jsConfirmBtn);
        return this;
    }

    @Step("Trigger JS Prompt")
    public AlertsPage triggerJsPrompt() {
        click(jsPromptBtn);
        return this;
    }

    private Alert waitForAlert() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.alertIsPresent());
    }

    @Step("Accept alert")
    public AlertsPage acceptAlert() {
        waitForAlert().accept();
        return this;
    }

    @Step("Dismiss alert")
    public AlertsPage dismissAlert() {
        waitForAlert().dismiss();
        return this;
    }

    @Step("Get alert text")
    public String getAlertText() {
        return waitForAlert().getText();
    }

    @Step("Type '{text}' in prompt and accept")
    public AlertsPage typeInPromptAndAccept(String text) {
        Alert alert = waitForAlert();
        alert.sendKeys(text);
        alert.accept();
        return this;
    }

    public String getResultText() {
        return getText(resultText);
    }
}
