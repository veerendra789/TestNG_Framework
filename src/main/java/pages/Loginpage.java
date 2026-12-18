package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Loginpage {

    WebDriver driver;
    WebDriverWait wait;

    public Loginpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By login_button = By.id("login-button");
    By username = By.id("user-name");
    By password = By.id("password");

    By inventory = By.id("inventory_container");
    By error = By.cssSelector("[data-test='error']");

    public void enteruser(String Username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(Username);
    }

    public void enterpass(String Password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(Password);
    }

    public void login_click() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(login_button))
                .click();
    }

    public boolean isLoginSuccessful() {

        wait.until(ExpectedConditions.or(
                ExpectedConditions
                        .visibilityOfElementLocated(inventory),
                ExpectedConditions
                        .visibilityOfElementLocated(error)
        ));

        return driver.getCurrentUrl()
                .contains("inventory.html");
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(error))
                .getText();
    }
}