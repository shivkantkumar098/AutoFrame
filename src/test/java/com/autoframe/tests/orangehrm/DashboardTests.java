package com.autoframe.tests.orangehrm;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.orangehrm.DashboardPage;
import com.autoframe.pages.orangehrm.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Dashboard")
public class DashboardTests extends BaseTest {

    private DashboardPage dashboard() {
        return new LoginPage().open().loginAs("Admin", "admin123");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void dashboardUrlAfterLogin() {
        Assert.assertTrue(dashboard().isOnDashboard());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void dashboardHeaderIsDashboard() {
        Assert.assertEquals(dashboard().getDashboardHeader(), "Dashboard");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void quickLaunchWidgetsArePresent() {
        Assert.assertTrue(dashboard().getQuickLaunchWidgetCount() > 0,
                "Expected at least one quick-launch widget on dashboard");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void pimMenuItemNavigatesToPimModule() {
        var pim = dashboard().navigateToPim();
        Assert.assertTrue(pim.isOnPimPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void leaveMenuItemNavigatesToLeaveModule() {
        var leave = dashboard().navigateToLeave();
        Assert.assertTrue(leave.isOnLeavePage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void recruitmentMenuNavigatesToRecruitment() {
        var rec = dashboard().navigateToRecruitment();
        Assert.assertTrue(rec.isOnRecruitmentPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void sideNavHasExpectedModules() {
        Assert.assertTrue(dashboard().getSideNavItemCount() >= 5,
                "Side nav should list at least 5 module links");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void logoutFromDashboard() {
        dashboard().logout();
        Assert.assertTrue(new LoginPage().getCurrentUrl().contains("auth/login"),
                "Should redirect to login after logout");
    }
}
