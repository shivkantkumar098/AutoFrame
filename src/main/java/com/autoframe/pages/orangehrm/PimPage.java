package com.autoframe.pages.orangehrm;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class PimPage extends BasePage {

    private final By addEmployeeBtn     = By.xpath("//button[normalize-space()='Add']");
    private final By searchBtn          = By.xpath("//button[@type='submit']");
    private final By resetBtn           = By.xpath("//button[normalize-space()='Reset']");
    private final By employeeNameInput  = By.cssSelector("input[placeholder='Type for hints...']");
    private final By tableRows          = By.cssSelector(".oxd-table-body .oxd-table-row");
    private final By noRecordsMsg       = By.xpath("//span[text()='No Records Found']");
    private final By firstNameInput     = By.name("firstName");
    private final By lastNameInput      = By.name("lastName");
    private final By saveBtn            = By.xpath("//button[@type='submit']");
    private final By successToast       = By.cssSelector(".oxd-toast-content .oxd-text");
    private final By recordsCount       = By.cssSelector(".oxd-table-filter-results-text");
    private final By tableCheckboxes    = By.cssSelector(".oxd-table-body .oxd-checkbox-input");
    private final By deleteSelectedBtn  = By.xpath("//button[.//span[text()='Delete Selected']]");
    private final By confirmDeleteBtn   = By.xpath("//button[normalize-space()='Yes, Delete']");
    private final By employeeIdField    = By.xpath("(//div[contains(@class,'oxd-form-row')]//input)[4]");

    public boolean isOnPimPage() {
        return urlContains("pim");
    }

    @Step("Search employee: {name}")
    public PimPage searchByName(String name) {
        type(employeeNameInput, name);
        click(searchBtn);
        return this;
    }

    @Step("Reset search")
    public PimPage resetSearch() {
        click(resetBtn);
        return this;
    }

    public int getSearchResultCount() {
        if (isDisplayed(noRecordsMsg)) return 0;
        return findAll(tableRows).size();
    }

    public boolean isNoRecordsFound() {
        return isDisplayed(noRecordsMsg);
    }

    public String getRecordsCountText() {
        return getText(recordsCount);
    }

    @Step("Navigate to Add Employee form")
    public PimPage clickAddEmployee() {
        click(addEmployeeBtn);
        return this;
    }

    @Step("Fill new employee: {firstName} {lastName}")
    public PimPage fillEmployeeName(String firstName, String lastName) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        return this;
    }

    @Step("Save employee")
    public PimPage saveEmployee() {
        click(saveBtn);
        return this;
    }

    public String getSuccessMessage() {
        return getText(successToast);
    }

    public List<String> getEmployeeNamesFromTable() {
        return findAll(By.cssSelector(".oxd-table-cell:nth-child(3) div")).stream()
                .map(WebElement::getText)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}
