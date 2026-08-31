package com.autoframe.listeners;

import com.autoframe.driver.DriverManager;
import com.autoframe.utils.ScreenshotUtil;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info(">>> STARTED  : [{}]", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("<<< PASSED   : [{}] ({} ms)",
                result.getName(), result.getEndMillis() - result.getStartMillis());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("<<< FAILED   : [{}] — {}",
                result.getName(), result.getThrowable().getMessage());
        attachScreenshot(result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("--- SKIPPED  : [{}]", result.getName());
    }

    private void attachScreenshot(String testName) {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) return;
        byte[] bytes = ScreenshotUtil.captureAsBytes();
        if (bytes != null) {
            Allure.addAttachment(
                    "Failure Screenshot — " + testName,
                    "image/png",
                    new ByteArrayInputStream(bytes),
                    "png"
            );
        }
    }
}
