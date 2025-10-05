package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BaseHelper {
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "loginusername") WebElement enterUsername;
    @FindBy(id = "loginpassword") WebElement enterPassword;
    @FindBy(className="btn") WebElement buttonOnLogin;

    private void yourUsername(String username)
    {
        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        enterUsername.sendKeys(username);

    }

    private void yourPassword(String password)
    {
        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        enterPassword.sendKeys(password);

    }

    private void click()
    {
        WebElement loginButton = wdWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Log in']")));
        loginButton.click();
    }

    public void search(String username, String password)
    {
        yourUsername(username);
        yourPassword(password);
        click();
    }






}
