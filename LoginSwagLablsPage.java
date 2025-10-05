package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginSwagLablsPage extends BaseHelper {
    WebDriver driver;

    public LoginSwagLablsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name") WebElement enterUsername;
    @FindBy(id = "password") WebElement enterPassword;
    @FindBy(id = "login-button") WebElement buttonClick;

    private void navigateToLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    private void yourUsername(String username) {
        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        enterUsername.sendKeys(username);
    }

    private void yourPassword(String password) {
        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        enterPassword.sendKeys(password);
    }

    private void click()
    {
        wdWait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
        buttonClick.click();

    }

    public void search(String username,String password)
    {
        navigateToLoginPage();
        yourUsername(username);
        yourPassword(password);
        click();
    }






}

