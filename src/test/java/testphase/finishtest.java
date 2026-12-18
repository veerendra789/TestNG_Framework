package testphase;
import Base.Baseclass;
import org.testng.annotations.Test;
import pages.finishpage;
public class finishtest extends Baseclass {
    @Test
    public void finish() throws InterruptedException{

    finishpage fin = new finishpage(driver);
    fin.finclick();
    Thread.sleep(3000);
    fin.home();
    Thread.sleep(5000);

    }
}
