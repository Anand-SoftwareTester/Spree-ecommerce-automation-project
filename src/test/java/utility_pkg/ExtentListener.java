package utility_pkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.*;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.Status;

import base.Base_class;

public class ExtentListener extends Base_class implements ITestListener {

    public static ExtentReports extent = ExtentManager.getInstance();
    public static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
        test.log(Status.FAIL, result.getThrowable());

        String screenshotPath = takeScreenshot(result.getMethod().getMethodName());

        // No try/catch needed - method does not throw IOException
        test.addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

    public String takeScreenshot(String screenshotName) {
        String path = "C:\\Users\\anand\\OneDrive\\Desktop\\Automation_project" + screenshotName + ".png";

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
            FileHandler.copy(srcFile, new File(path));
        } 
        catch (IOException e) {
            e.printStackTrace();
        }

        return path;
    }
}
