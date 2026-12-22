package TestNg_Practice;

import org.testng.annotations.*;

public class Annotationsdeo {
    @BeforeClass
    void login(){
        System.out.println("login");
    }
    @Test(priority = 2)
    void search(){
        System.out.println("Search");
    }
    @Test(priority = 1)
    void advancesearch(){
        System.out.println("Adv Search");
    }
    @AfterClass
    void logout(){
        System.out.println("Logout");
    }
}
