package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener - Implements ITestListener to hook into TestNG lifecycle.
 * Automatically creates Extent Report entries for each test method.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        ExtentReportManager.createTest(testName,
                description.isEmpty() ? testName : description);
        ExtentReportManager.logInfo("Starting test: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.logPass("Test PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        byte[] screenshot = ((org.openqa.selenium.TakesScreenshot)
                DriverManager.getDriver())
                .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
        ExtentReportManager.logFailWithScreenshot(
                "Test FAILED: " + result.getThrowable().getMessage(), screenshot);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.logSkip("Test SKIPPED: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.initReport();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flushReport();
    }
}
