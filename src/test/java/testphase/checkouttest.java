package testphase;
import Base.Baseclass;
import org.testng.annotations.Test;
import pages.checkoutpage;
public class checkouttest extends Baseclass {
    @Test
    public void checkout() throws InterruptedException{
        checkoutpage ch=new checkoutpage(driver);
        ch.enter_det("veerendra","nellipudi","533444");
        Thread.sleep(3000);
        ch.clickcont();
    }
}
