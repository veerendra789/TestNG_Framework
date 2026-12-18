package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class cartpage {
    WebDriver driver;
    public cartpage(WebDriver driver){
        this.driver=driver;
    }
    By cart=By.className("shopping_cart_link");
    public void click_cart() throws InterruptedException{
        driver.findElement(cart).click();
        Thread.sleep(3000);
    }
    By checkout=By.id("checkout");
    public void checkclick() throws InterruptedException{
        driver.findElement(checkout).click();
        Thread.sleep(3000);
    }
}
