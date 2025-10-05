package pages;

import helpers.BaseHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ApplitoolsPage extends BaseHelper
{
    WebDriver driver;
    public ApplitoolsPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(id="username") WebElement username;
    @FindBy(id="password") WebElement password;
    @FindBy(id="log-in") WebElement clickOnButtonSignIn;

    private void  navigateHomePage()
    {
        driver.get("https://demo.applitools.com/");

    }

    private void enterUsername(String txt)
    {
        username.sendKeys(txt);
    }

    private void enterPassword(String term)
    {
        password.sendKeys(term);

    }

    private void buttonClick()
    {
        wdWait.until(ExpectedConditions.visibilityOf(clickOnButtonSignIn));
        clickOnButtonSignIn.click();
    }
    public void search(String txt,String term)
    {
        navigateHomePage();
        enterUsername(txt);
        enterPassword(term);
        buttonClick();
    }











}
