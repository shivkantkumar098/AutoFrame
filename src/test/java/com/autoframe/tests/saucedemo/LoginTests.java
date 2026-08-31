package com.autoframe.tests.saucedemo;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.saucedemo.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Epic("SauceDemo E-Commerce")
@Feature("Authentication")
public class LoginTests extends BaseTest {

    private LoginPage loginPage() {
        return new LoginPage().open();
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @Description("Standard user should land on inventory page after login")
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke", priority = "P1")
    public void validLoginWithStandardUser() {
        var inventory = loginPage().loginAs("standard_user", "secret_sauce");
        Assert.assertTrue(inventory.isOnInventoryPage(), "Expected to be on inventory page");
        Assert.assertEquals(inventory.getPageTitle(), "Products");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void validLoginWithPerformanceGlitchUser() {
        var inventory = loginPage().loginAs("performance_glitch_user", "secret_sauce");
        Assert.assertTrue(inventory.isOnInventoryPage());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void validLoginWithProblemUser() {
        var inventory = loginPage().loginAs("problem_user", "secret_sauce");
        Assert.assertTrue(inventory.isOnInventoryPage());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Locked-out user must see an error — not land on inventory")
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void lockedOutUserSeesError() {
        var page = loginPage().loginExpectingError("locked_out_user", "secret_sauce");
        Assert.assertTrue(page.isErrorDisplayed(), "Error message not shown for locked-out user");
        Assert.assertTrue(page.getErrorMessage().contains("locked out"),
                "Unexpected error text: " + page.getErrorMessage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void invalidUsernameShowsError() {
        var page = loginPage().loginExpectingError("bad_user", "secret_sauce");
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("Username and password do not match"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void invalidPasswordShowsError() {
        var page = loginPage().loginExpectingError("standard_user", "wrong_pass");
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("Username and password do not match"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void emptyUsernameShowsError() {
        var page = loginPage().enterPassword("secret_sauce").clickLoginExpectError();
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("Username is required"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void emptyPasswordShowsError() {
        var page = loginPage().enterUsername("standard_user").clickLoginExpectError();
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("Password is required"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void emptyCredentialsShowsUsernameError() {
        var page = loginPage().clickLoginExpectError();
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("Username is required"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void errorMessageCanBeDismissed() {
        var page = loginPage().loginExpectingError("bad_user", "bad_pass");
        Assert.assertTrue(page.isErrorDisplayed());
        page.dismissError();
        Assert.assertFalse(page.isErrorDisplayed(), "Error should be gone after dismiss");
    }

    @Test(dataProvider = "invalidCredentials")
    @Severity(SeverityLevel.NORMAL)
    @Description("Data-driven negative login test")
    @FrameworkAnnotation(author = {"shivkant"}, tags = {"data-driven", "negative"})
    public void multipleInvalidCredentialCombinations(String username, String password,
                                                       String expectedError) {
        var page = loginPage().loginExpectingError(username, password);
        Assert.assertTrue(page.isErrorDisplayed(), "Error expected for: " + username);
        Assert.assertTrue(page.getErrorMessage().contains(expectedError));
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][] {
            { "",              "secret_sauce", "Username is required"                          },
            { "standard_user", "",             "Password is required"                          },
            { "unknown_user",  "secret_sauce", "Username and password do not match"             },
            { "standard_user", "wrong_pw",     "Username and password do not match"             },
        };
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void loginPageTitleIsSwagLabs() {
        loginPage();
        Assert.assertTrue(new LoginPage().getPageTitle().contains("Swag Labs"));
    }
}
