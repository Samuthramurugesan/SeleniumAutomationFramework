package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class uploadPage extends BasePage {

    public uploadPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By chooseFile = By.id("file-upload");
    By uploadBtn = By.id("file-submit");
    By uploadedFile = By.id("uploaded-files");

    // Open Upload Page
    public void openUploadPage() {

        driver.get("https://the-internet.herokuapp.com/upload");
    }

    // Upload File
    public void uploadFile(String filePath) {

        driver.findElement(chooseFile).sendKeys(filePath);

        driver.findElement(uploadBtn).click();
    }

    // Get Uploaded Filename
    public String getUploadedFileName() {

        return driver.findElement(uploadedFile).getText();
    }
}