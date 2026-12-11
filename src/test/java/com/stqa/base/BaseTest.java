package com.stqa.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.stqa.utilities.ExtentManager;
import com.stqa.utilities.ScreenshotUtil;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.ITestResult;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected WebDriver driver;

    protected static ExtentReports extent =
            ExtentManager.getInstance();

    protected ExtentTest test;

    protected Logger logger =
            LogManager.getLogger(getClass());

    @BeforeMethod
    public void setUp(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());

        logger.info("Starting test execution");

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");

        // Disable Chrome password manager popups
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        logger.info("SauceDemo website opened successfully");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        try {

            if (driver != null) {

                String screenshotPath =
                        ScreenshotUtil.captureScreenshot(
                                driver,
                                result.getMethod().getMethodName()
                        );

                test.addScreenCaptureFromPath(screenshotPath);

                if (result.getStatus() == ITestResult.SUCCESS) {

                    test.pass("Test Passed");

                    logger.info("Test passed successfully");

                } else if (result.getStatus() == ITestResult.FAILURE) {

                    test.fail(result.getThrowable());

                    logger.error("Test failed", result.getThrowable());

                } else {

                    test.skip("Test skipped");

                    logger.warn("Test skipped");
                }
            }

        } catch (Exception e) {

            logger.error("Error during test teardown", e);

        } finally {

            if (driver != null) {

                driver.quit();

                logger.info("Browser closed");
            }
        }
    }

    @AfterSuite
    public void generateReport() {

        extent.flush();

        logger.info("Extent report generated");
    }
}