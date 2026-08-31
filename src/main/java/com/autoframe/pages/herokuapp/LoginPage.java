package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/login";

    private final By usernameInput   = By.id("username");
    private final By passwordInput   = By.id("password");
    private final By loginBtn        = By.cssSelector("button[type='submit']");
    private final By flashAlert      = By.id("flash");
    private final By pageHeading     = By.tagName("h2");

    public LoginPage open() {
        driver.get(URL);
        return this;
    }

    @Step("Login with {username}")
    public SecureAreaPage loginAs(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginBtn);
        return new SecureAreaPage();
    }

    @Step("Attempt login — expect flash message")
    public LoginPage loginExpectingFlash(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginBtn);
        return this;
    }

    public String getFlashMessage() {
        return getText(flashAlert);
    }

    public boolean isFlashVisible() {
        return isDisplayed(flashAlert);
    }

    public String getHeading() {
        return getText(pageHeading);
    }

    public boolean isUsernameFieldPresent() {
        return isDisplayed(usernameInput);
    }

    public boolean isPasswordFieldPresent() {
        return isDisplayed(passwordInput);
    }
}
