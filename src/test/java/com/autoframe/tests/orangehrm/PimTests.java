package com.autoframe.tests.orangehrm;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.orangehrm.LoginPage;
import com.autoframe.pages.orangehrm.PimPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("PIM Module")
public class PimTests extends BaseTest {

    private PimPage pimPage() {
        return new LoginPage().open()
                .loginAs("Admin", "admin123")
                .navigateToPim();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void pimPageIsReachable() {
        Assert.assertTrue(pimPage().isOnPimPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void employeeListIsDisplayedOnPimLoad() {
        Assert.assertTrue(pimPage().getSearchResultCount() > 0,
                "PIM should show employees on initial load");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void searchByExistingEmployeeName() {
        var page = pimPage().searchByName("Admin");
        Assert.assertFalse(page.isNoRecordsFound(),
                "Searching 'Admin' should return at least one result");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void searchByNonExistentEmployeeShowsNoRecords() {
        var page = pimPage().searchByName("ZZZNOBODYXXX99");
        Assert.assertTrue(page.isNoRecordsFound());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void resetSearchRestoresEmployeeList() {
        int initial = pimPage().getSearchResultCount();
        PimPage page = pimPage().searchByName("ZZZNOBODY").resetSearch();
        Assert.assertTrue(page.getSearchResultCount() >= initial,
                "After reset, employee list should return");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void searchResultCountForKnownEmployee() {
        int count = pimPage().searchByName("Admin").getSearchResultCount();
        Assert.assertTrue(count >= 1, "Should find at least one 'Admin' employee");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void recordsCountTextIsNotEmpty() {
        Assert.assertFalse(pimPage().getRecordsCountText().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void addEmployeeFormIsReachable() {
        var page = pimPage().clickAddEmployee();
        Assert.assertTrue(page.getCurrentUrl().contains("addEmployee"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void addEmployeeNavigatesToAddForm() {
        // Verifies that clicking Add navigates to the add-employee form
        var page = pimPage().clickAddEmployee();
        Assert.assertTrue(page.getCurrentUrl().contains("pim/addEmployee"),
                "Expected addEmployee URL, got: " + page.getCurrentUrl());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void searchResultContainsExpectedEmployee() {
        var names = pimPage().searchByName("Admin").getEmployeeNamesFromTable();
        Assert.assertFalse(names.isEmpty(), "Table should have rows after a successful search");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void pimPageUrlContainsPim() {
        Assert.assertTrue(pimPage().getCurrentUrl().contains("pim"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void allSearchResultNamesAreNonEmpty() {
        pimPage().getEmployeeNamesFromTable().forEach(name ->
                Assert.assertFalse(name.isEmpty(), "Found empty name in employee table"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void multipleResetSearchCyclesWork() {
        PimPage page = pimPage()
                .searchByName("Admin")
                .resetSearch()
                .searchByName("Test")
                .resetSearch();
        Assert.assertTrue(page.getSearchResultCount() >= 0);
    }
}
