package annot_tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class c1 {
    @Test
    void login(){
        System.out.println("login method");
    }
    @BeforeTest
    void before(){
        System.out.println("Before Test");
    }
}
