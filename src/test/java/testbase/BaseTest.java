package testbase;

import java.lang.reflect.Method;

import org.json.simple.JSONObject;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import keywords.ApplicationKeywords;
import reports.ExtentManager;
import runner.DataUtil;

public class BaseTest {

    public ApplicationKeywords app;
    public ExtentReports extentReport;
    public ExtentTest extentTest;

    @BeforeTest
    public void beforeTest(ITestContext context) throws Exception {
        extentReport = ExtentManager.getReports();
        context.setAttribute("extentReport", extentReport);

        String testdatajsonfilePath = context.getCurrentXmlTest().getParameter("testdatajsonfile");
        if (testdatajsonfilePath != null && !testdatajsonfilePath.isEmpty()) {
            context.setAttribute("dataDriven", "true");
            String dataFlag = context.getCurrentXmlTest().getParameter("dataflag");
            int iteration = Integer.parseInt(context.getCurrentXmlTest().getParameter("dataSetID"));
            JSONObject data = new DataUtil().getTestData(testdatajsonfilePath, dataFlag, iteration);
            if (data == null) {
                throw new RuntimeException("Test data not found for flag: " + dataFlag);
            }
            context.setAttribute("testData", data);

            extentTest = extentReport.createTest(context.getCurrentXmlTest().getName());
            extentTest.log(Status.INFO, "Starting Test : " + context.getCurrentXmlTest().getName());
            extentTest.log(Status.INFO, "Data ::" + data.toString());
            context.setAttribute("extentTest", extentTest);

            String runMode = (String) data.get("runmode");
            if (runMode == null || !runMode.equalsIgnoreCase("Yes")) {
                extentTest.log(Status.SKIP, "RunMode in the Test Data is not True");
                throw new SkipException("RunMode in the Test Data is not True");
            }

            app = new ApplicationKeywords();
            context.setAttribute("app", app);
            app.setReport(extentTest);
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(Method method, ITestContext context) {
        extentReport = (ExtentReports) context.getAttribute("extentReport");
        if (extentReport == null) {
            extentReport = ExtentManager.getReports();
            context.setAttribute("extentReport", extentReport);
        }

        String dataDriven = (String) context.getAttribute("dataDriven");
        if ("true".equals(dataDriven)) {
            app = (ApplicationKeywords) context.getAttribute("app");
            extentTest = (ExtentTest) context.getAttribute("extentTest");
            String criticalFailure = (String) context.getAttribute("isCriticalFailure");
            if ("true".equals(criticalFailure)) {
                if (app != null) app.logSkip("Critical Failure in Previous Test Method");
                throw new SkipException("Critical Failure in Previous Test Method");
            }
            if (app != null && extentTest != null) {
                app.setReport(extentTest);
            }
        } else {
            extentTest = extentReport.createTest(method.getName());
            context.setAttribute("extentTest", extentTest);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestContext context) {
        String dataDriven = (String) context.getAttribute("dataDriven");
        if ("true".equals(dataDriven)) {
            ApplicationKeywords currentApp = (ApplicationKeywords) context.getAttribute("app");
            if (currentApp != null) {
                currentApp.reportAll();
            }
        }
    }

    @AfterTest
    public void afterTest(ITestContext context) {
        app = (ApplicationKeywords) context.getAttribute("app");
        if (app != null) {
            app.quitDriver();
            ApplicationKeywords.clear();
        }
        extentReport = (ExtentReports) context.getAttribute("extentReport");
        if (extentReport != null) {
            extentReport.flush();
        }
    }
}