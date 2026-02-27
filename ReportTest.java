package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.ReportPage;
import utils.ExtentReportManager;

/**
 * ReportTest - Test cases for the Report Generation module.
 */
public class ReportTest extends BaseTest {

    private ReportPage reportPage;

    @BeforeMethod
    public void navigateToReports() {
        LoginPage loginPage = new LoginPage();
        HomePage homePage = loginPage.login(
                ConfigReader.getUsername(), ConfigReader.getPassword());
        reportPage = homePage.goToReports();
    }

    @Test(priority = 1, description = "Verify Report page is displayed")
    public void tc01_verifyReportPageDisplayed() {
        ExtentReportManager.createTest("TC01 - Report Page Displayed",
                "Verify Report page loads correctly");

        Assert.assertTrue(reportPage.isReportPageDisplayed(),
                "Report page title should be visible");
        ExtentReportManager.logPass("Report page loaded successfully");
    }

    @Test(priority = 2, description = "Verify report generation with valid inputs")
    public void tc02_generateReport() {
        ExtentReportManager.createTest("TC02 - Generate Report",
                "Verify report is generated with valid type and date range");

        ExtentReportManager.logInfo("Generating Monthly report for Jan 2025");
        reportPage.generateReport("Monthly", "01/01/2025", "31/01/2025");

        Assert.assertTrue(reportPage.isReportGenerated(),
                "Report preview table should be displayed after generation");
        ExtentReportManager.logPass("Report generated successfully. Rows: "
                + reportPage.getReportRowCount());
    }

    @Test(priority = 3, description = "Verify success message after report generation")
    public void tc03_verifySuccessMessage() {
        ExtentReportManager.createTest("TC03 - Report Success Message",
                "Verify success message appears after report generation");

        reportPage.generateReport("Weekly", "01/01/2025", "07/01/2025");

        Assert.assertTrue(reportPage.isSuccessMessageDisplayed(),
                "Success message should appear after report generation");
        ExtentReportManager.logPass("Success message: " + reportPage.getSuccessMessage());
    }

    @Test(priority = 4, description = "Verify download button is enabled after report generation")
    public void tc04_verifyDownloadEnabled() {
        ExtentReportManager.createTest("TC04 - Download Button Enabled",
                "Verify Download button is active after report generation");

        reportPage.generateReport("Monthly", "01/01/2025", "31/01/2025");

        Assert.assertTrue(reportPage.isDownloadButtonEnabled(),
                "Download button should be enabled after generating report");
        ExtentReportManager.logPass("Download button is enabled");
    }
}
