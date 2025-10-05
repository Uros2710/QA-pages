package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v135.audits.model.SRIMessageSignatureError;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BaseHelper {
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="first-name") WebElement enterFirstName;
    @FindBy(id="last-name") WebElement enterLastName;
    @FindBy(id="postal-code") WebElement enterPostalCode;
    @FindBy(id="continue") WebElement buttonOnClickContinue;



    private void firstName(String firstName)
    {
        wdWait.until(ExpectedConditions.visibilityOf(enterFirstName));
        enterFirstName.sendKeys(firstName);
    }

    private void lastName(String lastName)
    {
        wdWait.until(ExpectedConditions.visibilityOf(enterLastName));
        enterLastName.sendKeys(lastName);
    }

    private void postalCode(String number)
    {
        wdWait.until(ExpectedConditions.visibilityOf(enterPostalCode));
        enterPostalCode.sendKeys(number);
    }
    private void click()
    {
        wdWait.until(ExpectedConditions.visibilityOf(buttonOnClickContinue));
        buttonOnClickContinue.click();
    }


    public void enterDate(String firstName,String lastName,String number)
    {
        firstName(firstName);
        lastName(lastName);
        postalCode(number);
        click();
    }






}
