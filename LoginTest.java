package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ExcelUtils;
import utils.ExtentReportManager;

/**
 * LoginTest - Test cases for the Login module.
 * Covers: valid login, invalid login, empty fields, data-driven login.
 */
public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage();
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 1, description = "Verify login page is displayed on launch")
    public void tc01_verifyLoginPageDisplayed() {
        ExtentReportManager.createTest("TC01 - Login Page Displayed",
                "Verify the login page loads correctly");
        ExtentReportManager.logInfo("Navigating to base URL");

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed");
        ExtentReportManager.logPass("Login page is displayed successfully");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 2, description = "Verify successful login with valid credentials")
    public void tc02_validLogin() {
        ExtentReportManager.createTest("TC02 - Valid Login",
                "Verify user can login with valid credentials");

        ExtentReportManager.logInfo("Entering valid username and password");
        HomePage homePage = loginPage.login(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );

        ExtentReportManager.logInfo("Verifying Home page is displayed after login");
        Assert.assertTrue(homePage.isHomePageDisplayed(),
                "Home page should be displayed after successful login");
        Assert.assertTrue(homePage.isUserLoggedIn(),
                "User avatar should be visible after login");
        ExtentReportManager.logPass("Login successful — Home page displayed");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 3, description = "Verify error message with invalid credentials")
    public void tc03_invalidLogin() {
        ExtentReportManager.createTest("TC03 - Invalid Login",
                "Verify error message appears with invalid credentials");

        ExtentReportManager.logInfo("Entering invalid credentials");
        loginPage.loginWithInvalidCredentials("wrongUser@test.com", "wrongPass123");

        ExtentReportManager.logInfo("Verifying error message");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for invalid credentials");
        Assert.assertFalse(loginPage.getErrorMessage().isEmpty(),
                "Error message text should not be empty");
        ExtentReportManager.logPass("Error message displayed correctly");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 4, description = "Verify login button is disabled when fields are empty")
    public void tc04_emptyCredentials() {
        ExtentReportManager.createTest("TC04 - Empty Credentials",
                "Verify login button behaviour with empty fields");

        ExtentReportManager.logInfo("Clicking login button with empty fields");
        loginPage.loginWithInvalidCredentials("", "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should appear when credentials are empty");
        ExtentReportManager.logPass("Validation for empty credentials passed");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 5, description = "Verify login with invalid password only")
    public void tc05_invalidPasswordOnly() {
        ExtentReportManager.createTest("TC05 - Invalid Password",
                "Verify error with correct username but wrong password");

        loginPage.loginWithInvalidCredentials(ConfigReader.getUsername(), "wrongPassword");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should appear for wrong password");
        ExtentReportManager.logPass("Error message displayed for wrong password");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 6, description = "Data-driven login test from Excel",
            dataProvider = "loginData")
    public void tc06_dataDriverLogin(String username, String password, String expectedResult) {
        ExtentReportManager.createTest("TC06 - Data Driven Login [" + username + "]",
                "Login test using data from Excel sheet");

        ExtentReportManager.logInfo("Testing with username: " + username);
        loginPage.loginWithInvalidCredentials(username, password);

        if (expectedResult.equalsIgnoreCase("pass")) {
            HomePage homePage = new HomePage();
            Assert.assertTrue(homePage.isHomePageDisplayed());
            ExtentReportManager.logPass("Login passed as expected");
        } else {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed());
            ExtentReportManager.logPass("Login failed as expected with error message");
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return ExcelUtils.getTestData(
                "src/test/resources/testdata/LoginData.xlsx", "Login");
    }

    // ────────────────────────────────────────────────────────────────────
    @Test(priority = 7, description = "Verify successful logout")
    public void tc07_verifyLogout() {
        ExtentReportManager.createTest("TC07 - Logout",
                "Verify user can logout successfully");

        HomePage homePage = loginPage.login(
                ConfigReader.getUsername(), ConfigReader.getPassword());
        Assert.assertTrue(homePage.isHomePageDisplayed());

        ExtentReportManager.logInfo("Clicking logout button");
        LoginPage returnedLoginPage = homePage.logout();
        Assert.assertTrue(returnedLoginPage.isLoginPageDisplayed(),
                "Login page should be displayed after logout");
        ExtentReportManager.logPass("Logout successful — redirected to Login page");
    }
}
