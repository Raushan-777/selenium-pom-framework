package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.HomePage;
import pages.LoginPage;
import utils.ExtentReportManager;

/**
 * DashboardTest - Test cases for the Dashboard module.
 * Covers: KPI widgets, chart visibility, refresh, navigation.
 */
public class DashboardTest extends BaseTest {

    private DashboardPage dashboardPage;

    @BeforeMethod
    public void navigateToDashboard() {
        LoginPage loginPage = new LoginPage();
        HomePage homePage = loginPage.login(
                ConfigReader.getUsername(), ConfigReader.getPassword());
        dashboardPage = homePage.goToDashboard();
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 1, description = "Verify Dashboard page is displayed after navigation")
    public void tc01_verifyDashboardDisplayed() {
        ExtentReportManager.createTest("TC01 - Dashboard Displayed",
                "Verify Dashboard loads after clicking nav link");

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard title should be visible");
        ExtentReportManager.logPass("Dashboard page loaded successfully");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 2, description = "Verify KPI widgets are displayed on Dashboard")
    public void tc02_verifyKpiWidgets() {
        ExtentReportManager.createTest("TC02 - KPI Widgets",
                "Verify KPI widgets are visible on Dashboard");

        int widgetCount = dashboardPage.getKpiWidgetCount();
        ExtentReportManager.logInfo("KPI widget count: " + widgetCount);

        Assert.assertTrue(widgetCount > 0, "At least one KPI widget should be visible");
        ExtentReportManager.logPass("KPI widgets verified. Count: " + widgetCount);
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 3, description = "Verify chart is rendered on Dashboard")
    public void tc03_verifyChartRendered() {
        ExtentReportManager.createTest("TC03 - Chart Visibility",
                "Verify chart/graph is rendered on Dashboard");

        Assert.assertTrue(dashboardPage.isChartVisible(),
                "Chart container should be visible on Dashboard");
        ExtentReportManager.logPass("Chart rendered successfully on Dashboard");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 4, description = "Verify user count and active session widgets")
    public void tc04_verifyCountWidgets() {
        ExtentReportManager.createTest("TC04 - Count Widgets",
                "Verify Total Users and Active Sessions widget data");

        String totalUsers = dashboardPage.getTotalUsersCount();
        String activeSessions = dashboardPage.getActiveSessionsCount();

        ExtentReportManager.logInfo("Total Users: " + totalUsers);
        ExtentReportManager.logInfo("Active Sessions: " + activeSessions);

        Assert.assertFalse(totalUsers.isEmpty(), "Total Users count should not be empty");
        Assert.assertFalse(activeSessions.isEmpty(), "Active Sessions count should not be empty");
        ExtentReportManager.logPass("Count widgets are displaying data");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 5, description = "Verify Dashboard refresh button works")
    public void tc05_verifyRefresh() {
        ExtentReportManager.createTest("TC05 - Dashboard Refresh",
                "Verify dashboard data refreshes on button click");

        ExtentReportManager.logInfo("Clicking Refresh button");
        dashboardPage.clickRefresh();

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard should still be displayed after refresh");
        ExtentReportManager.logPass("Dashboard refreshed successfully");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 6, description = "Verify Revenue widget is visible")
    public void tc06_verifyRevenueWidget() {
        ExtentReportManager.createTest("TC06 - Revenue Widget",
                "Verify Revenue widget is displayed on Dashboard");

        Assert.assertTrue(dashboardPage.isRevenueWidgetDisplayed(),
                "Revenue widget should be visible on Dashboard");
        ExtentReportManager.logPass("Revenue widget displayed correctly");
    }
}
