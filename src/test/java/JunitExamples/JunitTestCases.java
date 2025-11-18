package JunitExamples;

import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitTestCases {

   @Test
    public void test1() {
        System.out.println("This is test 1");
    }
    @Test
    public void test2() {
        System.out.println("This is test 2");
    }

    @Test
    public void test3() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        String exp = "Google";
        Assert.assertEquals(exp, title);
        driver.quit();
    }

    @Test
    public void test5() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://localhost:100");
        driver.findElement(By.name("user_name")).sendKeys("admin12");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();


        Assert.assertEquals(true, driver.findElement(By.xpath("//*[contains(text(),'You must specify a valid username and password')]")).isDisplayed());
        driver.quit();
    }

    @Before
    public void login() {
        System.out.println("This is login");
    }

    @After
    public void logout() {
        System.out.println("This is logout");
    }

    @BeforeClass
    public static void launchapp() {
        System.out.println("This is launchApp");
    }

    @AfterClass
    public static void closeapp() {
        System.out.println("This is closeApp");
    }





}
