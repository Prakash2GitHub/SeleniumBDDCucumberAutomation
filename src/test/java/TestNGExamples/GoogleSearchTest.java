package TestNGExamples;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(MyTestListener.class)
public class GoogleSearchTest {

   // @Test
    public void verifyGoogleTitle() {
        System.out.println("Executing test case...");
        // Add your test steps here
    }

    @Test(retryAnalyzer = TestNGExamples.RetryAnalyzerExample.class)
    public void failTestExample() {
        System.out.println("This test will fail intentionally");
        assert false : "Intentional Failure";
    }
}
