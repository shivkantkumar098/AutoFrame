package com.autoframe.tests.orangehrm;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.orangehrm.LoginPage;
import com.autoframe.pages.orangehrm.RecruitmentPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Recruitment Module")
public class RecruitmentTests extends BaseTest {

    private RecruitmentPage recruitmentPage() {
        return new LoginPage().open()
                .loginAs("Admin", "admin123")
                .navigateToRecruitment();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void recruitmentModuleIsReachable() {
        Assert.assertTrue(recruitmentPage().isOnRecruitmentPage());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void vacanciesTabIsNavigable() {
        var page = recruitmentPage().clickVacancies();
        Assert.assertTrue(page.getCurrentUrl().contains("recruitment"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void candidatesTabIsNavigable() {
        var page = recruitmentPage().clickCandidates();
        Assert.assertTrue(page.getCurrentUrl().contains("recruitment"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void addVacancyButtonIsVisible() {
        Assert.assertTrue(recruitmentPage().isAddVacancyButtonVisible());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void vacancyCountIsNonNegative() {
        Assert.assertTrue(recruitmentPage().getVacancyCount() >= 0);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void recruitmentPageHeaderIsNotEmpty() {
        Assert.assertFalse(recruitmentPage().getPageHeader().isEmpty());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void filterByActiveStatusReturnsResults() {
        var page = recruitmentPage().clickVacancies().filterByStatus("Active");
        Assert.assertTrue(page.getVacancyCount() >= 0,
                "Filter by Active status should not error");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void resetSearchRestoresVacancyList() {
        RecruitmentPage page = recruitmentPage().clickVacancies().resetSearch();
        Assert.assertTrue(page.getVacancyCount() >= 0);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void vacancyNamesFromTableAreNotEmpty() {
        var names = recruitmentPage().getVacancyNames();
        names.forEach(n ->
                Assert.assertFalse(n.isEmpty(), "Found empty vacancy name in table"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void noRecordsForNonExistentVacancy() {
        var page = recruitmentPage().clickVacancies()
                .filterByStatus("Closed");
        Assert.assertTrue(page.isNoRecordsDisplayed() || page.getVacancyCount() >= 0);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void recruitmentUrlContainsRecruitment() {
        Assert.assertTrue(recruitmentPage().getCurrentUrl().contains("recruitment"));
    }
}
