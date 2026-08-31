package com.autoframe.tests.herokuapp;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.herokuapp.WindowHandlePage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("The Internet - Herokuapp")
@Feature("Browser Window Handling")
public class WindowHandleTests extends BaseTest {

    private WindowHandlePage page() {
        return new WindowHandlePage().open();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void pageHeadingIsPresent() {
        Assert.assertFalse(page().getHeading().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void newWindowOpensOnLinkClick() {
        WindowHandlePage p = page().clickOpenNewWindow();
        Assert.assertEquals(p.getWindowCount(), 2, "Expected 2 windows after clicking link");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void canSwitchToNewWindow() {
        WindowHandlePage p = page().clickOpenNewWindow().switchToNewWindow();
        Assert.assertTrue(p.getCurrentUrl().contains("new"),
                "New window URL should contain 'new'");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void originalWindowStillAccessibleAfterSwitch() {
        WindowHandlePage p = page()
                .clickOpenNewWindow()
                .switchToNewWindow()
                .switchToFirstWindow();
        Assert.assertTrue(p.getCurrentUrl().contains("windows"),
                "First window URL should contain 'windows'");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void closeNewWindowReducesHandleCount() {
        WindowHandlePage p = page()
                .clickOpenNewWindow()
                .switchToNewWindow()
                .closeCurrentWindow();
        Assert.assertEquals(p.getWindowCount(), 1, "Only one window should remain after close");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void initialWindowCountIsOne() {
        Assert.assertEquals(page().getWindowCount(), 1);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void windowsPageUrlContainsWindows() {
        Assert.assertTrue(page().getCurrentUrl().contains("windows"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void openMultipleNewWindowsIncrementsCount() {
        WindowHandlePage p = page()
                .clickOpenNewWindow()
                .switchToFirstWindow()
                .clickOpenNewWindow();
        Assert.assertTrue(p.getWindowCount() >= 2);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void switchBetweenWindowsAndVerifyUrls() {
        WindowHandlePage p = page().clickOpenNewWindow();
        String mainUrl = p.getCurrentUrl();
        p.switchToNewWindow();
        String newUrl = p.getCurrentUrl();
        Assert.assertNotEquals(mainUrl, newUrl, "URLs should differ between windows");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void windowTitleDiffersFromMainWindow() {
        WindowHandlePage p = page().clickOpenNewWindow().switchToNewWindow();
        String newTitle = p.getTitle();
        p.switchToFirstWindow();
        String mainTitle = p.getTitle();
        Assert.assertNotEquals(mainTitle, newTitle,
                "Main and new window titles should differ");
    }
}
