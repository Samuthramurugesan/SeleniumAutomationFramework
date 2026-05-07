package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void jsAlertTest() {

        AlertPage ap = new AlertPage(driver);


        ap.openAlertPage();


        ap.handleJSAlert();


        Assert.assertTrue(ap.getResult().contains("You successfully clicked an alert"));

        System.out.println("JS Alert Test Passed");
    }

    @Test
    public void jsConfirmTest() {

        AlertPage ap = new AlertPage(driver);

        ap.openAlertPage();

        ap.handleJSConfirm();

        Assert.assertTrue(ap.getResult().contains("Cancel"));

        System.out.println("JS Confirm Test Passed");
    }

    @Test
    public void jsPromptTest() {

        AlertPage ap = new AlertPage(driver);

        ap.openAlertPage();

        ap.handleJSPrompt("Samu");

        Assert.assertTrue(ap.getResult().contains("Samu"));

        System.out.println("JS Prompt Test Passed");
    }
}