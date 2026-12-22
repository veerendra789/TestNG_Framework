package TestNg_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import java.time.Duration;

import static Base.Baseclass.driver;

public class Orangedemotest {
    WebDriver driver;
    @Test(priority = 1)
    void openpage(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }
    @Test(priority = 2)
    void Checklogo() throws InterruptedException {
        Thread.sleep(5000);
        boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        System.out.println("The logo was displayed..."+status);
    }
    @Test(priority = 3)
    void login(){
        driver.findElement(By.name("username")).sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }

    @Test(priority = 4)
    void logout(){
        driver.quit();
    }
}
