package com.autoframe.pages.saucedemo;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    private final By pageTitle         = By.cssSelector(".title");
    private final By inventoryItems    = By.cssSelector(".inventory_item");
    private final By itemNames         = By.cssSelector(".inventory_item_name");
    private final By itemPrices        = By.cssSelector(".inventory_item_price");
    private final By itemDescriptions  = By.cssSelector(".inventory_item_desc");
    private final By itemImages        = By.cssSelector(".inventory_item_img img");
    private final By addToCartButtons  = By.cssSelector("[data-test^='add-to-cart']");
    private final By removeButtons     = By.cssSelector("[data-test^='remove']");
    private final By cartBadge         = By.cssSelector(".shopping_cart_badge");
    private final By cartIcon          = By.id("shopping_cart_container");
    private final By sortDropdown      = By.cssSelector("[data-test='product_sort_container']");
    private final By burgerMenu        = By.id("react-burger-menu-btn");
    private final By logoutLink        = By.id("logout_sidebar_link");

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return findAll(inventoryItems).size();
    }

    public List<String> getProductNames() {
        return findAll(itemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return findAll(itemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public List<String> getProductDescriptions() {
        return findAll(itemDescriptions).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    @Step("Add product at index {index} to cart")
    public InventoryPage addToCartByIndex(int index) {
        findAll(addToCartButtons).get(index).click();
        return this;
    }

    @Step("Add product '{name}' to cart")
    public InventoryPage addToCartByName(String name) {
        String dtVal = "add-to-cart-" + name.toLowerCase().replace(" ", "-");
        click(By.cssSelector("[data-test='" + dtVal + "']"));
        return this;
    }

    @Step("Remove product '{name}' from cart via inventory")
    public InventoryPage removeFromCartByName(String name) {
        String dtVal = "remove-" + name.toLowerCase().replace(" ", "-");
        click(By.cssSelector("[data-test='" + dtVal + "']"));
        return this;
    }

    public int getCartCount() {
        if (!isDisplayed(cartBadge)) return 0;
        return Integer.parseInt(getText(cartBadge));
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }

    @Step("Navigate to cart")
    public CartPage goToCart() {
        click(cartIcon);
        return new CartPage();
    }

    @Step("Sort products by: {option}")
    public InventoryPage sortBy(String option) {
        selectByVisibleText(sortDropdown, option);
        return this;
    }

    @Step("Open product detail for: {name}")
    public ProductDetailPage openProduct(String name) {
        click(By.linkText(name));
        return new ProductDetailPage();
    }

    @Step("Logout")
    public LoginPage logout() {
        click(burgerMenu);
        click(logoutLink);
        return new LoginPage();
    }

    public boolean isOnInventoryPage() {
        return urlContains("inventory");
    }

    public int getRemoveButtonCount() {
        return findAll(removeButtons).size();
    }

    public boolean allImagesLoaded() {
        return findAll(itemImages).stream()
                .allMatch(img -> {
                    String src = img.getAttribute("src");
                    return src != null && !src.isEmpty();
                });
    }
}
