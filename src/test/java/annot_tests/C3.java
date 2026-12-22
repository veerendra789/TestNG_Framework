package annot_tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;

public class C3 {
    @BeforeSuite
    void abc(){
        System.out.println("Before Suit");

    }
    @AfterSuite
    void pqr(){
        System.out.println("After Suite");
    }
}
