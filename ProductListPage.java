package pages;

import helpers.BaseHelper;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductListPage extends BaseHelper
{
    public ProductListPage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String productName;
    public String productPrice;

    public void firstArticle()
    {

        wdWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("inventory_item")));

        List<WebElement> list = driver.findElements(By.className("inventory_item"));
        System.out.println("Broj artikla je: " + list.size());

        WebElement firstProduct = list.get(0);
        productName = firstProduct.findElement(By.className("inventory_item_name")).getText();
        productPrice = firstProduct.findElement(By.className("inventory_item_price")).getText();
        System.out.println("Naziv proizvoda: " + productName);
        System.out.println("Cena proizvoda: " + productPrice);
        WebElement firstProductImage = firstProduct.findElement(By.className("inventory_item_name"));
        firstProductImage.click();






    }



}
