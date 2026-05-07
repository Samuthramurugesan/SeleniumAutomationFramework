package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Checkboxpage;

public class CheckboxTest extends BaseTest {

    @Test
    public void checkboxTest() {

        Checkboxpage cb = new Checkboxpage(driver);


        cb.openCheckboxPage();


        cb.clickCheckbox1();


        Assert.assertTrue(cb.isCheckbox1Selected());


        Assert.assertTrue(cb.isCheckbox2Selected());

        System.out.println("Checkbox Test Passed");
    }
}