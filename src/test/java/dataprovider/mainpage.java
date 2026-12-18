package dataprovider;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class mainpage {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        driver.get("https://maya.adityauniversity.in/");
    }

    @Test(dataProvider = "Exceldata",
            dataProviderClass = filereading.class)
    public void testlogin(String username,
                          String password,
                          String expected) {

        System.out.println("Testing: " + username
                + " Expected: " + expected);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Login']")
        )).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,200);");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("roll_no")
        )).sendKeys(username);

        driver.findElement(By.name("password"))
                .sendKeys(password);

        String loginUrl = driver.getCurrentUrl();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Sign in']")
        )).click();
        

        boolean loginSuccess;

        try {

            wait.until(ExpectedConditions.and(
                    ExpectedConditions.not(
                            ExpectedConditions.urlToBe(loginUrl)),
                    ExpectedConditions.invisibilityOfElementLocated(
                            By.name("roll_no"))
            ));

            loginSuccess = true;

        } catch (org.openqa.selenium.TimeoutException e) {

            loginSuccess = false;
        }

        System.out.println("Current URL: "
                + driver.getCurrentUrl());

        System.out.println("Possible login success: "
                + loginSuccess);

        if (expected.trim().equalsIgnoreCase("pass")) {

            Assert.assertTrue(loginSuccess,
                    "Valid login failed for: " + username);

        } else if (expected.trim().equalsIgnoreCase("fail")) {

            Assert.assertFalse(loginSuccess,
                    "Invalid login was accepted for: " + username);

        } else {

            Assert.fail("Invalid expected value: " + expected);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearup() {

        if (driver != null) {
            driver.quit();
        }
    }
}