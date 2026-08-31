package com.autoframe.tests.saucedemo;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.saucedemo.CartPage;
import com.autoframe.pages.saucedemo.InventoryPage;
import com.autoframe.pages.saucedemo.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("SauceDemo E-Commerce")
@Feature("Shopping Cart")
public class CartTests extends BaseTest {

    private CartPage cartWithItems(int count) {
        InventoryPage inv = new LoginPage().open().loginAs("standard_user", "secret_sauce");
        for (int i = 0; i < count; i++) {
            inv = inv.addToCartByIndex(i);
        }
        return inv.goToCart();
    }

    private CartPage emptyCart() {
        return new LoginPage().open()
                .loginAs("standard_user", "secret_sauce")
                .goToCart();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void cartPageTitleIsYourCart() {
        Assert.assertEquals(emptyCart().getPageTitle(), "Your Cart");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void emptyCartHasNoItems() {
        Assert.assertTrue(emptyCart().isEmpty());
        Assert.assertEquals(emptyCart().getItemCount(), 0);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void addedItemsAppearInCart() {
        CartPage cart = cartWithItems(2);
        Assert.assertEquals(cart.getItemCount(), 2);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void itemNamesMatchBetweenInventoryAndCart() {
        InventoryPage inv = new LoginPage().open().loginAs("standard_user", "secret_sauce");
        String added = inv.getProductNames().get(0);
        CartPage cart = inv.addToCartByIndex(0).goToCart();
        Assert.assertTrue(cart.getItemNames().contains(added),
                "Expected '" + added + "' in cart, got: " + cart.getItemNames());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void itemPricesMatchBetweenInventoryAndCart() {
        InventoryPage inv = new LoginPage().open().loginAs("standard_user", "secret_sauce");
        double inventoryPrice = inv.getProductPrices().get(0);
        CartPage cart = inv.addToCartByIndex(0).goToCart();
        Assert.assertEquals(cart.getItemPrices().get(0), inventoryPrice, 0.001);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void removeItemFromCart() {
        CartPage cart = cartWithItems(1);
        cart.removeItemAtIndex(0);
        Assert.assertTrue(cart.isEmpty(), "Cart should be empty after removing the only item");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void removeAllItemsLeavesCartEmpty() {
        CartPage cart = cartWithItems(3);
        Assert.assertEquals(cart.getItemCount(), 3);
        cart.removeItemAtIndex(0);
        cart.removeItemAtIndex(0);
        cart.removeItemAtIndex(0);
        Assert.assertTrue(cart.isEmpty());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void continueShoppingReturnsToInventory() {
        InventoryPage inv = emptyCart().continueShopping();
        Assert.assertTrue(inv.isOnInventoryPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void cartItemQuantityIsOne() {
        CartPage cart = cartWithItems(1);
        Assert.assertEquals((int) cart.getItemQuantities().get(0), 1);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke", priority = "P1")
    public void checkoutButtonNavigatesToCheckout() {
        var checkout = cartWithItems(1).checkout();
        Assert.assertTrue(checkout.getCurrentUrl().contains("checkout-step-one"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void itemCountDecrementsAfterRemoval() {
        CartPage cart = cartWithItems(3);
        int before = cart.getItemCount();
        cart.removeItemAtIndex(0);
        Assert.assertEquals(cart.getItemCount(), before - 1);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void cartUrlContainsCart() {
        Assert.assertTrue(emptyCart().getCurrentUrl().contains("cart"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void removeSpecificItemByName() {
        CartPage cart = cartWithItems(2);
        String first = cart.getItemNames().get(0);
        cart.removeItemByName(first);
        Assert.assertFalse(cart.getItemNames().contains(first));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void threeItemsAddedCartCountIsThree() {
        CartPage cart = cartWithItems(3);
        Assert.assertEquals(cart.getItemCount(), 3);
    }
}
