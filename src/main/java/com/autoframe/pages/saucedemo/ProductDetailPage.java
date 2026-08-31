package com.autoframe.pages.saucedemo;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductDetailPage extends BasePage {

    private final By productName     = By.cssSelector(".inventory_details_name");
    private final By productDesc     = By.cssSelector(".inventory_details_desc");
    private final By productPrice    = By.cssSelector(".inventory_details_price");
    private final By productImage    = By.cssSelector(".inventory_details_img");
    private final By addToCartBtn    = By.cssSelector("[data-test^='add-to-cart']");
    private final By removeBtn       = By.cssSelector("[data-test^='remove']");
    private final By backBtn         = By.id("back-to-products");
    private final By cartBadge       = By.cssSelector(".shopping_cart_badge");

    public String getProductName() {
        return getText(productName);
    }

    public String getProductDescription() {
        return getText(productDesc);
    }

    public double getProductPrice() {
        return Double.parseDouble(getText(productPrice).replace("$", ""));
    }

    public boolean isProductImageDisplayed() {
        return isDisplayed(productImage);
    }

    @Step("Add product to cart from detail page")
    public ProductDetailPage addToCart() {
        click(addToCartBtn);
        return this;
    }

    @Step("Remove product via detail page")
    public ProductDetailPage removeFromCart() {
        click(removeBtn);
        return this;
    }

    @Step("Back to product listing")
    public InventoryPage goBack() {
        click(backBtn);
        return new InventoryPage();
    }

    public boolean isAddToCartVisible() {
        return isDisplayed(addToCartBtn);
    }

    public boolean isRemoveVisible() {
        return isDisplayed(removeBtn);
    }

    public int getCartBadgeCount() {
        if (!isDisplayed(cartBadge)) return 0;
        return Integer.parseInt(getText(cartBadge));
    }
}
