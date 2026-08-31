package com.autoframe.tests.saucedemo;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.saucedemo.CheckoutPage;
import com.autoframe.pages.saucedemo.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("SauceDemo E-Commerce")
@Feature("Checkout Flow")
public class CheckoutTests extends BaseTest {

    private CheckoutPage checkoutWithOneItem() {
        return new LoginPage().open()
                .loginAs("standard_user", "secret_sauce")
                .addToCartByIndex(0)
                .goToCart()
                .checkout();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void checkoutStep1UrlContainsStepOne() {
        Assert.assertTrue(checkoutWithOneItem().getCurrentUrl().contains("checkout-step-one"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void firstNameRequiredOnCheckout() {
        var page = checkoutWithOneItem()
                .fillInfo("", "Doe", "12345")
                .continueToOverview();
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("First Name is required"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void lastNameRequiredOnCheckout() {
        var page = checkoutWithOneItem()
                .fillInfo("John", "", "12345")
                .continueToOverview();
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("Last Name is required"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void zipCodeRequiredOnCheckout() {
        var page = checkoutWithOneItem()
                .fillInfo("John", "Doe", "")
                .continueToOverview();
        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertTrue(page.getErrorMessage().contains("Postal Code is required"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void validInfoContinuesToStep2() {
        var page = checkoutWithOneItem()
                .fillInfo("John", "Doe", "94016")
                .continueToOverview();
        Assert.assertTrue(page.getCurrentUrl().contains("checkout-step-two"),
                "Did not navigate to checkout step 2");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void step2ShowsItemSubtotal() {
        var page = checkoutWithOneItem()
                .fillInfo("Jane", "Smith", "10001")
                .continueToOverview();
        String total = page.getItemTotal();
        Assert.assertTrue(total.contains("Item total:"), "Item total label missing");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void step2ShowsTaxAmount() {
        var page = checkoutWithOneItem()
                .fillInfo("Jane", "Smith", "10001")
                .continueToOverview();
        String tax = page.getTax();
        Assert.assertTrue(tax.contains("Tax:"), "Tax label missing on overview");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void step2ShowsOrderTotal() {
        var page = checkoutWithOneItem()
                .fillInfo("Jane", "Smith", "10001")
                .continueToOverview();
        String total = page.getOrderTotal();
        Assert.assertTrue(total.contains("Total:"), "Total label missing");
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke", priority = "P1")
    public void finishOrderShowsConfirmation() {
        var page = checkoutWithOneItem()
                .fillInfo("Alice", "Tester", "94025")
                .continueToOverview()
                .finishOrder();
        Assert.assertTrue(page.isOrderConfirmed(), "Confirmation header not visible");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void confirmationMessageIsThankYou() {
        var page = checkoutWithOneItem()
                .fillInfo("Alice", "Tester", "94025")
                .continueToOverview()
                .finishOrder();
        Assert.assertEquals(page.getConfirmationHeader(), "Thank you for your order!");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void backToProductsAfterConfirmation() {
        var inv = checkoutWithOneItem()
                .fillInfo("Alice", "Tester", "94025")
                .continueToOverview()
                .finishOrder()
                .backToProducts();
        Assert.assertTrue(inv.isOnInventoryPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void cancelOnStep1ReturnsToCart() {
        var cart = checkoutWithOneItem().cancelToCart();
        Assert.assertTrue(cart.getCurrentUrl().contains("cart"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void checkoutErrorDismissedByXButton() {
        var page = checkoutWithOneItem()
                .fillInfo("", "", "")
                .continueToOverview();
        Assert.assertTrue(page.isErrorDisplayed());
        page.dismissError();
        Assert.assertFalse(page.isErrorDisplayed());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, tags = {"e2e"}, priority = "P1")
    public void fullCheckoutFlowEndToEnd() {
        var page = new LoginPage().open()
                .loginAs("standard_user", "secret_sauce")
                .addToCartByIndex(0)
                .addToCartByIndex(1)
                .goToCart()
                .checkout()
                .fillInfo("E2E", "Test", "10080")
                .continueToOverview()
                .finishOrder();
        Assert.assertTrue(page.isOrderConfirmed());
        Assert.assertFalse(page.getConfirmationText().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void orderConfirmationUrlContainsComplete() {
        var page = checkoutWithOneItem()
                .fillInfo("A", "B", "00000")
                .continueToOverview()
                .finishOrder();
        Assert.assertTrue(page.getCurrentUrl().contains("checkout-complete"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void multipleItemsCheckoutShowsCorrectSubtotal() {
        var page = new LoginPage().open()
                .loginAs("standard_user", "secret_sauce")
                .addToCartByIndex(0)
                .addToCartByIndex(1)
                .addToCartByIndex(2)
                .goToCart()
                .checkout()
                .fillInfo("Test", "User", "12345")
                .continueToOverview();
        Assert.assertFalse(page.getItemTotal().isEmpty());
        Assert.assertFalse(page.getOrderTotal().isEmpty());
    }
}
