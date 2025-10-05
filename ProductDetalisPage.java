package pages;

import helpers.BaseHelper;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetalisPage extends BaseHelper {
    public ProductDetalisPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openFirstProductAndAddToCart()
    {
        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_details_name")));

        WebElement correctName = driver.findElement(By.className("inventory_details_name"));
        Assert.assertEquals("Sauce Labs Backpack", correctName.getText());

        WebElement buttonClick = driver.findElement(By.className("inventory_details_price"));
        buttonClick.click();

        WebElement buttonClickOnAddToCart = driver.findElement(By.id("add-to-cart"));
        buttonClickOnAddToCart.click();

        WebElement buttonClickOnShoppingCart = driver.findElement(By.className("shopping_cart_link"));
        buttonClickOnShoppingCart.click();
    }




}
