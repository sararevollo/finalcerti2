package stepDefinitions;

import utilities.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Hooks {
    public static ExtentReports extent;
    public static ExtentTest test;

    @Before
    public void beforeScenario(io.cucumber.java.Scenario scenario) {
        if (extent == null) {
            setupExtentReports();
        }
        test = extent.createTest(scenario.getName());
    }

    @After
    public void afterScenario(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            test.fail("Scenario failed: " + scenario.getName());
        } else {
            test.pass("Scenario passed: " + scenario.getName());
        }

        DriverManager.quitDriver();

        if (extent != null) {
            extent.flush();
        }
    }

    private void setupExtentReports() {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/SparkReport/Spark.html");
        sparkReporter.config().setDocumentTitle("SauceDemo Automation Report");
        sparkReporter.config().setReportName("Test Execution Report");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Version", "Latest");
    }
}