package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import testutils.WaitUtils;

public class LoginPage {



    WebDriver driver;
    Logger log = LogManager.getLogger(LoginPage.class);

    @FindBy(id="input-email")
    WebElement username;

    @FindBy(id="input-password")
    WebElement password;

    @FindBy(xpath="//input[@type='submit']")
    WebElement login;

    @FindBy(xpath="//h2[normalize-space()='My Account']")
    WebElement title;

    public LoginPage(WebDriver driver)
    {
        this.driver= driver;
        PageFactory.initElements(driver,this);
    }


    public void enterUsername(String user)
    {

        WaitUtils.waitForElementVisible(driver,username);
        log.info("Entering username");
        username.sendKeys(user);
    }

    public void enterPassword(String pswd)
    {
      WaitUtils.waitForElementVisible(driver,password);
        log.info("Entering password");
      password.sendKeys(pswd);
    }

    public void clickLogin()
    {
        login.click();
    }

    public String getPageTitle()
    {
        log.info("get the title in text format");
        return title.getText();
    }

}
