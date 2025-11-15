package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {
    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static void createDriver() {
        if (tlDriver.get() == null) {
            ChromeOptions options = new ChromeOptions();

            // Enable incognito/private mode for all test runs
            options.addArguments("--incognito");

            // Check if headless mode is enabled via system property or environment variable
            // Default to false (visible mode)
            boolean headless = Boolean.parseBoolean(
                    System.getProperty("selenium.headless",
                            System.getenv().getOrDefault("SELENIUM_HEADLESS", "false"))
            );

            if (headless) {
                // Headless mode (for CI/automated runs)
                options.addArguments("--headless=new");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--disable-gpu");
                options.addArguments("--window-size=1920,1080");
            } else {
                // Visible mode (for local debugging) - default
                options.addArguments("--start-maximized");
            }

            // Selenium 4.6+ uses built-in driver management via Selenium Manager
            tlDriver.set(new ChromeDriver(options));
        }
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void quitDriver() {
        WebDriver driver = tlDriver.get();
        if (driver != null) {
            driver.quit();
            tlDriver.remove();
        }
    }
}