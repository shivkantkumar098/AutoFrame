package com.autoframe.pages.orangehrm;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LeaveManagementPage extends BasePage {

    private final By pageHeader         = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    private final By applyLeaveBtn      = By.xpath("//a[.//span[text()='Apply']]");
    private final By myLeaveListBtn     = By.xpath("//a[.//span[text()='My Leave List']]");
    private final By leaveListBtn       = By.xpath("//a[.//span[text()='Leave List']]");
    private final By entitlementsMenu   = By.xpath("//a[.//span[text()='Entitlements']]");
    private final By leaveTypeDropdown  = By.xpath("(//div[@class='oxd-select-wrapper'])[1]");
    private final By fromDateInput      = By.xpath("(//input[@placeholder='yyyy-dd-mm'])[1]");
    private final By toDateInput        = By.xpath("(//input[@placeholder='yyyy-dd-mm'])[2]");
    private final By searchBtn          = By.xpath("//button[@type='submit']");
    private final By tableRows          = By.cssSelector(".oxd-table-body .oxd-table-row");
    private final By noRecordsMsg       = By.xpath("//span[text()='No Records Found']");
    private final By leaveStatusDropdown = By.xpath("(//div[@class='oxd-select-wrapper'])[2]");
    private final By assignLeaveBtn     = By.xpath("//a[.//span[text()='Assign Leave']]");

    public boolean isOnLeavePage() {
        return urlContains("leave");
    }

    public String getPageHeader() {
        return getText(pageHeader);
    }

    @Step("Click Apply Leave")
    public LeaveManagementPage clickApplyLeave() {
        click(applyLeaveBtn);
        return this;
    }

    @Step("Click My Leave List")
    public LeaveManagementPage clickMyLeaveList() {
        click(myLeaveListBtn);
        return this;
    }

    @Step("Click Leave List")
    public LeaveManagementPage clickLeaveList() {
        click(leaveListBtn);
        return this;
    }

    public int getLeaveRecordCount() {
        if (isDisplayed(noRecordsMsg)) return 0;
        return findAll(tableRows).size();
    }

    public boolean isNoRecordsDisplayed() {
        return isDisplayed(noRecordsMsg);
    }

    @Step("Filter by from date: {date}")
    public LeaveManagementPage filterByFromDate(String date) {
        type(fromDateInput, date);
        return this;
    }

    @Step("Filter by to date: {date}")
    public LeaveManagementPage filterByToDate(String date) {
        type(toDateInput, date);
        return this;
    }

    @Step("Search leave records")
    public LeaveManagementPage search() {
        click(searchBtn);
        return this;
    }

    public boolean isAssignLeaveVisible() {
        return isDisplayed(assignLeaveBtn);
    }

    public boolean isLeaveTypeDropdownVisible() {
        return isDisplayed(leaveTypeDropdown);
    }
}
