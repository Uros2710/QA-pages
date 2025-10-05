package pages;

import helpers.BaseHelper;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutCompletePage extends BaseHelper {
    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void verifyOrderCompleted()
    {


        WebElement text = driver.findElement(By.className("complete-header"));
        String actualText = text.getText();
        Assert.assertEquals("Thank you for your order!", actualText);
        System.out.println("Trazeni tekst je: " + actualText);

        wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header")));

        WebElement clickOnButtonBackHome = driver.findElement(By.id("back-to-products"));
        clickOnButtonBackHome.click();






    }




}
