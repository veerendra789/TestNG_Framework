package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class checkoutpage {
    WebDriver driver;
    public checkoutpage(WebDriver driver){
        this.driver=driver;
    }
    By first=By.id("first-name");
    By last=By.id("last-name");
    By zipp=By.id("postal-code");
    public void enter_det(String First,String Last,String Zipcode) throws InterruptedException{
        driver.findElement(first).sendKeys(First);
        driver.findElement(last).sendKeys(Last);
        driver.findElement(zipp).sendKeys(Zipcode);
        Thread.sleep(3000);
    }
    By cont=By.id("continue");
    public void clickcont() throws InterruptedException{
        driver.findElement(cont).click();
        Thread.sleep(3000);
    }
}
