package com.autoframe.tests.herokuapp;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.herokuapp.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("The Internet - Herokuapp")
@Feature("Form Authentication")
public class LoginTests extends BaseTest {

    private LoginPage loginPage() {
        return new LoginPage().open();
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke", priority = "P1")
    public void validLoginRedirectsToSecureArea() {
        var secure = loginPage().loginAs("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(secure.isOnSecureArea(), "Should be on /secure after valid login");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void validLoginFlashMessageContainsSuccess() {
        var secure = loginPage().loginAs("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(secure.getFlashMessage().contains("You logged into a secure area!"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void invalidPasswordShowsErrorFlash() {
        var page = loginPage().loginExpectingFlash("tomsmith", "wrongpassword");
        Assert.assertTrue(page.isFlashVisible());
        Assert.assertTrue(page.getFlashMessage().contains("Your password is invalid!"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void invalidUsernameShowsErrorFlash() {
        var page = loginPage().loginExpectingFlash("nouser", "SuperSecretPassword!");
        Assert.assertTrue(page.isFlashVisible());
        Assert.assertTrue(page.getFlashMessage().contains("Your username is invalid!"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void loginPageHasUsernameField() {
        Assert.assertTrue(loginPage().isUsernameFieldPresent());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void loginPageHasPasswordField() {
        Assert.assertTrue(loginPage().isPasswordFieldPresent());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void loginPageHeadingIsPresent() {
        Assert.assertFalse(loginPage().getHeading().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void logoutAfterLoginRedirectsToLoginPage() {
        var login = loginPage().loginAs("tomsmith", "SuperSecretPassword!").logout();
        Assert.assertTrue(login.getCurrentUrl().contains("login"),
                "Logout should redirect to login page");
    }
}
