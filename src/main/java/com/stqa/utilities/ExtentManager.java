package com.stqa.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            reporter.config().setDocumentTitle("STQA Automation Report");
            reporter.config().setReportName("SauceDemo Test Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(reporter);

            extent.setSystemInfo("Application", "SauceDemo");
            extent.setSystemInfo("Framework", "Selenium POM");
            extent.setSystemInfo("Language", "Java");
            extent.setSystemInfo("Testing Tool", "TestNG");

        }

        return extent;
    }
}