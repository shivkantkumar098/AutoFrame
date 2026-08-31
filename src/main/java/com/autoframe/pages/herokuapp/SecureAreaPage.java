package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SecureAreaPage extends BasePage {

    private final By flashAlert  = By.id("flash");
    private final By logoutBtn   = By.cssSelector(".button.secondary");
    private final By pageHeading = By.tagName("h2");

    public boolean isOnSecureArea() {
        return urlContains("secure");
    }

    public String getFlashMessage() {
        return getText(flashAlert);
    }

    public String getHeading() {
        return getText(pageHeading);
    }

    @Step("Logout")
    public LoginPage logout() {
        click(logoutBtn);
        return new LoginPage();
    }
}
