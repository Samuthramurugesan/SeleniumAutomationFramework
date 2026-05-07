package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By jsAlert = By.xpath("//button[text()='Click for JS Alert']");
    By jsConfirm = By.xpath("//button[text()='Click for JS Confirm']");
    By jsPrompt = By.xpath("//button[text()='Click for JS Prompt']");
    By resultText = By.id("result");

    // Open Alert Page
    public void openAlertPage() {

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }

    // JS Alert
    public void handleJSAlert() {

        driver.findElement(jsAlert).click();

        Alert alert = waitForAlert();

        alert.accept();
    }

    // JS Confirm
    public void handleJSConfirm() {

        driver.findElement(jsConfirm).click();

        Alert alert = waitForAlert();

        alert.dismiss();
    }

    // JS Prompt
    public void handleJSPrompt(String text) {

        driver.findElement(jsPrompt).click();

        Alert alert = waitForAlert();

        alert.sendKeys(text);

        alert.accept();
    }

    // Result Message
    public String getResult() {

        return driver.findElement(resultText).getText();
    }
}