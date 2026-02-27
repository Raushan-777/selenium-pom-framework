package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SearchPage;
import utils.ExtentReportManager;

/**
 * SearchTest - Test cases for the Search module.
 */
public class SearchTest extends BaseTest {

    private SearchPage searchPage;

    @BeforeMethod
    public void navigateToSearch() {
        LoginPage loginPage = new LoginPage();
        HomePage homePage = loginPage.login(
                ConfigReader.getUsername(), ConfigReader.getPassword());
        searchPage = homePage.goToSearch();
    }

    @Test(priority = 1, description = "Verify search returns results for valid keyword")
    public void tc01_searchWithValidKeyword() {
        ExtentReportManager.createTest("TC01 - Valid Search",
                "Verify search returns results for a valid keyword");

        ExtentReportManager.logInfo("Searching for 'automation'");
        searchPage.search("automation");

        Assert.assertTrue(searchPage.areResultsDisplayed(),
                "Search results should be displayed");
        ExtentReportManager.logPass("Search returned results. Count: "
                + searchPage.getResultCount());
    }

    @Test(priority = 2, description = "Verify no results message for invalid keyword")
    public void tc02_searchWithInvalidKeyword() {
        ExtentReportManager.createTest("TC02 - Invalid Search",
                "Verify 'No Results' message for unrecognised keyword");

        searchPage.search("xyzabc123notfound");

        Assert.assertTrue(searchPage.isNoResultsMessageDisplayed(),
                "No results message should be displayed");
        ExtentReportManager.logPass("No results message displayed correctly");
    }

    @Test(priority = 3, description = "Verify search results count text is displayed")
    public void tc03_verifyResultCountText() {
        ExtentReportManager.createTest("TC03 - Result Count Text",
                "Verify result count text is shown after search");

        searchPage.search("test");
        String countText = searchPage.getResultCountText();

        Assert.assertFalse(countText.isEmpty(), "Result count text should not be empty");
        ExtentReportManager.logPass("Result count text: " + countText);
    }

    @Test(priority = 4, description = "Verify search field is cleared after clear button click")
    public void tc04_clearSearch() {
        ExtentReportManager.createTest("TC04 - Clear Search",
                "Verify search field is cleared when Clear is clicked");

        searchPage.search("automation");
        searchPage.clearSearch();

        Assert.assertFalse(searchPage.areResultsDisplayed(),
                "Results should be cleared after clicking Clear");
        ExtentReportManager.logPass("Search cleared successfully");
    }
}
