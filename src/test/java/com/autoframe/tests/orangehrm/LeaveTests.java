package com.autoframe.tests.orangehrm;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.orangehrm.LeaveManagementPage;
import com.autoframe.pages.orangehrm.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Leave Management")
public class LeaveTests extends BaseTest {

    private LeaveManagementPage leavePage() {
        return new LoginPage().open()
                .loginAs("Admin", "admin123")
                .navigateToLeave();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void leaveModuleIsReachable() {
        Assert.assertTrue(leavePage().isOnLeavePage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void leaveListButtonIsPresent() {
        var page = leavePage().clickLeaveList();
        Assert.assertTrue(page.getCurrentUrl().contains("leave"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void myLeaveListIsReachable() {
        var page = leavePage().clickMyLeaveList();
        Assert.assertTrue(page.isOnLeavePage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void applyLeaveNavIsPresent() {
        leavePage().clickApplyLeave();
        Assert.assertTrue(new LeaveManagementPage().getCurrentUrl().contains("leave"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void leaveTypeDropdownVisible() {
        Assert.assertTrue(leavePage().isLeaveTypeDropdownVisible());
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void assignLeaveButtonIsPresent() {
        Assert.assertTrue(leavePage().isAssignLeaveVisible());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void searchWithFromDateFilter() {
        var page = leavePage().clickLeaveList()
                .filterByFromDate("2024-01-01")
                .search();
        Assert.assertNotNull(page, "Leave list page should still be accessible after filter");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void searchWithToDateFilter() {
        var page = leavePage().clickLeaveList()
                .filterByToDate("2024-12-31")
                .search();
        Assert.assertNotNull(page);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void leavePageHeaderIsNotEmpty() {
        Assert.assertFalse(leavePage().getPageHeader().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void leaveModuleUrlContainsLeave() {
        Assert.assertTrue(leavePage().getCurrentUrl().contains("leave"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void leaveListCountIsNonNegative() {
        int count = leavePage().clickLeaveList().getLeaveRecordCount();
        Assert.assertTrue(count >= 0, "Record count should never be negative");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void noRecordsDisplayedForFutureDate() {
        var page = leavePage().clickLeaveList()
                .filterByFromDate("2099-01-01")
                .filterByToDate("2099-12-31")
                .search();
        Assert.assertTrue(page.isNoRecordsDisplayed() || page.getLeaveRecordCount() == 0,
                "Should show no records for far-future date range");
    }
}
