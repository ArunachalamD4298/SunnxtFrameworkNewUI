package Utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyser implements IRetryAnalyzer {
	// A counter to keep track of how many times we have retried.
    private int retryCount = 0;

    // The maximum number of times you want to retry a failed test.
    // A value of 1 means the test will run a total of 3 times (1 initial + 2 retry).
    private static final int maxRetryCount = 2;

    /**
     * This method is called by TestNG automatically when a test fails.
     *
     * @param result The result of the test that just failed.
     * @return true if the test should be retried, false otherwise.
     */
    @Override
    public boolean retry(ITestResult result) {
        // Check if the current retry count is less than the max limit we set.
        if (retryCount < maxRetryCount) {
            // If it is, we print a message to the console for clarity.
            System.out.println("Retrying test: " + result.getMethod().getMethodName() +
                               " for the " + (retryCount + 1) + " time.");

            // Increment the retry counter for the next potential failure.
            retryCount++;

            // Return true to tell TestNG: "Yes, run this test again."
            return true;
        }

        // If we have reached the max retry count, we return false.
        // This tells TestNG: "Stop trying. Mark this test as FAILED."
        return false;
    }

}
