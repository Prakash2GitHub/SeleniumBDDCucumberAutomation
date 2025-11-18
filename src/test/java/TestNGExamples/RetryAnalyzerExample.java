package TestNGExamples;




import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerExample implements IRetryAnalyzer {

    private int retryCount = 0;         // counter for retries
    private static final int maxRetryCount = 2;  // max number of retries

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            System.out.println("Retrying test " + result.getName() +
                    " again (" + (retryCount + 1) + " of " + maxRetryCount + ")");
            retryCount++;
            return true;  // tell TestNG to rerun the test
        }
        return false; // no more retries
    }
}

