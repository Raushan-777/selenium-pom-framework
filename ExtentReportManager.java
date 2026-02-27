package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ExtentReportManager - Manages Extent Reports lifecycle.
 * Generates rich HTML reports with test steps, pass/fail status,
 * and screenshots on failure.
 */
public class ExtentReportManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static final String REPORT_PATH = "reports/ExtentReport_"
            + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))
            + ".html";

    /**
     * Initialises the Extent Report. Call once before the test suite.
     */
    public static void initReport() {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH);
        sparkReporter.config().setDocumentTitle("Selenium POM Test Report");
        sparkReporter.config().setReportName("Automation Test Results");
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setTimeStampFormat("dd/MM/yyyy HH:mm:ss");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Framework", "Selenium POM");
        extent.setSystemInfo("Author", "Raushan Kumar Gupta");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Browser", config.ConfigReader.getBrowser());
    }

    /**
     * Creates a new test node in the report.
     */
    public static void createTest(String testName, String description) {
        ExtentTest extentTest = extent.createTest(testName, description);
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    /**
     * Logs a PASS step.
     */
    public static void logPass(String message) {
        test.get().log(Status.PASS, message);
    }

    /**
     * Logs a FAIL step with screenshot.
     */
    public static void logFail(String message) {
        test.get().log(Status.FAIL, message);
    }

    /**
     * Logs a FAIL with screenshot bytes attached.
     */
    public static void logFailWithScreenshot(String message, byte[] screenshot) {
        test.get().fail(message,
                com.aventstack.extentreports.MediaEntityBuilder
                        .createScreenCaptureFromBase64String(
                                java.util.Base64.getEncoder().encodeToString(screenshot))
                        .build());
    }

    /**
     * Logs an INFO step.
     */
    public static void logInfo(String message) {
        test.get().log(Status.INFO, message);
    }

    /**
     * Logs a SKIP step.
     */
    public static void logSkip(String message) {
        test.get().log(Status.SKIP, message);
    }

    /**
     * Flushes and writes the report to disk. Call once after all tests.
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
