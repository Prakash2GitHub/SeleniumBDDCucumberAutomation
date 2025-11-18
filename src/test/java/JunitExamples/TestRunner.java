package JunitExamples;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({JunitTestCases.class, test2.class})
public class TestRunner {
}
