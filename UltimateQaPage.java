package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UltimateQaPage extends BaseHelper {
    WebDriver driver;

    public UltimateQaPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="et_pb_contact_name_0") WebElement enterName;
    @FindBy(id="et_pb_contact_message_0") WebElement enterMessage;
    @FindBy(name="et_builder_submit_button") WebElement clickOnButtonSubmit;

    private void navigateToHomePage()
    {
        driver.get("https://ultimateqa.com/filling-out-forms/");
    }

    private void enterYourName(String textName)
    {
        enterName.sendKeys(textName);
    }
    private void enterAnyMessage(String text)
    {
        enterMessage.sendKeys(text);
    }
    private void pressedButtonSubmit()
    {
        wdWait.until(ExpectedConditions.visibilityOf(clickOnButtonSubmit));
        clickOnButtonSubmit.click();
    }
    public void search(String textName,String text)
    {
        navigateToHomePage();
        enterYourName(textName);
        enterAnyMessage(text);
        pressedButtonSubmit();
    }
















}
