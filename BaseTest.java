package tests;

import config.ConfigReader;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.DriverManager;
import utils.ExtentReportManager;

/**
 * BaseTest - Parent class for all test classes.
 * Handles WebDriver initialisation, teardown, and Extent Report lifecycle.
 * All test classes extend this.
 */
public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void setUpReport() {
        ExtentReportManager.initReport();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        DriverManager.getDriver().get(ConfigReader.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Capture screenshot and log result to Extent Report
        if (result.getStatus() == ITestResult.FAILURE) {
            byte[] screenshot = ((org.openqa.selenium.TakesScreenshot)
                    DriverManager.getDriver())
                    .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
            ExtentReportManager.logFailWithScreenshot(
                    "Test FAILED: " + result.getThrowable().getMessage(), screenshot);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.logPass("Test PASSED: " + result.getName());
        } else {
            ExtentReportManager.logSkip("Test SKIPPED: " + result.getName());
        }

        DriverManager.quitDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownReport() {
        ExtentReportManager.flushReport();
    }
}
