package com.autoframe.pages.herokuapp;

import com.autoframe.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class FileUploadPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/upload";

    private final By fileInput      = By.id("file-upload");
    private final By uploadBtn      = By.id("file-submit");
    private final By uploadedFile   = By.id("uploaded-files");
    private final By dragDropZone   = By.id("drag-drop-upload");
    private final By pageHeading    = By.tagName("h3");

    public FileUploadPage open() {
        driver.get(URL);
        return this;
    }

    public String getPageHeading() {
        return getText(pageHeading);
    }

    @Step("Upload file: {absolutePath}")
    public FileUploadPage uploadFile(String absolutePath) {
        find(fileInput, com.autoframe.enums.WaitStrategy.PRESENCE).sendKeys(absolutePath);
        return this;
    }

    @Step("Click Upload button")
    public FileUploadPage clickUpload() {
        click(uploadBtn);
        return this;
    }

    public String getUploadedFileName() {
        return getText(uploadedFile);
    }

    public boolean isFileInputPresent() {
        return isDisplayed(fileInput);
    }

    public boolean isUploadButtonPresent() {
        return isDisplayed(uploadBtn);
    }

    public boolean isDragDropZonePresent() {
        return isDisplayed(dragDropZone);
    }
}
