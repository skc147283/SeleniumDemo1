// src/test/java/hooks/Hooks.java
package hooks;

import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.AllureLogger;
import utils.AllureScreenshot;

import java.lang.reflect.Method;
import java.util.Base64;

public class Hooks {
    // Reflection-backed ExtentReports/ExtentTest objects to avoid hard dependency
    private static final boolean extentAvailable;
    private static final Object extent; // com.aventstack.extentreports.ExtentReports
    private static final ThreadLocal<Object> tlTest = new ThreadLocal<>(); // com.aventstack.extentreports.ExtentTest

    static {
        Object tmpExtent = null;
        boolean tmpAvailable = false;
        try {
            Class<?> managerClass = Class.forName("utils.ExtentManager");
            Method getMethod = managerClass.getMethod("getExtentReports");
            tmpExtent = getMethod.invoke(null);
            tmpAvailable = tmpExtent != null;
        } catch (Throwable t) {
            tmpExtent = null;
            tmpAvailable = false;
        }
        extent = tmpExtent;
        extentAvailable = tmpAvailable;
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        AllureLogger.info("🧪 Starting Scenario: " + scenario.getName());
        Allure.feature(scenario.getSourceTagNames().toString());

        // create the driver first
        DriverManager.createDriver();
        AllureLogger.info("✅ WebDriver initialized");

        if (extentAvailable) {
            try {
                Method createTest = extent.getClass().getMethod("createTest", String.class);
                Object test = createTest.invoke(extent, scenario.getName());
                tlTest.set(test);
            } catch (Throwable t) {
                // ignore extent failures
                tlTest.remove();
            }
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            AllureLogger.error("❌ Scenario Failed: " + scenario.getName());
            // Take screenshot on failure
            AllureScreenshot.takeFailureScreenshot(DriverManager.getDriver());
        } else {
            AllureLogger.success("✅ Scenario Passed: " + scenario.getName());
        }

        if (extentAvailable) {
            Object test = tlTest.get();
            try {
                if (test != null) {
                    if (scenario.isFailed()) {
                        byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
                        String base64 = Base64.getEncoder().encodeToString(screenshot);
                        try {
                            Method failMethod = test.getClass().getMethod("fail", String.class);
                            failMethod.invoke(test, "Failed");
                        } catch (NoSuchMethodException e) {
                            // some versions use log/other APIs; ignore
                        }
                        try {
                            Method addScreen = test.getClass().getMethod("addScreenCaptureFromBase64String", String.class);
                            addScreen.invoke(test, base64);
                        } catch (NoSuchMethodException e) {
                            // ignore if method not present
                        }
                    } else {
                        try {
                            Method passMethod = test.getClass().getMethod("pass", String.class);
                            passMethod.invoke(test, "Passed");
                        } catch (NoSuchMethodException e) {
                            // ignore
                        }
                    }
                }
                // flush extent
                Method flush = extent.getClass().getMethod("flush");
                flush.invoke(extent);
            } catch (Throwable t) {
                // ignore
            } finally {
                tlTest.remove();
            }
        } else {
            // no extent available: just quit driver
            try {
                // still attempt to take screenshot on failure for debugging
                if (scenario.isFailed()) {
                    byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
                    // could write to file or log - skip here
                }
            } catch (Throwable ignored) {
            }
            tlTest.remove();
        }

        DriverManager.quitDriver();
    }

    public static Object getTest() {
        return tlTest.get();
    }
}