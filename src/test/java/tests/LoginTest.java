package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage login = new LoginPage(driver);

        login.openLoginPage();

        login.login("tomsmitha", "SuperSecretPassword!");

        String message = login.getMessage();

        System.out.println("ACTUAL MESSAGE: " + message);

        Assert.assertTrue(message.toLowerCase().contains("logged"));

        System.out.println("Login Successful");
    }

    @Test
    public void invalidLoginTest() {

        LoginPage login = new LoginPage(driver);

        login.openLoginPage();

        login.login("wrongUser", "wrongPass");

        String message = login.getMessage();

        System.out.println("ACTUAL MESSAGE: " + message);

        Assert.assertTrue(message.toLowerCase().contains("invalid"));

        System.out.println("Invalid Login Verified");
    }
}