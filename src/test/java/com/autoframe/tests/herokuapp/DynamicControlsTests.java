package com.autoframe.tests.herokuapp;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.herokuapp.DynamicControlsPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("The Internet - Herokuapp")
@Feature("Dynamic Controls")
public class DynamicControlsTests extends BaseTest {

    private DynamicControlsPage page() {
        return new DynamicControlsPage().open();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void checkboxIsPresentOnLoad() {
        Assert.assertTrue(page().isCheckboxPresent(), "Checkbox should be present on page load");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void checkboxDisappearsAfterRemove() {
        DynamicControlsPage p = page().toggleCheckbox();
        Assert.assertTrue(p.isCheckboxGone(), "Checkbox should disappear after Remove click");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void messageUpdatesAfterRemovingCheckbox() {
        String msg = page().toggleCheckbox().getMessage();
        Assert.assertEquals(msg, "It's gone!", "Message mismatch after checkbox removal");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void checkboxReappearsAfterAddBack() {
        DynamicControlsPage p = page().toggleCheckbox().toggleCheckbox();
        Assert.assertTrue(p.isCheckboxPresent(), "Checkbox should reappear after Add click");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void messageUpdatesAfterAddingCheckbackBack() {
        String msg = page().toggleCheckbox().toggleCheckbox().getMessage();
        Assert.assertEquals(msg, "It's back!", "Message mismatch after checkbox re-add");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void textInputDisabledOnLoad() {
        Assert.assertFalse(page().isTextInputEnabled(),
                "Input should be disabled before Enable is clicked");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void textInputEnabledAfterClickEnable() {
        DynamicControlsPage p = page().toggleInput();
        Assert.assertTrue(p.isTextInputEnabled(), "Input should be enabled after Enable click");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void messageUpdatesAfterEnablingInput() {
        String msg = page().toggleInput().getMessage();
        Assert.assertEquals(msg, "It's enabled!", "Message mismatch after enabling input");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void inputDisabledAgainAfterDisable() {
        DynamicControlsPage p = page().toggleInput().toggleInput();
        Assert.assertFalse(p.isTextInputEnabled(),
                "Input should be disabled again after Disable click");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void messageUpdatesAfterDisablingInput() {
        String msg = page().toggleInput().toggleInput().getMessage();
        Assert.assertEquals(msg, "It's disabled!", "Message mismatch after re-disabling input");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void dynamicControlsPageUrlIsCorrect() {
        Assert.assertTrue(page().getCurrentUrl().contains("dynamic_controls"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void multipleCyclesOfCheckboxToggleWork() {
        DynamicControlsPage p = page()
                .toggleCheckbox()
                .toggleCheckbox()
                .toggleCheckbox();
        Assert.assertTrue(p.isCheckboxGone(),
                "After 3 toggles (odd), checkbox should be gone");
    }
}
