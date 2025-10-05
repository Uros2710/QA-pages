package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class B92Page extends BaseHelper
{
    WebDriver driver;
    public B92Page(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(name="search") WebElement searchBox;
    @FindBy(className="btn-text") WebElement buttonClick;


    private void navigate()
    {
        driver.get("https://www.b92.net/najnovije-vesti");
    }
    private void enterText(String text)
    {
        searchBox.sendKeys(text);
    }
    private  void clickButton()
    {
        wdWait.until(ExpectedConditions.elementToBeClickable(buttonClick));
        buttonClick.click();
    }

    public void search(String text)
    {
        navigate();
        enterText(text);
        clickButton();
    }



}
