package pages;

import helpers.BaseHelper;
import org.junit.Assert;
import org.kohsuke.rngom.parse.host.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

public class CartPage extends BaseHelper
{
    public CartPage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void validateProduct()
        {

            wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.className("cart_item")));

            String actualName = driver.findElement(By.className("inventory_item_name")).getText();
            String actualPrice = driver.findElement(By.className("inventory_item_price")).getText();

            Assert.assertEquals("Naziv proizvoda nije tačan!", "Sauce Labs Backpack", actualName);
            Assert.assertEquals("Cena proizvoda nije tačna!", "$29.99", actualPrice);

            WebElement clickOnButtonCheckout = driver.findElement(By.id("checkout"));
            clickOnButtonCheckout.click();


        }

}
