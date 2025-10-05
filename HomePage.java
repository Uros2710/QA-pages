package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BaseHelper
{
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="login2") WebElement clickOnLogin;

    private void navigateToLoginPage()
    {
        driver.get("https://www.demoblaze.com/");
    }
    private void buttonClick()
    {
        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login2")));
        WebElement button = driver.findElement(By.id("login2"));
        button.click();
    }

    public void openLoginModal()
    {
        navigateToLoginPage();
        buttonClick();
    }




}
