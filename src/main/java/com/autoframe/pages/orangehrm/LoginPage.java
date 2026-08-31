package com.autoframe.pages.orangehrm;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final String URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    private final By usernameInput      = By.name("username");
    private final By passwordInput      = By.name("password");
    private final By loginBtn           = By.cssSelector("button[type='submit']");
    private final By errorAlert         = By.cssSelector(".oxd-alert-content-text");
    private final By forgotPasswordLink = By.cssSelector(".orangehrm-login-forgot");
    private final By loginHeader        = By.cssSelector(".orangehrm-login-title");

    public LoginPage open() {
        driver.get(URL);
        log.info("Opened OrangeHRM login page");
        return this;
    }

    @Step("Login as {username}")
    public DashboardPage loginAs(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginBtn);
        return new DashboardPage();
    }

    @Step("Attempt login — expect error")
    public LoginPage loginExpectingError(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginBtn);
        return this;
    }

    public String getErrorMessage() {
        return getText(errorAlert);
    }

    public boolean isErrorVisible() {
        return isDisplayed(errorAlert);
    }

    @Step("Click Forgot Password")
    public LoginPage clickForgotPassword() {
        click(forgotPasswordLink);
        return this;
    }

    public boolean isForgotPasswordLinkVisible() {
        return isDisplayed(forgotPasswordLink);
    }

    public String getLoginHeader() {
        return getText(loginHeader);
    }

    public boolean isPasswordFieldMasked() {
        return "password".equals(getAttribute(passwordInput, "type"));
    }
}
