package testphase;
import Base.Baseclass;
import org.testng.annotations.Test;
import pages.productpage;
public class producttest extends Baseclass {
    @Test
    public void product() throws InterruptedException{
        productpage p=new productpage(driver);
        p.prod1click();
        p.prod2click();
    }
}
