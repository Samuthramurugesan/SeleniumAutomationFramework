package listeners;

import base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

public class TestListener extends BaseTest implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        // Screenshot capture
        File src = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        // Folder + file name
        File dest = new File(
                "screenshots/" + result.getName() + ".png"
        );

        try {
            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot Saved");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}