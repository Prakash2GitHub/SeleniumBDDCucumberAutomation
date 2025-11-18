package TestNGExamples;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DepandancyExamples {


    @Test
    public void login() {
        System.out.println("This is login test");
        Assert.assertEquals(true,false);
    }

    @Test(dependsOnMethods = {"createlead"})
    public void logout() {
        System.out.println("This is logout test");
    }

    @Test(dependsOnMethods = {"login"})
    public void createlead() {
        System.out.println("This is createlead test");
    }


}
