package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicPage extends BasePage {

    public DynamicPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By startBtn = By.xpath("//button[text()='Start']");
    By finishText = By.id("finish");

    // Open Dynamic Loading Page
    public void openDynamicPage() {

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
    }

    // Click Start Button
    public void clickStart() {

        driver.findElement(startBtn).click();
    }

    // Get Loaded Text
    public String getLoadedText() {

        waitForElement(driver.findElement(finishText));

        return driver.findElement(finishText).getText();
    }
}