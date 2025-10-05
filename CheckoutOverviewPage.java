package pages;

import helpers.BaseHelper;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutOverviewPage extends BaseHelper
{
    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(className ="summary_subtotal_label") WebElement  priceField;
    @FindBy(className = "summary_tax_label") WebElement taxField;
    @FindBy(className = "summary_total_label") WebElement totalField;
    @FindBy(id = "finish") WebElement buttonFinish;


    public void verifyTotalIsCorrect()
    {

        String priceFieldText = priceField.getText();
        String taxTotalFieldText = taxField.getText();
        String totalFieldText = totalField.getText();

        double price = Double.parseDouble(priceFieldText.substring(priceFieldText.indexOf("$") + 1));
        double tax = Double.parseDouble(taxTotalFieldText.substring(taxTotalFieldText.indexOf("$") + 1));
        double totalFromField = Double.parseDouble(totalFieldText.substring(totalFieldText.indexOf("$") + 1));

        double totalCalculated = price + tax;

        System.out.println("Total sa stranice: " + totalFromField);
        System.out.println("Zbir: " + totalCalculated);

        Assert.assertEquals(totalCalculated, totalFromField, 0.1);

        wdWait.until(ExpectedConditions.elementToBeClickable(buttonFinish)).click();


    }


}
