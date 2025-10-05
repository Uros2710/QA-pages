package pages;

import helpers.BaseHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

import java.util.List;

public class B92NewsPage extends BaseHelper
{
    WebDriver driver;
    public B92NewsPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(className = "news-list") WebElement newsBox;



    public void clickOnFirstArticle()
    {

        wdWait.until(ExpectedConditions.visibilityOf(newsBox));

        List<WebElement> news = newsBox.findElements(By.tagName("article"));
        System.out.println("Broj artikla je " + news.size());

        WebElement clickToButton = news.get(0);
        WebElement newsImg = driver.findElement(By.className("news-item-image"));
        newsImg.click();



    }




}
