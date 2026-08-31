package com.autoframe.tests.orangehrm;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.orangehrm.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("HR System Authentication")
public class LoginTests extends BaseTest {

    private static final String VALID_USER = "Admin";
    private static final String VALID_PASS = "admin123";

    private LoginPage loginPage() {
        return new LoginPage().open();
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke", priority = "P1")
    public void validAdminLoginNavigatesToDashboard() {
        var dash = loginPage().loginAs(VALID_USER, VALID_PASS);
        Assert.assertTrue(dash.isOnDashboard(), "Expected dashboard URL after login");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void invalidPasswordShowsError() {
        var page = loginPage().loginExpectingError(VALID_USER, "wrongpassword");
        Assert.assertTrue(page.isErrorVisible());
        Assert.assertTrue(page.getErrorMessage().contains("Invalid credentials"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void invalidUsernameShowsError() {
        var page = loginPage().loginExpectingError("nobody", VALID_PASS);
        Assert.assertTrue(page.isErrorVisible());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void emptyCredentialsShowsError() {
        var page = loginPage().loginExpectingError("", "");
        Assert.assertTrue(page.isErrorVisible());
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void forgotPasswordLinkIsVisible() {
        Assert.assertTrue(loginPage().isForgotPasswordLinkVisible());
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void forgotPasswordLinkNavigatesToResetPage() {
        loginPage().clickForgotPassword();
        Assert.assertTrue(new LoginPage().getCurrentUrl().contains("requestPasswordResetCode"),
                "Expected password reset URL");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void loginPageUrlIsCorrect() {
        Assert.assertTrue(loginPage().getCurrentUrl().contains("auth/login"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void passwordFieldIsMasked() {
        Assert.assertTrue(loginPage().isPasswordFieldMasked(),
                "Password field should be of type 'password'");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void loginHeaderIsPresent() {
        Assert.assertFalse(loginPage().getLoginHeader().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void logoutReturnsToLoginPage() {
        var dash = loginPage().loginAs(VALID_USER, VALID_PASS);
        dash.logout();
        Assert.assertTrue(new LoginPage().getCurrentUrl().contains("auth/login"));
    }
}
