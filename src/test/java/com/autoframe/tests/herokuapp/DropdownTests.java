package com.autoframe.tests.herokuapp;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.herokuapp.DropdownPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("The Internet - Herokuapp")
@Feature("Dropdown")
public class DropdownTests extends BaseTest {

    private DropdownPage dropdownPage() {
        return new DropdownPage().open();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void dropdownPageTitleContainsDropdown() {
        Assert.assertTrue(dropdownPage().getPageTitle().contains("Dropdown"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void option1IsSelectable() {
        DropdownPage page = dropdownPage().selectByText("Option 1");
        Assert.assertEquals(page.getSelectedOption(), "Option 1");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void option2IsSelectable() {
        DropdownPage page = dropdownPage().selectByText("Option 2");
        Assert.assertEquals(page.getSelectedOption(), "Option 2");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void selectByValueOption1() {
        DropdownPage page = dropdownPage().selectByValue("1");
        Assert.assertEquals(page.getSelectedOption(), "Option 1");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void selectByValueOption2() {
        DropdownPage page = dropdownPage().selectByValue("2");
        Assert.assertEquals(page.getSelectedOption(), "Option 2");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void dropdownHasThreeOptionsIncludingDefault() {
        Assert.assertEquals(dropdownPage().getOptionCount(), 3,
                "Dropdown should have 3 options: default + Option 1 + Option 2");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void optionListContainsExpectedValues() {
        List<String> options = dropdownPage().getAllOptions();
        Assert.assertTrue(options.contains("Option 1"), "Option 1 missing from dropdown");
        Assert.assertTrue(options.contains("Option 2"), "Option 2 missing from dropdown");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void canSwitchBetweenOptions() {
        DropdownPage page = dropdownPage()
                .selectByText("Option 1")
                .selectByText("Option 2");
        Assert.assertEquals(page.getSelectedOption(), "Option 2");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void dropdownPageUrlContainsDropdown() {
        Assert.assertTrue(dropdownPage().getCurrentUrl().contains("dropdown"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void selectionPersistsAfterSwitch() {
        DropdownPage page = dropdownPage()
                .selectByText("Option 2")
                .selectByText("Option 1")
                .selectByText("Option 2");
        Assert.assertEquals(page.getSelectedOption(), "Option 2");
    }
}
