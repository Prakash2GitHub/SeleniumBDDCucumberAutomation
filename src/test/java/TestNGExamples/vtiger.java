package TestNGExamples;
import java.time.Duration;
import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
        import static org.testng.Assert.*;
        import org.openqa.selenium.*;
        import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.io.File;


public class vtiger {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    private JavascriptExecutor js;

    @Parameters("browser")
    @BeforeClass(alwaysRun = true)
    public void setUp(String browser) throws Exception {
        if(browser.equalsIgnoreCase("firfox"))
        {
            driver = new FirefoxDriver();
        }
        else if(browser.equalsIgnoreCase("edge"))
        {
            driver = new EdgeDriver();
        }
        else
        {
            driver = new ChromeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        js = (JavascriptExecutor) driver;
    }



    @Test
    public void testLeadE2E() throws Exception {
        driver.get("http://localhost:100/");
        try {
            assertEquals(driver.getTitle(), "vtiger CRM - Commercial Open Source CRM");
        } catch (Error e) {
            verificationErrors.append(e.toString());
        }
        isElementPresent(By.xpath("//td[2]/img"));
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)=':: Sales Force Automation'])[1]/preceding::h4[1]")).click();
        try {
            assertEquals(driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)=':: Sales Force Automation'])[1]/preceding::font[1]")).getText(), "Key Modules");
        } catch (Error e) {
            verificationErrors.append(e.toString());
        }
        isElementPresent(By.linkText("vtiger Customer Portal"));
        driver.findElement(By.name("user_name")).click();
        driver.findElement(By.name("user_name")).clear();
        driver.findElement(By.name("user_name")).sendKeys("sdgsdgsg");
        driver.findElement(By.name("user_password")).click();
        driver.findElement(By.name("user_password")).clear();
        driver.findElement(By.name("user_password")).sendKeys("sgaga");
        driver.findElement(By.name("Login")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='vtiger Thunderbird Extension'])[1]/following::td[2]")).click();
        isElementPresent(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='vtiger Thunderbird Extension'])[1]/following::td[2]"));
        driver.findElement(By.xpath("//td[2]/table/tbody/tr")).click();
        driver.findElement(By.name("user_name")).clear();
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).clear();
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();
        try {
            assertEquals(driver.findElement(By.linkText("Logout")).getText(), "Logout");
        } catch (Error e) {
            verificationErrors.append(e.toString());
        }
        isElementPresent(By.xpath("//img[@alt='vigercrm']"));
        driver.findElement(By.linkText("New Lead")).click();
        driver.findElement(By.name("button")).click();
        assertEquals(closeAlertAndGetItsText(), "Last Name cannot be empty");
        driver.findElement(By.name("lastname")).clear();
        driver.findElement(By.name("lastname")).sendKeys("Modi");
        driver.findElement(By.name("button")).click();
        assertEquals(closeAlertAndGetItsText(), "Company cannot be empty");
        driver.findElement(By.name("company")).click();
        driver.findElement(By.name("company")).clear();
        driver.findElement(By.name("company")).sendKeys("BJP");
        driver.findElement(By.name("button")).click();
        driver.findElement(By.name("Edit")).click();
        driver.findElement(By.name("lastname")).click();
        driver.findElement(By.name("lastname")).clear();
        driver.findElement(By.name("lastname")).sendKeys("Modi1");
        driver.findElement(By.name("company")).click();
        driver.findElement(By.name("company")).click();
        driver.findElement(By.name("company")).clear();
        driver.findElement(By.name("company")).sendKeys("BJP1");
        driver.findElement(By.name("button")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Last Name:'])[1]/following::td[1]")).click();
        try {
            assertEquals(driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Last Name:'])[1]/following::td[1]")).getText(), "Modi1");
        } catch (Error e) {
            verificationErrors.append(e.toString());
        }
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Company:'])[1]/following::td[1]")).click();
        try {
            assertEquals(driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Company:'])[1]/following::td[1]")).getText(), "BJP1");
        } catch (Error e) {
            verificationErrors.append(e.toString());
        }
        driver.findElement(By.linkText("Leads")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).clear();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).sendKeys("Modi1");
        driver.findElement(By.xpath("//td[6]/input")).click();
        driver.findElement(By.xpath("//td[6]/input")).clear();
        driver.findElement(By.xpath("//td[6]/input")).sendKeys("BJP1");
        driver.findElement(By.xpath("//td[7]/input[7]")).click();
        driver.findElement(By.name("selected_id")).click();
        driver.findElement(By.xpath("//input[@value='Delete']")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).clear();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).sendKeys("Modi1");
        driver.findElement(By.xpath("//td[6]/input")).click();
        driver.findElement(By.xpath("//td[6]/input")).clear();
        driver.findElement(By.xpath("//td[6]/input")).sendKeys("BJP1");
        driver.findElement(By.xpath("//td[7]/input[7]")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Create View'])[1]/following::td[2]")).click();
        try {
            assertEquals(driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Create View'])[1]/following::td[2]")).getText(), "Showing 0 - 0 of 0");
        } catch (Error e) {
            verificationErrors.append(e.toString());
        }
        driver.findElement(By.linkText("Logout")).click();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws Exception {
        driver.quit();
        String verificationErrorString = verificationErrors.toString();
        if (!"".equals(verificationErrorString)) {
            fail(verificationErrorString);
        }
    }

    private boolean isElementPresent(By by) {
        try {
            driver.findElement(by);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    private String closeAlertAndGetItsText() {
        try {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            if (acceptNextAlert) {
                alert.accept();
            } else {
                alert.dismiss();
            }
            return alertText;
        } finally {
            acceptNextAlert = true;
        }
    }
}

