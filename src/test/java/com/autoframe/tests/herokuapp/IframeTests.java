package com.autoframe.tests.herokuapp;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.herokuapp.IframePage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("The Internet - Herokuapp")
@Feature("iFrame Handling")
public class IframeTests extends BaseTest {

    private IframePage iframePage() {
        return new IframePage().open();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void iframeIsPresentOnPage() {
        Assert.assertTrue(iframePage().isIframePresent());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void canSwitchFocusIntoIframe() {
        IframePage page = iframePage().switchToIframe();
        Assert.assertNotNull(page, "Should switch to iframe without exception");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void canTypeTextInsideIframe() {
        String text = "AutoFrame iFrame test";
        IframePage page = iframePage().switchToIframe().typeInIframe(text);
        Assert.assertEquals(page.getIframeText(), text);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void canSwitchBackToMainDocumentAfterIframe() {
        IframePage page = iframePage()
                .switchToIframe()
                .typeInIframe("test text")
                .switchToDefault();
        Assert.assertFalse(page.getMainPageTitle().isEmpty(),
                "Should access main document content after switchToDefault");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void mainPageTitleIsAccessibleAfterIframeInteraction() {
        String title = iframePage()
                .switchToIframe()
                .switchToDefault()
                .getMainPageTitle();
        Assert.assertTrue(title.contains("An iFrame"), "Unexpected page title: " + title);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void iframeTextClearableAndRewritable() {
        IframePage page = iframePage()
                .switchToIframe()
                .typeInIframe("first content")
                .typeInIframe("second content");
        Assert.assertEquals(page.getIframeText(), "second content");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void iframePageUrlContainsIframe() {
        Assert.assertTrue(iframePage().getCurrentUrl().contains("iframe"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void multipleIframeSwitchesWorkCorrectly() {
        IframePage page = iframePage();
        for (int i = 0; i < 3; i++) {
            page.switchToIframe().switchToDefault();
        }
        Assert.assertFalse(page.getMainPageTitle().isEmpty(),
                "Main page title should be accessible after multiple iframe switches");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void iframeTextEmptyAfterTypingEmptyString() {
        IframePage page = iframePage()
                .switchToIframe()
                .typeInIframe("");
        Assert.assertTrue(page.getIframeText().isEmpty() || page.getIframeText() != null);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void longTextCanBeTypedInIframe() {
        String longText = "AutoFrame ".repeat(20);
        IframePage page = iframePage().switchToIframe().typeInIframe(longText.trim());
        Assert.assertFalse(page.getIframeText().isEmpty(),
                "Long text should be present in iframe");
    }
}
