package com.autoframe.base;

import com.autoframe.driver.DriverManager;
import com.autoframe.enums.WaitStrategy;
import com.autoframe.utils.WaitUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final Logger log = LogManager.getLogger(getClass());

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    protected WebElement find(By locator, WaitStrategy strategy) {
        switch (strategy) {
            case CLICKABLE: return WaitUtil.waitForClickable(locator);
            case VISIBLE:   return WaitUtil.waitForVisible(locator);
            case PRESENCE:  return WaitUtil.waitForPresence(locator);
            default:        return driver.findElement(locator);
        }
    }

    protected void click(By locator) {
        find(locator, WaitStrategy.CLICKABLE).click();
    }

    protected void click(WebElement element) {
        WaitUtil.waitForClickable(element).click();
    }

    protected void type(By locator, String text) {
        WebElement el = find(locator, WaitStrategy.VISIBLE);
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(By locator) {
        return find(locator, WaitStrategy.VISIBLE).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected void selectByVisibleText(By locator, String text) {
        new Select(find(locator, WaitStrategy.VISIBLE)).selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value) {
        new Select(find(locator, WaitStrategy.VISIBLE)).selectByValue(value);
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void hover(By locator) {
        new Actions(driver).moveToElement(find(locator, WaitStrategy.VISIBLE)).perform();
    }

    protected void pressEnter(By locator) {
        find(locator, WaitStrategy.VISIBLE).sendKeys(Keys.ENTER);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    protected void waitForPageLoad() {
        WaitUtil.waitForPageLoad();
    }

    protected boolean urlContains(String fragment) {
        try {
            return WaitUtil.waitForUrlContains(fragment, 5);
        } catch (Exception e) {
            return driver.getCurrentUrl().contains(fragment);
        }
    }

    protected boolean waitForInvisibility(By locator) {
        return WaitUtil.waitForInvisibility(locator);
    }

    protected String getAttribute(By locator, String attribute) {
        return find(locator, WaitStrategy.PRESENCE).getAttribute(attribute);
    }
}
