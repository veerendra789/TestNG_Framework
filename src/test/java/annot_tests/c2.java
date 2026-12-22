package annot_tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class c2 {
    @Test
    void logout(){
        System.out.println("logout from application");
    }
    @AfterTest
    void After(){
        System.out.println("After method");
    }
}
