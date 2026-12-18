package testphase;

import Utilites.datapage;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Loginpage;
import Base.Baseclass;

public class logintest extends Baseclass {

    @Test(dataProvider = "saucedemo", dataProviderClass = datapage.class)
    public void logintest(String username, String password, String expected) {
        driver.get("https://www.saucedemo.com/");

        Loginpage l = new Loginpage(driver);

        System.out.println("Testing: " + username);
        System.out.println("Expected: " + expected);

        l.enteruser(username);
        l.enterpass(password);
        l.login_click();

        if (expected.equalsIgnoreCase("pass")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                    "Expected login to pass for user: " + username);
        } else {
            Assert.assertFalse(driver.getCurrentUrl().contains("inventory.html"),
                    "Expected login to fail for user: " + username);
        }
    }
}