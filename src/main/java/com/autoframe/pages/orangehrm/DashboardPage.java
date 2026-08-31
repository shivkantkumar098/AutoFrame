package com.autoframe.pages.orangehrm;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DashboardPage extends BasePage {

    private final By pageHeader         = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    private final By pimMenuItem        = By.xpath("//span[text()='PIM']");
    private final By leaveMenuItem      = By.xpath("//span[text()='Leave']");
    private final By recruitmentMenuItem = By.xpath("//span[text()='Recruitment']");
    private final By userDropdown       = By.cssSelector(".oxd-userdropdown-tab");
    private final By logoutOption       = By.xpath("//a[text()='Logout']");
    private final By quickLaunchWidgets = By.cssSelector(".orangehrm-quick-launch-card");
    private final By sideNavLinks       = By.cssSelector(".oxd-nav-item");

    public boolean isOnDashboard() {
        return urlContains("dashboard");
    }

    public String getDashboardHeader() {
        return getText(pageHeader);
    }

    public int getQuickLaunchWidgetCount() {
        return findAll(quickLaunchWidgets).size();
    }

    public int getSideNavItemCount() {
        return findAll(sideNavLinks).size();
    }

    @Step("Navigate to PIM")
    public PimPage navigateToPim() {
        click(pimMenuItem);
        return new PimPage();
    }

    @Step("Navigate to Leave")
    public LeaveManagementPage navigateToLeave() {
        click(leaveMenuItem);
        return new LeaveManagementPage();
    }

    @Step("Navigate to Recruitment")
    public RecruitmentPage navigateToRecruitment() {
        click(recruitmentMenuItem);
        return new RecruitmentPage();
    }

    @Step("Logout")
    public LoginPage logout() {
        click(userDropdown);
        click(logoutOption);
        return new LoginPage();
    }
}
