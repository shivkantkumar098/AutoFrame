package com.autoframe.utils;

import com.autoframe.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {

    private static final Logger log = LogManager.getLogger(ScreenshotUtil.class);
    private static final String SCREENSHOT_DIR = "test-output/screenshots/";
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtil() {}

    public static byte[] captureAsBytes() {
        try {
            WebDriver driver = DriverManager.getDriver();
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            log.error("Screenshot capture failed: {}", e.getMessage());
            return null;
        }
    }

    public static String captureToFile(String testName) {
        try {
            byte[] bytes = captureAsBytes();
            if (bytes == null) return null;
            String ts = LocalDateTime.now().format(FMT);
            Path dir = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dir);
            Path dest = dir.resolve(testName + "_" + ts + ".png");
            Files.write(dest, bytes);
            log.info("Screenshot saved: {}", dest);
            return dest.toString();
        } catch (IOException e) {
            log.error("Could not save screenshot: {}", e.getMessage());
            return null;
        }
    }
}
