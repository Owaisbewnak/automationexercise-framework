package reports;

import java.io.File;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    public static ExtentReports reports;
    public static String screenShotPath;

    public static ExtentReports getReports() {
        if (reports == null) {
            reports = new ExtentReports();

            Date date = new Date();
            String reportFolderName = date.toString().replaceAll(":", "_").replaceAll(" ", "-");
            String reportPath = System.getProperty("user.dir") + "/reports/" + reportFolderName;
            screenShotPath = reportPath + "/screenshots";

            new File(screenShotPath).mkdirs();

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath + "/index.html");
            reporter.config().setTheme(Theme.STANDARD);
            reporter.config().setReportName("Automation Exercise Test Report");
            reporter.config().setDocumentTitle("Automation Exercise Suite");
            reporter.config().setEncoding("utf-8");

            reports.attachReporter(reporter);

            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                try { reports.flush(); } catch (Exception ignored) {}
            }));
        }
        return reports;
    }
}