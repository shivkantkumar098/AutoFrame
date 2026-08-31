package com.autoframe.driver;

import com.autoframe.config.ConfigManager;
import com.autoframe.enums.Browser;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class BrowserFactory {

    private static final Logger log = LogManager.getLogger(BrowserFactory.class);

    private BrowserFactory() {}

    public static WebDriver create(Browser browser) {
        boolean gridEnabled = ConfigManager.getInstance().getBoolean("grid.enabled");
        WebDriver driver = gridEnabled ? remote(browser) : local(browser);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        // explicit waits only — implicit wait + explicit wait interact badly
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        return driver;
    }

    private static WebDriver local(Browser browser) {
        switch (browser) {
            case FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                log.info("Launching local Firefox");
                return new FirefoxDriver(DriverOptions.firefoxOptions());
            case EDGE:
                WebDriverManager.edgedriver().setup();
                log.info("Launching local Edge");
                return new EdgeDriver(DriverOptions.edgeOptions());
            case CHROME:
            default:
                WebDriverManager.chromedriver().setup();
                log.info("Launching local Chrome");
                return new ChromeDriver(DriverOptions.chromeOptions());
        }
    }

    private static WebDriver remote(Browser browser) {
        String hubUrl = ConfigManager.getInstance().get("grid.hub.url");
        try {
            RemoteWebDriver driver;
            switch (browser) {
                case FIREFOX:
                    driver = new RemoteWebDriver(new URL(hubUrl), DriverOptions.firefoxOptions());
                    break;
                case EDGE:
                    driver = new RemoteWebDriver(new URL(hubUrl), DriverOptions.edgeOptions());
                    break;
                case CHROME:
                default:
                    driver = new RemoteWebDriver(new URL(hubUrl), DriverOptions.chromeOptions());
            }
            log.info("Remote {} driver connected to grid at {}", browser, hubUrl);
            return driver;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Grid hub URL is malformed: " + hubUrl, e);
        }
    }
}
