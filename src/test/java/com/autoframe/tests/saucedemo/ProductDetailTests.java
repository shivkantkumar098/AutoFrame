package com.autoframe.tests.saucedemo;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.saucedemo.InventoryPage;
import com.autoframe.pages.saucedemo.LoginPage;
import com.autoframe.pages.saucedemo.ProductDetailPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("SauceDemo E-Commerce")
@Feature("Product Detail Page")
public class ProductDetailTests extends BaseTest {

    private static final String PRODUCT = "Sauce Labs Backpack";

    private ProductDetailPage detailPage() {
        return new LoginPage().open()
                .loginAs("standard_user", "secret_sauce")
                .openProduct(PRODUCT);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void productDetailShowsCorrectName() {
        Assert.assertEquals(detailPage().getProductName(), PRODUCT);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void productDetailShowsNonEmptyDescription() {
        Assert.assertFalse(detailPage().getProductDescription().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void productDetailShowsPositivePrice() {
        Assert.assertTrue(detailPage().getProductPrice() > 0);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void productDetailImageIsDisplayed() {
        Assert.assertTrue(detailPage().isProductImageDisplayed());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void addToCartFromDetailPage() {
        ProductDetailPage page = detailPage().addToCart();
        Assert.assertTrue(page.isRemoveVisible(), "Remove button should appear after add");
        Assert.assertFalse(page.isAddToCartVisible(), "Add button should disappear after add");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void cartBadgeIncreasesAfterAddFromDetailPage() {
        Assert.assertEquals(detailPage().addToCart().getCartBadgeCount(), 1);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void removeFromCartOnDetailPage() {
        ProductDetailPage page = detailPage().addToCart().removeFromCart();
        Assert.assertTrue(page.isAddToCartVisible());
        Assert.assertFalse(page.isRemoveVisible());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void backButtonReturnsToInventory() {
        InventoryPage inv = detailPage().goBack();
        Assert.assertTrue(inv.isOnInventoryPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void priceConsistentBetweenListAndDetail() {
        InventoryPage inv = new LoginPage().open().loginAs("standard_user", "secret_sauce");
        double listPrice = inv.getProductPrices().get(0);
        String firstName = inv.getProductNames().get(0);
        double detailPrice = inv.openProduct(firstName).getProductPrice();
        Assert.assertEquals(detailPrice, listPrice, 0.001,
                "Price on detail page differs from inventory listing");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void addToCartButtonVisibleBeforeAdding() {
        Assert.assertTrue(detailPage().isAddToCartVisible());
    }
}
