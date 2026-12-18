package testphase;
import Base.Baseclass;
import org.testng.annotations.Test;
import pages.cartpage;
public class carttest extends Baseclass {
    @Test
    public void cart() throws InterruptedException{
        cartpage ca=new cartpage(driver);
        ca.click_cart();
        ca.checkclick();
    }
}
