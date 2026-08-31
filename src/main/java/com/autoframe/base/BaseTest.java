package com.autoframe.base;

import com.autoframe.config.ConfigManager;
import com.autoframe.driver.BrowserFactory;
import com.autoframe.driver.DriverManager;
import com.autoframe.enums.Browser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.lang.reflect.Method;

@Listeners({com.autoframe.listeners.TestListener.class})
public class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional String browserParam, Method method, ITestContext ctx) {
        // Priority: system property > TestNG parameter > suite default > config default
        if (browserParam == null || browserParam.isEmpty()) {
            browserParam = System.getProperty("browser",
                    ctx.getCurrentXmlTest().getParameter("browser"));
        }
        if (browserParam == null || browserParam.isEmpty()) {
            browserParam = ConfigManager.getInstance().get("default.browser", "chrome");
        }

        Browser browser = Browser.valueOf(browserParam.toUpperCase().trim());
        WebDriver driver = BrowserFactory.create(browser);
        DriverManager.setDriver(driver);
        log.info("[Thread-{}] Starting: {} | Browser: {}",
                Thread.currentThread().getId(), method.getName(), browser);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(Method method) {
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            driver.quit();
            DriverManager.unload();
            log.info("[Thread-{}] Driver quit after: {}",
                    Thread.currentThread().getId(), method.getName());
        }
    }

    protected void navigateTo(String url) {
        DriverManager.getDriver().get(url);
    }
}
