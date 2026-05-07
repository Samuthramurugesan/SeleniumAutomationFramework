package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.uploadPage;

public class UploadTest extends BaseTest {

    @Test
    public void fileUploadTest() {

        uploadPage up = new uploadPage(driver);


        up.openUploadPage();

        String filePath = "C:\\Users\\samut\\OneDrive\\Desktop\\test.txt.txt";


        up.uploadFile(filePath);


        Assert.assertEquals(up.getUploadedFileName(), "test.txt.txt");

        System.out.println("File Upload Test Passed");
    }
}