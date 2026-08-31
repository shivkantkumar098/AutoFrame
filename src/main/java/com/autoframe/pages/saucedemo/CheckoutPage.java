package com.autoframe.pages.saucedemo;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    // ---- Step One (customer info) ----
    private final By firstNameField  = By.id("first-name");
    private final By lastNameField   = By.id("last-name");
    private final By zipCodeField    = By.id("postal-code");
    private final By continueBtn     = By.id("continue");
    private final By cancelBtn       = By.id("cancel");
    private final By errorMessage    = By.cssSelector("[data-test='error']");
    private final By errorCloseBtn   = By.cssSelector(".error-button");

    // ---- Step Two (overview) ----
    private final By itemTotalLabel  = By.cssSelector(".summary_subtotal_label");
    private final By taxLabel        = By.cssSelector(".summary_tax_label");
    private final By orderTotalLabel = By.cssSelector(".summary_total_label");
    private final By finishBtn       = By.id("finish");

    // ---- Confirmation ----
    private final By confirmHeader   = By.cssSelector(".complete-header");
    private final By confirmText     = By.cssSelector(".complete-text");
    private final By backToProductsBtn = By.id("back-to-products");

    @Step("Fill checkout info — {firstName} {lastName} / {zipCode}")
    public CheckoutPage fillInfo(String firstName, String lastName, String zipCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(zipCodeField, zipCode);
        return this;
    }

    @Step("Continue to order overview")
    public CheckoutPage continueToOverview() {
        click(continueBtn);
        return this;
    }

    @Step("Cancel checkout — return to cart")
    public CartPage cancelToCart() {
        click(cancelBtn);
        return new CartPage();
    }

    public String getItemTotal() {
        return getText(itemTotalLabel);
    }

    public String getTax() {
        return getText(taxLabel);
    }

    public String getOrderTotal() {
        return getText(orderTotalLabel);
    }

    @Step("Finish order")
    public CheckoutPage finishOrder() {
        click(finishBtn);
        return this;
    }

    public String getConfirmationHeader() {
        return getText(confirmHeader);
    }

    public String getConfirmationText() {
        return getText(confirmText);
    }

    @Step("Back to products from confirmation")
    public InventoryPage backToProducts() {
        click(backToProductsBtn);
        return new InventoryPage();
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

    public boolean isOrderConfirmed() {
        return isDisplayed(confirmHeader);
    }
}
