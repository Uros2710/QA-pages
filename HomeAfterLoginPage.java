package pages;

import helpers.BaseHelper;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomeAfterLoginPage extends BaseHelper
{
    public HomeAfterLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void textCheck()
    {
        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

        WebElement welcomeElement = driver.findElement(By.id("nameofuser"));
        String acutalText = welcomeElement.getText();

        Assert.assertEquals("Tekst nije tačan " , "Welcome uros123" , acutalText);

        System.out.println("Prikazan je tačan tekst: " + acutalText);

        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout2")));
        WebElement logutButton = driver.findElement(By.id("logout2"));
        logutButton.click();

    }


}
