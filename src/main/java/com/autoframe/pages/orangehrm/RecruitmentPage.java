package com.autoframe.pages.orangehrm;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class RecruitmentPage extends BasePage {

    private final By addVacancyBtn      = By.xpath("//button[normalize-space()='Add']");
    private final By vacancyNameInput   = By.cssSelector("input[placeholder='Type for hints...']");
    private final By jobTitleDropdown   = By.xpath("(//div[@class='oxd-select-wrapper'])[1]");
    private final By statusDropdown     = By.xpath("(//div[@class='oxd-select-wrapper'])[2]");
    private final By searchBtn          = By.xpath("//button[@type='submit']");
    private final By resetBtn           = By.xpath("//button[normalize-space()='Reset']");
    private final By tableRows          = By.cssSelector(".oxd-table-body .oxd-table-row");
    private final By noRecordsMsg       = By.xpath("//span[text()='No Records Found']");
    private final By candidatesMenuItem = By.xpath("//a[.//span[text()='Candidates']]");
    private final By vacanciesMenuItem  = By.xpath("//a[.//span[text()='Vacancies']]");
    private final By pageHeader         = By.cssSelector(".oxd-topbar-header-breadcrumb h6");

    public boolean isOnRecruitmentPage() {
        return urlContains("recruitment");
    }

    public String getPageHeader() {
        return getText(pageHeader);
    }

    public boolean isAddVacancyButtonVisible() {
        return isDisplayed(addVacancyBtn);
    }

    @Step("Navigate to Vacancies tab")
    public RecruitmentPage clickVacancies() {
        click(vacanciesMenuItem);
        return this;
    }

    @Step("Navigate to Candidates tab")
    public RecruitmentPage clickCandidates() {
        click(candidatesMenuItem);
        return this;
    }

    @Step("Search vacancies by status: {status}")
    public RecruitmentPage filterByStatus(String status) {
        selectByVisibleText(statusDropdown, status);
        click(searchBtn);
        return this;
    }

    @Step("Reset recruitment search")
    public RecruitmentPage resetSearch() {
        click(resetBtn);
        return this;
    }

    public int getVacancyCount() {
        if (isDisplayed(noRecordsMsg)) return 0;
        return findAll(tableRows).size();
    }

    public boolean isNoRecordsDisplayed() {
        return isDisplayed(noRecordsMsg);
    }

    public List<String> getVacancyNames() {
        return findAll(By.cssSelector(".oxd-table-cell:nth-child(2) div")).stream()
                .map(WebElement::getText)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}
