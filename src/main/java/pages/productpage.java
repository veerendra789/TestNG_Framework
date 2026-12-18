package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class productpage {
    WebDriver driver;
    public productpage(WebDriver driver){
        this.driver=driver;
    }
    By prod1=By.id("add-to-cart-sauce-labs-backpack");
    By prod2=By.id("add-to-cart-sauce-labs-bike-light");
    public void prod1click() throws InterruptedException{
        driver.findElement(prod1).click();
        Thread.sleep(3000);
    }
    public void prod2click() throws InterruptedException{
        driver.findElement(prod2).click();
        Thread.sleep(3000);
    }

}
