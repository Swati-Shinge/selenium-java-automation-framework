package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import testutils.ExcelUtils;

@Listeners(testutils.TestListener.class)
public class LoginTest extends BaseTest {

    @DataProvider(name="loginData")
    public Object[][] getData() {

        return ExcelUtils.getTestData("LoginData");
    }

    @Test(dataProvider="loginData",retryAnalyzer = testutils.RetryAnalyzer.class)
    public void loginTest(String username, String password) {

        LoginPage login = new LoginPage(driver);

        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();
    }
}
/*
Maven project structure
Selenium WebDriver
TestNG execution
Page Object Model
PageFactory
ThreadLocal WebDriver
DriverFactory
ConfigReader
WaitUtils
Excel Data Driven Testing
Screenshot on failure
Extent Reports
Parallel execution
Log4j logging
Retry Analyzer

*/
