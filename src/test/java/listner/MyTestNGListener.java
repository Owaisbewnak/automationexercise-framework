package listner;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;

public class MyTestNGListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = (ExtentTest) result.getTestContext().getAttribute("extentTest");
        if (test != null) {
            test.fail(result.getThrowable() == null ? "Test Failed" : result.getThrowable().getMessage());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = (ExtentTest) result.getTestContext().getAttribute("extentTest");
        if (test != null) {
            test.pass("Test Success : " + result.getName());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = (ExtentTest) result.getTestContext().getAttribute("extentTest");
        if (test != null) {
            test.skip(result.getName() + " : Test Skipped");
        }
    }
}