package TestNGExamples;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionExamples {

    @Test(groups = {"sanity"})
    public void test5() {
        SoftAssert softAssert = new SoftAssert();

        String actual = "admin";
        String expected = "admin11";
        softAssert.assertEquals(actual, expected);//soft assert
       // Assert.assertEquals(actual, expected);//hard assert

        String actual1 = "admin11";
        String expected1 = "admin22";
        //Assert.assertEquals(actual1, expected1);
        softAssert.assertEquals(actual1, expected1);//soft assert
        softAssert.assertAll();
    }
}
