package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Checkboxpage extends BasePage {

    public Checkboxpage(WebDriver driver) {
        super(driver);
    }

    By checkbox1 = By.xpath("(//input[@type='checkbox'])[1]");
    By checkbox2 = By.xpath("(//input[@type='checkbox'])[2]");
    By dropdown = By.id("dropdown");

    public void openCheckboxPage() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    public void openDropdownPage() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
    }

    public void clickCheckbox1() {
        driver.findElement(checkbox1).click();
    }

    public void clickCheckbox2() {
        driver.findElement(checkbox2).click();
    }

    public boolean isCheckbox1Selected() {
        return driver.findElement(checkbox1).isSelected();
    }

    public boolean isCheckbox2Selected() {
        return driver.findElement(checkbox2).isSelected();
    }

    public void selectDropdown(String value) {
        WebElement drop = driver.findElement(dropdown);
        Select select = new Select(drop);
        select.selectByVisibleText(value);
    }

    public String getSelectedOption() {
        Select select = new Select(driver.findElement(dropdown));
        return select.getFirstSelectedOption().getText();
    }
}