package utils;

import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for logging to Allure reports
 */
public class AllureLogger {
    private static final Logger logger = LoggerFactory.getLogger(AllureLogger.class);

    /**
     * Log info message to Allure and console
     */
    public static void info(String message) {
        logger.info(message);
        Allure.step(message);
    }

    /**
     * Log warning message to Allure and console
     */
    public static void warn(String message) {
        logger.warn(message);
        Allure.step("⚠️ " + message);
    }

    /**
     * Log error message to Allure and console
     */
    public static void error(String message) {
        logger.error(message);
        Allure.step("❌ " + message);
    }

    /**
     * Log success message to Allure and console
     */
    public static void success(String message) {
        logger.info(message);
        Allure.step("✅ " + message);
    }

    /**
     * Log a step with details
     */
    public static void step(String stepName, String details) {
        String fullMessage = stepName + " : " + details;
        logger.info(fullMessage);
        Allure.step(fullMessage);
    }
}

