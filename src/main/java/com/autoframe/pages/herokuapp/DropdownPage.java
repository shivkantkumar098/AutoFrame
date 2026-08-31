package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class DropdownPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/dropdown";

    private final By dropdown  = By.id("dropdown");
    private final By pageTitle = By.tagName("h3");

    public DropdownPage open() {
        driver.get(URL);
        return this;
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    @Step("Select dropdown option: {visibleText}")
    public DropdownPage selectByText(String visibleText) {
        selectByVisibleText(dropdown, visibleText);
        return this;
    }

    @Step("Select dropdown by value: {value}")
    public DropdownPage selectByValue(String value) {
        selectByValue(dropdown, value);
        return this;
    }

    public String getSelectedOption() {
        return new Select(find(dropdown, com.autoframe.enums.WaitStrategy.VISIBLE))
                .getFirstSelectedOption().getText();
    }

    public List<String> getAllOptions() {
        return new Select(find(dropdown, com.autoframe.enums.WaitStrategy.VISIBLE))
                .getOptions().stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public int getOptionCount() {
        return getAllOptions().size();
    }
}
