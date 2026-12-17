package stepdefinitions;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import keywords.ApplicationKeywords;
import reports.ExtentManager;

public class Hooks {

    private final ApplicationKeywords app;

    public Hooks(ApplicationKeywords app) {
        this.app = app;
    }

    @Before
    public void setUp(Scenario scenario) {
        ExtentTest test = ExtentManager.getReports().createTest(scenario.getName());
        app.setReport(test);
        app.logInfo("Starting scenario: " + scenario.getName());
        app.openBrowser("browser_name");
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            app.logError("Scenario failed: " + scenario.getName());
            app.takeScreenShot();
        } else {
            app.logInfo("Scenario passed: " + scenario.getName());
        }
        app.quitDriver();
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        ApplicationKeywords.clear();
    }
}