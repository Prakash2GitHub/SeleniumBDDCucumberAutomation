package TestNGExamples;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExamples {

    @Test(dataProvider = "getData",groups = {"sanity"})
    public void test3(String uid, String pwd) {
        System.out.println("uid: " + uid + " pwd: " + pwd);
    }

    @DataProvider
    public Object[][] getData() {
        Object[][] data = new Object[3][2];
        data[0][0] = "admin";
        data[0][1] = "manager";

        data[1][0] = "trainee";
        data[1][1] = "trainee_pwd";

        data[2][0] = "guest";
        data[2][1] = "guest_pwd";

        return data;
    }
}
