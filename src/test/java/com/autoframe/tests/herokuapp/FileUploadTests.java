package com.autoframe.tests.herokuapp;

import com.autoframe.annotations.FrameworkAnnotation;
import com.autoframe.base.BaseTest;
import com.autoframe.pages.herokuapp.FileUploadPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Epic("The Internet - Herokuapp")
@Feature("File Upload")
public class FileUploadTests extends BaseTest {

    private FileUploadPage fileUploadPage() {
        return new FileUploadPage().open();
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"}, category = "Smoke")
    public void fileInputIsPresentOnPageLoad() {
        Assert.assertTrue(fileUploadPage().isFileInputPresent());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void uploadButtonIsPresentOnPageLoad() {
        Assert.assertTrue(fileUploadPage().isUploadButtonPresent());
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void dragDropZoneIsPresentOnPageLoad() {
        Assert.assertTrue(fileUploadPage().isDragDropZonePresent());
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void pageHeadingContainsFileUploader() {
        Assert.assertTrue(fileUploadPage().getPageHeading().contains("File Uploader"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @FrameworkAnnotation(author = {"shivkant"}, priority = "P1")
    public void uploadTextFileAndVerifyFileName() throws IOException {
        Path temp = Files.createTempFile("autoframe_upload_test", ".txt");
        Files.writeString(temp, "AutoFrame Upload Test Content");
        String expectedName = temp.getFileName().toString();
        String uploaded = fileUploadPage()
                .uploadFile(temp.toAbsolutePath().toString())
                .clickUpload()
                .getUploadedFileName();
        Assert.assertEquals(uploaded, expectedName, "Uploaded filename should match");
        Files.deleteIfExists(temp);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @FrameworkAnnotation(author = {"shivkant"})
    public void uploadCsvFileSuccessfully() throws IOException {
        Path temp = Files.createTempFile("testdata_", ".csv");
        Files.writeString(temp, "name,email\nuser1,user1@test.com");
        String uploaded = fileUploadPage()
                .uploadFile(temp.toAbsolutePath().toString())
                .clickUpload()
                .getUploadedFileName();
        Assert.assertFalse(uploaded.isEmpty(), "Uploaded file name should not be empty");
        Files.deleteIfExists(temp);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void fileUploadPageUrlContainsUpload() {
        Assert.assertTrue(fileUploadPage().getCurrentUrl().contains("upload"));
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @FrameworkAnnotation(author = {"shivkant"})
    public void uploadJsonFileSuccessfully() throws IOException {
        Path temp = Files.createTempFile("config_", ".json");
        Files.writeString(temp, "{\"framework\":\"AutoFrame\",\"version\":\"2.1.0\"}");
        String uploaded = fileUploadPage()
                .uploadFile(temp.toAbsolutePath().toString())
                .clickUpload()
                .getUploadedFileName();
        Assert.assertTrue(uploaded.endsWith(".json"), "JSON file upload should show .json extension");
        Files.deleteIfExists(temp);
    }
}
