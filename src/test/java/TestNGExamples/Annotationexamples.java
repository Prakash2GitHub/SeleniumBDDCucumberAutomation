package TestNGExamples;

import org.testng.annotations.*;

public class Annotationexamples {

    @Test(groups = {"smoke"})
    public void testcase1() {
        System.out.println("This is test case 1");
    }

    @Test(groups = {"sanity","smoke"})
    public void testcase2() {
        System.out.println("This is test case 2");
    }

    @BeforeMethod
    public void login() {
        System.out.println("This is login");
    }

    @AfterMethod
    public void logout() {
        System.out.println("This is logut");
    }

    @BeforeClass
    public void launchapp() {
        System.out.println("This is launchApp");
    }

    @AfterClass
    public void closeapp() {
        System.out.println("This is closeApp");
    }

    @BeforeTest
    public void connectDB() {
        System.out.println("This is connectDB- before Test");
    }

    @AfterTest
    public void disconnectDB() {
        System.out.println("This is disconnectDB-- after Test");
    }

    @BeforeSuite
    public void startServer() {
        System.out.println("This is startServer-- before Suite");
    }

    @AfterSuite
    public void stopServer() {
        System.out.println("This is stopServer-- after Suite");
    }


}
