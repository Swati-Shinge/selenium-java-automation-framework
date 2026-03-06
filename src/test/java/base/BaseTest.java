package base;

import driver.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import testutils.ConfigReader;
import testutils.ScreenshotUtil;

public class BaseTest {

    protected WebDriver driver;
    Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup() throws InterruptedException {
        log.info("Starting browser");
      DriverFactory.initDriver();
      DriverFactory.getDriver().get(ConfigReader.getProperty("url"));
      log.info("Navigated to application url");
    }

    @AfterMethod
    public void tearDown(ITestResult result)
    {
        /*if(ITestResult.FAILURE==result.getStatus())
        {
            ScreenshotUtil.captureScreenshot(driver, result.getName());
        }*/

        log.info("closing browser");
        DriverFactory.quitDriver();
    }
}