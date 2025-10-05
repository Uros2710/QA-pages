package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HeroKupAppPage extends BaseHelper
{
    WebDriver driver;
    public HeroKupAppPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="username") WebElement username;
    @FindBy(id="password") WebElement password;
    @FindBy(className="radius") WebElement button;

    private void navigateLoginPage()
    {
        driver.get("https://the-internet.herokuapp.com/login");
    }
    private void enterUsername(String text)
    {
        username.sendKeys(text);
    }
    private void enterPassword(String term)
    {
        password.sendKeys(term);
    }
    private void clickOnButtonLogin()
    {
        button.click();
    }
    public void search(String text,String term)
    {
        navigateLoginPage();
        enterUsername(text);
        enterPassword(term);
        clickOnButtonLogin();

    }












}
