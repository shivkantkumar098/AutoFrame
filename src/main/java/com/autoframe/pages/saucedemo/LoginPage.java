package com.autoframe.pages.saucedemo;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final String URL = "https://www.saucedemo.com";

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.id("login-button");
    private final By errorMessage  = By.cssSelector("[data-test='error']");
    private final By errorCloseBtn = By.cssSelector(".error-button");

    public LoginPage open() {
        driver.get(URL);
        return this;
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    @Step("Click Login expecting success")
    public InventoryPage clickLogin() {
        click(loginButton);
        return new InventoryPage();
    }

    @Step("Click Login expecting failure")
    public LoginPage clickLoginExpectError() {
        click(loginButton);
        return this;
    }

    @Step("Login as {username}")
    public InventoryPage loginAs(String username, String password) {
        return enterUsername(username).enterPassword(password).clickLogin();
    }

    @Step("Attempt login with {username} expecting error")
    public LoginPage loginExpectingError(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLoginExpectError();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public void dismissError() {
        click(errorCloseBtn);
    }

    public boolean isOnLoginPage() {
        return isDisplayed(loginButton);
    }

    public String getPageTitle() {
        return getTitle();
    }
}
