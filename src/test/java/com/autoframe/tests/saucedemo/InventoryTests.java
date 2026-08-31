package com.autoframe.tests.saucedemo;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.saucedemo.InventoryPage;
import com.autoframe.pages.saucedemo.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("SauceDemo E-Commerce")
@Feature("Product Inventory")
public class InventoryTests extends BaseTest {

    private InventoryPage inventoryPage() {
        return new LoginPage().open().loginAs("standard_user", "secret_sauce");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke", priority = "P1")
    public void inventoryPageDisplaysAfterLogin() {
        Assert.assertTrue(inventoryPage().isOnInventoryPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void inventoryPageTitleIsProducts() {
        Assert.assertEquals(inventoryPage().getPageTitle(), "Products");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void sixProductsDisplayedByDefault() {
        Assert.assertEquals(inventoryPage().getProductCount(), 6,
                "Default inventory should show 6 products");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void allProductNamesAreNonEmpty() {
        List<String> names = inventoryPage().getProductNames();
        Assert.assertFalse(names.isEmpty());
        names.forEach(name ->
                Assert.assertFalse(name.isEmpty(), "Found product with empty name"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void allProductPricesArePositive() {
        inventoryPage().getProductPrices()
                .forEach(price -> Assert.assertTrue(price > 0, "Non-positive price: " + price));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void allProductDescriptionsAreNonEmpty() {
        inventoryPage().getProductDescriptions()
                .forEach(d -> Assert.assertFalse(d.isEmpty(), "Found empty product description"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void allProductImagesLoaded() {
        Assert.assertTrue(inventoryPage().allImagesLoaded(),
                "One or more product images did not load");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void sortByNameAtoZ() {
        var page = inventoryPage().sortBy("Name (A to Z)");
        List<String> names = page.getProductNames();
        List<String> sorted = names.stream().sorted().toList();
        Assert.assertEquals(names, sorted, "Products not sorted A→Z");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void sortByNameZtoA() {
        var page = inventoryPage().sortBy("Name (Z to A)");
        List<String> names = page.getProductNames();
        List<String> sorted = names.stream().sorted(java.util.Comparator.reverseOrder()).toList();
        Assert.assertEquals(names, sorted, "Products not sorted Z→A");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void sortByPriceLowToHigh() {
        var page = inventoryPage().sortBy("Price (low to high)");
        List<Double> prices = page.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Price order broken at index " + i);
        }
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void sortByPriceHighToLow() {
        var page = inventoryPage().sortBy("Price (high to low)");
        List<Double> prices = page.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) >= prices.get(i + 1),
                    "Price order broken at index " + i);
        }
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke", priority = "P1")
    public void addSingleItemToCartIncrementsBadge() {
        var page = inventoryPage().addToCartByIndex(0);
        Assert.assertEquals(page.getCartCount(), 1);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void addMultipleItemsToCartShowsCorrectCount() {
        var page = inventoryPage().addToCartByIndex(0).addToCartByIndex(1).addToCartByIndex(2);
        Assert.assertEquals(page.getCartCount(), 3);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void cartBadgeNotVisibleWhenEmpty() {
        Assert.assertFalse(inventoryPage().isCartBadgeDisplayed());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void addItemThenRemoveFromInventoryPage() {
        var page = inventoryPage()
                .addToCartByName("Sauce Labs Backpack")
                .removeFromCartByName("Sauce Labs Backpack");
        Assert.assertEquals(page.getCartCount(), 0);
        Assert.assertFalse(page.isCartBadgeDisplayed());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void addAllSixProductsToCart() {
        InventoryPage page = inventoryPage();
        for (int i = 0; i < 6; i++) {
            page = page.addToCartByIndex(0);
            // after adding, index shifts; re-fetch add buttons each time
        }
        // All 6 remove buttons should appear
        Assert.assertEquals(page.getRemoveButtonCount(), 6);
        Assert.assertEquals(page.getCartCount(), 6);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void clickingProductNameOpensDetailPage() {
        var detail = inventoryPage().openProduct("Sauce Labs Backpack");
        Assert.assertEquals(detail.getProductName(), "Sauce Labs Backpack");
    }
}
