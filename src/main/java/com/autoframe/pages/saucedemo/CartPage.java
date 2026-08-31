package com.autoframe.pages.saucedemo;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private final By pageTitle          = By.cssSelector(".title");
    private final By cartItems          = By.cssSelector(".cart_item");
    private final By cartItemNames      = By.cssSelector(".inventory_item_name");
    private final By cartItemPrices     = By.cssSelector(".inventory_item_price");
    private final By cartQuantities     = By.cssSelector(".cart_quantity");
    private final By removeButtons      = By.cssSelector("[data-test^='remove']");
    private final By continueShoppingBtn = By.id("continue-shopping");
    private final By checkoutBtn        = By.id("checkout");

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getItemCount() {
        return findAll(cartItems).size();
    }

    public boolean isEmpty() {
        return findAll(cartItems).isEmpty();
    }

    public List<String> getItemNames() {
        return findAll(cartItemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getItemPrices() {
        return findAll(cartItemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public List<Integer> getItemQuantities() {
        return findAll(cartQuantities).stream()
                .map(e -> Integer.parseInt(e.getText().trim()))
                .collect(Collectors.toList());
    }

    @Step("Remove item at index {index}")
    public CartPage removeItemAtIndex(int index) {
        findAll(removeButtons).get(index).click();
        return this;
    }

    @Step("Remove item: {name}")
    public CartPage removeItemByName(String name) {
        String dtVal = "remove-" + name.toLowerCase().replace(" ", "-");
        click(By.cssSelector("[data-test='" + dtVal + "']"));
        return this;
    }

    @Step("Continue shopping")
    public InventoryPage continueShopping() {
        click(continueShoppingBtn);
        return new InventoryPage();
    }

    @Step("Proceed to checkout")
    public CheckoutPage checkout() {
        click(checkoutBtn);
        return new CheckoutPage();
    }
}
