package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {


    public LoginPage(WebDriver driver) {

        super(driver);
    }


    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.cssSelector("button[type='submit']");
    By message = By.id("flash");
    By logoutBtn = By.cssSelector("a.button");

    // Open Login Page
    public void openLoginPage() {

        driver.get("https://the-internet.herokuapp.com/login");
    }


    public void login(String user, String pass) {

        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }


    public String getMessage() {

        return driver.findElement(message).getText();
    }


    public void logout() {

        driver.findElement(logoutBtn).click();
    }
}