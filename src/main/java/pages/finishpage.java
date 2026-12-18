package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class finishpage {
    WebDriver driver;
    public finishpage(WebDriver driver){
        this.driver=driver;
    }
    By fin=By.id("finish");
    public void finclick() throws InterruptedException{
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,200);");
        Thread.sleep(3000);
        driver.findElement(fin).click();
    }
    By home=By.name("back-to-products");
    public void home() throws InterruptedException{
        driver.findElement(home).click();
        Thread.sleep(5000);
    }
}
