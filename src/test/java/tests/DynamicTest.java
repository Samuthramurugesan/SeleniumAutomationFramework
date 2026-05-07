package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicPage;

public class DynamicTest extends BaseTest {

    @Test
    public void dynamicLoadingTest() {

        DynamicPage dp = new DynamicPage(driver);

        // Open page
        dp.openDynamicPage();

        // Click Start
        dp.clickStart();

        // Get loaded text
        String text = dp.getLoadedText();

        // Validation
        Assert.assertEquals(text, "Hello World!");

        System.out.println("Dynamic Loading Test Passed");
    }
}