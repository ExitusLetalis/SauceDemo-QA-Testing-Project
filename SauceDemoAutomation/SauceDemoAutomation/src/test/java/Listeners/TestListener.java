package Listeners;

import Utilities.ScreenshotUtil;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        System.out.println("TEST FAILED: " + testName);
        System.out.println("REASON: " + result.getThrowable());

        ScreenshotUtil.takeScreenshot(testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println(
                "TEST PASSED: " + result.getMethod().getMethodName()
        );
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
                "TEST SKIPPED: " + result.getMethod().getMethodName()
        );
    }
}
