# Allure Reports Integration - Selenium Test Framework

## 📋 Overview

This Selenium framework now includes **Allure Reports** integration with the following features:

- ✅ Detailed test execution summary (Pass/Fail)
- ✅ Automatic screenshots on test failure
- ✅ Step-by-step logging with timestamps
- ✅ Feature and scenario labeling
- ✅ Incognito browser mode for privacy
- ✅ ThreadLocal driver management
- ✅ Allure attachment support

## 🚀 Quick Start

### 1. Run Tests

```bash
# Run in visible incognito mode (default)
./gradlew test

# Run in headless incognito mode (CI)
./gradlew test -Dselenium.headless=true
```

### 2. Generate Allure Report

```bash
allure generate build/allure-results -o build/allure-report --clean
```

### 3. View Report

```bash
allure open build/allure-report
```

Or open directly in browser:

```bash
open build/allure-report/index.html
```

## 📁 New Files Added

### 1. **AllureLogger.java** (`src/test/java/utils/AllureLogger.java`)

Centralized logging utility for Allure reports:

- `info(message)` - Information messages
- `success(message)` - Success messages with ✅
- `error(message)` - Error messages with ❌
- `warn(message)` - Warning messages with ⚠️
- `step(stepName, details)` - Step with details

### 2. **AllureScreenshot.java** (`src/test/java/utils/AllureScreenshot.java`)

Screenshot management utility:

- `takeScreenshot(driver, screenshotName)` - Capture screenshot
- `takeFailureScreenshot(driver)` - Capture on failure with timestamp
- `takeScreenshotAsFile(driver, screenshotName)` - Save to file system

### 3. **allure.properties** (`src/test/resources/allure.properties`)

Allure configuration file with result and report directories

## 🔧 Updated Files

### 1. **build.gradle**

Added:

```gradle
plugins {
    id 'io.qameta.allure' version '2.11.1'
}

dependencies {
    testImplementation 'io.qameta.allure:allure-cucumber7-jvm:2.21.0'
    testImplementation 'io.qameta.allure:allure-junit-platform:2.21.0'
    testImplementation 'io.qameta.allure:allure-java-commons:2.21.0'
    testImplementation 'org.slf4j:slf4j-api:2.0.7'
    testImplementation 'ch.qos.logback:logback-classic:1.4.11'
}

allure {
    version = '2.21.0'
    autoconfigure = true
    aspectjweaver = true
}
```

### 2. **Hooks.java**

Enhanced with:

- Allure feature and scenario annotations
- Automatic failure screenshot capture
- Step-by-step logging
- Log messages for driver initialization

### 3. **LoginSteps.java**

Added:

- `@Step` annotations for each test step
- Detailed logging for each action
- Screenshot capture after key actions
- Success/failure messages

### 4. **DriverManager.java**

Features:

- Incognito mode support (`--incognito`)
- Configurable headless/visible mode
- ThreadLocal driver management
- Built-in Selenium Manager

## 📊 Allure Report Features

### Test Summary

- Total tests executed
- Pass count
- Fail count
- Success rate percentage
- Execution time

### Test Details

Each test shows:

- **Steps**: All test steps with timestamps
- **Screenshots**: Captured at each step and on failure
- **Logs**: Detailed logs with timestamps
- **Attachments**: Screenshots in PNG format
- **Timeline**: Execution duration for each step

### Failure Analysis

- Failure screenshot
- Failed step details
- Error logs
- Root cause visibility

## 🛠️ Usage Examples

### Logging in Tests

```java
AllureLogger.info("User clicked login button");
AllureLogger.

success("Login successful");
AllureLogger.

error("Login failed due to invalid credentials");
AllureLogger.

step("Verification","Checking inventory page");
```

### Taking Screenshots

```java
// Regular screenshot
AllureScreenshot.takeScreenshot(driver, "HomePage");

// On failure (automatic in hooks)
AllureScreenshot.

takeFailureScreenshot(driver);
```

### Adding Steps

```java

@Given("user is on login page")
@Step("User navigates to login page")
public void user_is_on_login_page() {
    // Step implementation
}
```

## 📈 Report Locations

```
project-root/
├── build/
│   ├── allure-results/          ← Test results (auto-generated)
│   ├── allure-report/            ← HTML report (generated)
│   │   └── index.html            ← Open this in browser
│   └── test-results/             ← Gradle test results
```

## 🔐 Browser Mode Configuration

### Visible Mode (Default)

```bash
./gradlew test
# Chrome opens with:
# - Incognito mode
# - Maximized window
# - Full UI visibility
```

### Headless Mode (CI)

```bash
./gradlew test -Dselenium.headless=true
# Chrome runs in background with:
# - Incognito mode
# - No UI display
# - Reduced resource usage
# - Headless flag: --headless=new
```

## 📝 Test Case Execution Summary

Example from Allure Report:

```
Test Suite: Login Logout Tests
├── Scenario: Successful login
│   ├── ✅ Given user is on login page
│   ├── ✅ When user logs in with valid credentials
│   ├── ✅ Then user should be logged in
│   └── Duration: 3.2s
│
└── Scenario: Login then logout
    ├── ✅ Given user is on login page
    ├── ✅ When user logs in with valid credentials
    ├── ✅ Then user should be logged in
    ├── ✅ When user logs out
    ├── ✅ Then user should be redirected to login page
    └── Duration: 5.8s

Summary: 2/2 passed (100%), 0 failed
```

## 🎯 Best Practices

1. **Always use AllureLogger** for consistency
2. **Take screenshots** at key verification points
3. **Add @Step annotations** to methods
4. **Use descriptive log messages**
5. **Generate reports** after each test run
6. **Review failure screenshots** for debugging

## 🐛 Troubleshooting

### Allure Report Not Generating

```bash
# Ensure results directory exists
ls -la build/allure-results

# Regenerate
allure generate build/allure-results -o build/allure-report --clean
```

### Missing Screenshots

- Ensure `AllureScreenshot.takeScreenshot()` is called
- Verify driver is initialized
- Check file permissions

### Report Not Displaying

- Try different browser
- Clear browser cache
- Regenerate report

## 📚 Additional Resources

- [Allure Documentation](https://docs.qameta.io/allure/)
- [Cucumber Integration](https://docs.qameta.io/allure/)
- [Selenium Best Practices](https://www.selenium.dev/)

---

**Framework Version**: 2.0 with Allure Reports
**Last Updated**: November 2025

