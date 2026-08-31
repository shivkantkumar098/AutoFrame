package com.autoframe.driver;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

final class DriverOptions {

    private static final boolean HEADLESS =
            Boolean.parseBoolean(System.getProperty("headless", "false"));

    private DriverOptions() {}

    static ChromeOptions chromeOptions() {
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--disable-extensions");
        opts.addArguments("--disable-gpu");
        opts.addArguments("--disable-dev-shm-usage");
        opts.addArguments("--no-sandbox");
        opts.addArguments("--remote-allow-origins=*");
        if (HEADLESS) {
            opts.addArguments("--headless=new");
            opts.addArguments("--window-size=1920,1080");
        }
        return opts;
    }

    static FirefoxOptions firefoxOptions() {
        FirefoxOptions opts = new FirefoxOptions();
        if (HEADLESS) {
            opts.addArguments("--headless");
            opts.addArguments("--width=1920");
            opts.addArguments("--height=1080");
        }
        return opts;
    }

    static EdgeOptions edgeOptions() {
        EdgeOptions opts = new EdgeOptions();
        opts.addArguments("--disable-extensions");
        if (HEADLESS) {
            opts.addArguments("--headless=new");
            opts.addArguments("--window-size=1920,1080");
        }
        return opts;
    }
}
