package com.autoframe.tests.herokuapp;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.herokuapp.AlertsPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("The Internet - Herokuapp")
@Feature("JavaScript Alerts")
public class AlertTests extends BaseTest {

    private AlertsPage alertsPage() {
        return new AlertsPage().open();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void jsAlertCanBeAccepted() {
        String result = alertsPage()
                .triggerJsAlert()
                .acceptAlert()
                .getResultText();
        Assert.assertEquals(result, "You successfully clicked an alert");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void jsAlertTextIsCorrect() {
        String text = alertsPage().triggerJsAlert().getAlertText();
        Assert.assertEquals(text, "I am a JS Alert");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void jsConfirmAcceptShowsOkResult() {
        String result = alertsPage()
                .triggerJsConfirm()
                .acceptAlert()
                .getResultText();
        Assert.assertEquals(result, "You clicked: Ok");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void jsConfirmDismissShowsCancelResult() {
        String result = alertsPage()
                .triggerJsConfirm()
                .dismissAlert()
                .getResultText();
        Assert.assertEquals(result, "You clicked: Cancel");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void jsConfirmAlertTextIsCorrect() {
        String text = alertsPage().triggerJsConfirm().getAlertText();
        Assert.assertEquals(text, "I am a JS Confirm");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void jsPromptAcceptWithTextShowsInput() {
        String result = alertsPage()
                .triggerJsPrompt()
                .typeInPromptAndAccept("Hello AutoFrame")
                .getResultText();
        Assert.assertTrue(result.contains("Hello AutoFrame"),
                "Prompt result should contain typed text");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void jsPromptDismissShowsNull() {
        String result = alertsPage()
                .triggerJsPrompt()
                .dismissAlert()
                .getResultText();
        Assert.assertTrue(result.contains("null") || result.contains("Cancel"),
                "Dismissed prompt should show null or Cancel");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void jsPromptAlertTextIsCorrect() {
        String text = alertsPage().triggerJsPrompt().getAlertText();
        Assert.assertTrue(text.contains("I am a JS prompt"), "Unexpected prompt text: " + text);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void alertsPageUrlContainsJavascriptAlerts() {
        alertsPage();
        Assert.assertTrue(new AlertsPage().getCurrentUrl().contains("javascript_alerts"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void multipleCyclesAlertAccept() {
        AlertsPage page = alertsPage();
        for (int i = 0; i < 3; i++) {
            page.triggerJsAlert().acceptAlert();
        }
        Assert.assertEquals(page.getResultText(), "You successfully clicked an alert");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void promptAcceptWithEmptyStringShowsEmptyResult() {
        String result = alertsPage()
                .triggerJsPrompt()
                .typeInPromptAndAccept("")
                .getResultText();
        Assert.assertFalse(result.isEmpty(), "Result text should not be null after empty prompt");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void resultTextUpdatesAfterEachAlertInteraction() {
        AlertsPage page = alertsPage();
        page.triggerJsAlert().acceptAlert();
        String first = page.getResultText();
        page.triggerJsConfirm().acceptAlert();
        String second = page.getResultText();
        Assert.assertNotEquals(first, second, "Result text should change between interactions");
    }
}
