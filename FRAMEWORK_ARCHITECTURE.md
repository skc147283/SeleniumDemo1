# Selenium + Cucumber + Allure Framework Architecture

## Executive Summary

A comprehensive test automation framework built with Selenium WebDriver, Cucumber BDD, and Allure Reporting. The
framework follows the Page Object Model design pattern and implements best practices for scalable, maintainable test
automation.

**Framework Version**: 2.0  
**Date**: November 15, 2025  
**Status**: Production Ready

---

## 1. System Architecture Overview

### 1.1 High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    TEST EXECUTION LAYER                     │
│  (Cucumber Runner + JUnit Platform + Allure Listener)       │
└──────────────────────┬──────────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────────┐
│                    BDD LAYER (Cucumber)                     │
│  ├─ Feature Files (.feature)                                │
│  ├─ Step Definitions (LoginSteps.java)                      │
│  └─ Hooks (Before/After Scenario)                           │
└──────────────────────┬──────────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────────┐
│                    PAGE OBJECT LAYER                        │
│  ├─ LoginPage.java                                          │
│  ├─ HomePage.java                                           │
│  ├─ ProductPage.java                                        │
│  └─ CheckoutPage.java                                       │
└──────────────────────┬──────────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────────┐
│                  UTILITIES LAYER                            │
│  ├─ DriverManager (Browser Control)                         │
│  ├─ AllureLogger (Logging)                                  │
│  └─ AllureScreenshot (Screenshot Management)               │
└──────────────────────┬──────────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────────┐
│              SELENIUM WEBDRIVER LAYER                       │
│  (Chrome Browser + Incognito Mode)                          │
└─────────────────────────────────────────────────────────────┘
                       │
        ┌──────────────▼──────────────┐
        │    APPLICATION UNDER TEST   │
        │  (https://www.saucedemo.com)│
        └─────────────────────────────┘
```

---

## 2. Component Architecture

### 2.1 Framework Components

```
Framework/
├── Test Execution Components
│   ├── RunCucumberCliTest.java (Test Runner)
│   ├── Hooks.java (Test Lifecycle)
│   └── LoginSteps.java (Step Implementations)
│
├── Page Object Components
│   ├── LoginPage.java
│   ├── HomePage.java
│   ├── ProductPage.java
│   └── CheckoutPage.java
│
├── Utility Components
│   ├── DriverManager.java (Browser Management)
│   ├── AllureLogger.java (Logging)
│   ├── AllureScreenshot.java (Screenshots)
│   └── ExtentManager.java (Extended Reporting)
│
├── Configuration Files
│   ├── build.gradle (Dependencies & Build Config)
│   ├── allure.properties (Allure Configuration)
│   └── cucumber.properties (Cucumber Configuration)
│
└── Feature Files
    └── login_logout.feature (4 BDD Scenarios)
```

---

## 3. Data Flow Architecture

### 3.1 Test Execution Flow

```
START
  │
  ├─→ Test Runner Initiates
  │
  ├─→ @Before Hook Executes
  │   ├─ Initialize WebDriver (Incognito Mode)
  │   ├─ Log "Starting Scenario"
  │   └─ Setup Allure Context
  │
  ├─→ Gherkin Scenario Executes
  │   ├─ Given: User navigates to page
  │   │  ├─ Page Object interacts with Selenium
  │   │  ├─ AllureLogger logs action
  │   │  └─ AllureScreenshot captures evidence
  │   │
  │   ├─ When: User performs action
  │   │  └─ (Same as Given)
  │   │
  │   └─ Then: Assertion verifies state
  │      └─ (Same as Given)
  │
  ├─→ @After Hook Executes
  │   ├─ Check if test passed/failed
  │   ├─ Capture failure screenshot (if failed)
  │   ├─ Log results
  │   ├─ Close WebDriver
  │   └─ Cleanup Allure Context
  │
  ├─→ Results Generated
  │   ├─ Allure JSON files
  │   ├─ Screenshots (PNG)
  │   └─ Logs stored
  │
  └─→ Allure Report Generated
END
```

### 3.2 Screenshot Capture Flow

```
Test Execution
    │
    ├─→ Action Performed
    │   ├─ Enter Text
    │   ├─ Click Button
    │   └─ Navigate Page
    │
    ├─→ Verification Step
    │   ├─ AllureScreenshot.takeScreenshot()
    │   │  ├─ Get WebDriver instance
    │   │  ├─ Capture screenshot via Selenium
    │   │  ├─ Attach to Allure
    │   │  └─ Log screenshot name
    │   │
    │   └─ (Stored in build/allure-results/)
    │
    └─→ Available in Allure Report
```

---

## 4. Design Patterns Implemented

### 4.1 Page Object Model (POM)

```
Abstract Pattern:
┌──────────────────────────┐
│  BasePage (Optional)     │
├──────────────────────────┤
│ - Common locators        │
│ - Common methods         │
│ - Waits implementation   │
└──────┬───────────────────┘
       │
       ├─→ LoginPage
       ├─→ HomePage
       ├─→ ProductPage
       └─→ CheckoutPage

Each Page Object Contains:
├─ Private WebDriver instance
├─ By locators (private)
├─ Public methods for interactions
├─ Explicit waits
└─ Assertion helpers
```

**Benefits**:

- ✅ Code reusability
- ✅ Easy maintenance
- ✅ Reduced duplication
- ✅ Clear separation of concerns

### 4.2 Singleton Pattern (DriverManager)

```
DriverManager.java
├─ Private static instance
├─ ThreadLocal<WebDriver>
├─ Single createDriver() method
├─ getDriver() accessor
└─ quitDriver() cleanup

Benefits:
✅ Single browser instance per thread
✅ Thread-safe operations
✅ Centralized browser config
✅ Easy to extend
```

### 4.3 Builder Pattern (Hooks)

```
Hooks.java
├─ @Before - Setup phase
├─ @After - Teardown phase
├─ Conditional logic based on test status
└─ Resource cleanup

Pattern Flow:
Setup → Execute → Verify → Cleanup
```

---

## 5. Selenium WebDriver Integration

### 5.1 Chrome Driver Configuration

```
ChromeDriver Setup:
├─ Options Configuration
│  ├─ --incognito (Privacy)
│  ├─ --start-maximized (Visible Mode)
│  ├─ --headless=new (CI/CD Mode)
│  ├─ --no-sandbox (Linux Support)
│  └─ --disable-dev-shm-usage (Memory)
│
├─ ThreadLocal Management
│  ├─ Thread-safe driver instance
│  ├─ Automatic cleanup
│  └─ No driver conflicts
│
└─ Selenium Manager
   ├─ Auto-download driver
   ├─ Version matching
   └─ No external dependencies
```

### 5.2 Explicit Wait Implementation

```
WebDriverWait Strategy:
├─ Timeout: 10-15 seconds
├─ Conditions:
│  ├─ elementToBeClickable()
│  ├─ presenceOfElementLocated()
│  ├─ visibilityOfElementLocated()
│  ├─ urlToBe()
│  └─ or() conditions
│
└─ Exception Handling
   ├─ TimeoutException catch
   ├─ NoSuchElementException catch
   └─ Graceful failure
```

---

## 6. Cucumber BDD Layer

### 6.1 Feature File Structure

```
Feature: SauceDemo authentication and shopping
├─ Scenario 1: Successful login
│  ├─ Given user is on login page
│  ├─ When user logs in with valid credentials
│  └─ Then user should be logged in
│
├─ Scenario 2: Login then logout
│  ├─ Given user is on login page
│  ├─ When user logs in with valid credentials
│  ├─ Then user should be logged in
│  ├─ When user logs out
│  └─ Then user should be redirected to login page
│
├─ Scenario 3: Submit shirt order successfully
│  ├─ Given user is on login page
│  ├─ When user logs in with valid credentials
│  ├─ Then user should be logged in
│  ├─ When user adds a Sauce Labs Bolt T-Shirt to cart
│  ├─ And user proceeds to checkout
│  └─ Then order should be placed successfully
│
└─ Scenario 4: Intentional test failure (Demo)
   ├─ Given user is on login page
   ├─ When user logs in with valid credentials
   ├─ Then user should be logged in
   └─ And deliberately fail the test to capture failure screenshot
```

### 6.2 Step Definition Mapping

```
Gherkin Step → Java Method Mapping:

Given "user is on login page"
    ↓
@Given("user is on login page")
@Step("User navigates to login page")
public void user_is_on_login_page() {
    AllureLogger.info("Navigating to login page");
    loginPage = new LoginPage(DriverManager.getDriver());
    loginPage.open();
    assertTrue(loginPage.isAtLoginPage(), "Not at login page");
    AllureLogger.success("User successfully navigated to login page");
    AllureScreenshot.takeScreenshot(driver, "LoginPage_Loaded");
}
```

---

## 7. Logging Architecture

### 7.1 AllureLogger Implementation

```
AllureLogger.java
├─ Static methods for logging levels
│  ├─ info(message)
│  ├─ success(message)
│  ├─ error(message)
│  ├─ warn(message)
│  └─ step(stepName, details)
│
├─ Dual Output
│  ├─ Console logging (SLF4J/Logback)
│  └─ Allure report attachment
│
└─ Features
   ├─ Emoji indicators (✅ ❌ ⚠️)
   ├─ Timestamped entries
   ├─ Step grouping
   └─ Context information
```

### 7.2 Log Flow

```
Test Code
    ↓
AllureLogger.info("Action description")
    ↓
    ├─→ SLF4J Logger (Console Output)
    │   └─ [HH:MM:SS] Action description
    │
    └─→ Allure.step() (Report Output)
        └─ Attached to Allure report timeline
```

---

## 8. Screenshot Architecture

### 8.1 AllureScreenshot Implementation

```
AllureScreenshot.java
├─ takeScreenshot(driver, screenshotName)
│  ├─ Capture via getTakesScreenshot()
│  ├─ Convert to PNG
│  ├─ Attach to Allure
│  └─ Log action
│
├─ takeFailureScreenshot(driver)
│  ├─ Timestamped filename
│  ├─ Automatic capture on failure
│  ├─ High priority in report
│  └─ Error context preservation
│
└─ takeScreenshotAsFile(driver, name)
   ├─ Save to filesystem
   ├─ Return File object
   └─ For attachments
```

### 8.2 Screenshot Storage

```
build/allure-results/
├─ [timestamp]-attachment.png (Screenshot file)
├─ [timestamp]-result.json (Test result with screenshot ref)
├─ executor.json (Execution metadata)
└─ Total: 21 PNG files + 7 JSON files
```

---

## 9. Allure Reporting Architecture

### 9.1 Report Generation Pipeline

```
Test Execution
    ↓
Allure Listener (Active)
    ├─ Captures test metadata
    ├─ Records steps
    ├─ Attaches screenshots
    └─ Logs information
    ↓
JSON Results Generated
    ├─ build/allure-results/*.json
    └─ build/allure-results/*.png
    ↓
Allure CLI Processing
    $ allure generate build/allure-results -o build/allure-report
    ├─ Parse JSON files
    ├─ Process attachments
    ├─ Generate HTML
    └─ Create dashboard
    ↓
HTML Report Output
    build/allure-report/
    ├─ index.html
    ├─ app.js
    ├─ styles.css
    └─ data/
```

### 9.2 Report Components

```
Allure Dashboard
├─ Summary Section
│  ├─ Total tests: 4
│  ├─ Passed: 3 (75%)
│  ├─ Failed: 1 (25%)
│  ├─ Duration: 19.6s
│  └─ Pie chart visualization
│
├─ Tests View
│  └─ Individual test details
│     ├─ Steps with timestamps
│     ├─ Screenshots embedded
│     ├─ Logs inline
│     └─ Status badges
│
├─ Defects View
│  └─ Failed tests only
│     ├─ Failure screenshot
│     ├─ Error message
│     └─ Root cause
│
├─ Timeline
│  └─ Chronological execution
│
├─ Behaviors
│  └─ Feature mapping
│
└─ History
   └─ Trend analysis
```

---

## 10. Technology Stack

### 10.1 Core Technologies

```
Frontend Test Execution:
├─ Selenium WebDriver 4.14.0
│  ├─ Browser automation
│  ├─ Element interaction
│  └─ Wait mechanisms
│
├─ Cucumber 7.15.0
│  ├─ BDD framework
│  ├─ Gherkin parsing
│  └─ Step definitions
│
└─ Java 17.0.5
   ├─ Language/runtime
   ├─ ThreadLocal support
   └─ Modern syntax
```

### 10.2 Reporting & Logging

```
Allure 2.21.0
├─ Test reporting
├─ Attachment support
├─ HTML generation
└─ Dashboard rendering

SLF4J 2.0.7
├─ Logging facade
├─ Implementation agnostic
└─ Appender support

Logback 1.4.11
├─ SLF4J implementation
├─ Console output
└─ Log formatting
```

### 10.3 Build & Testing

```
Gradle 8.4
├─ Build automation
├─ Dependency management
└─ Task execution

JUnit Platform 1.10.1
├─ Test runner
├─ Plugin support
└─ Report generation

JUnit Jupiter 5.10.2
├─ Testing framework
├─ Annotations
└─ Assertions
```

---

## 11. Dependency Tree

```
Project Dependencies:

selenium-java 4.14.0
├─ selenium-api
├─ selenium-chrome-driver
├─ selenium-support
└─ [WebDriver implementations]

cucumber-java 7.15.0
├─ cucumber-core
├─ cucumber-gherkin
└─ [BDD infrastructure]

allure-cucumber7-jvm 2.21.0
├─ allure-java-commons
└─ [Allure integration]

junit-jupiter 5.10.2
├─ junit-jupiter-api
└─ junit-jupiter-engine

slf4j-api 2.0.7 + logback-classic 1.4.11
└─ [Logging infrastructure]
```

---

## 12. Class Relationships

### 12.1 UML-Style Class Diagram

```
┌──────────────────┐
│  DriverManager   │ (Singleton)
├──────────────────┤
│ -tlDriver        │
├──────────────────┤
│ +createDriver()  │
│ +getDriver()     │
│ +quitDriver()    │
└────────┬─────────┘
         │
         ├─→ Uses Chrome
         │
         └─→ Manages WebDriver instances

┌──────────────────────┐
│   LoginSteps         │ (Gherkin Step Defs)
├──────────────────────┤
│ -loginPage           │
│ -homePage            │
│ -productPage         │
│ -checkoutPage        │
├──────────────────────┤
│ +user_is_on_login()  │
│ +user_logs_in()      │
│ +user_adds_to_cart() │
└──────────┬───────────┘
           │
           └─→ Creates Page Objects

┌──────────────────────┐
│  LoginPage           │ (Page Object)
├──────────────────────┤
│ -driver              │
│ -By locators         │
├──────────────────────┤
│ +open()              │
│ +enterUsername()     │
│ +enterPassword()     │
│ +clickLogin()        │
│ +isAtLoginPage()     │
└──────────┬───────────┘
           │
           └─→ Uses WebDriver + Waits

┌──────────────────────┐
│   AllureLogger       │ (Utility)
├──────────────────────┤
│ +info()              │
│ +success()           │
│ +error()             │
│ +step()              │
└──────────┬───────────┘
           │
           └─→ Logs to Allure + Console

┌──────────────────────┐
│  AllureScreenshot    │ (Utility)
├──────────────────────┤
│ +takeScreenshot()    │
│ +takeFailureScreenshot()
│ +takeScreenshotAsFile()
└──────────┬───────────┘
           │
           └─→ Attachments to Allure
```

---

## 13. Configuration Management

### 13.1 Build Configuration (build.gradle)

```
Allure Plugin Configuration:
├─ Plugin ID: io.qameta.allure
├─ Version: 2.11.1
├─ autoconfigure: true
└─ aspectjweaver: true

Dependencies:
├─ Selenium: 4.14.0
├─ Cucumber: 7.15.0
├─ Allure: 2.21.0
├─ JUnit: 5.10.2
└─ Logging: SLF4J + Logback

Test Configuration:
├─ JUnit Platform Engine
├─ useJUnitPlatform(): true
└─ Task runner setup
```

### 13.2 Allure Configuration (allure.properties)

```
allure.results.directory=build/allure-results
allure.report.directory=build/allure-report
```

---

## 14. Execution Modes

### 14.1 Test Execution Modes

```
Mode 1: Visible UI (Default)
├─ Browser: Chrome
├─ Window: Maximized (1920x1080)
├─ Mode: Incognito
├─ UI: Full visible
└─ Use: Local development & debugging

Command: ./gradlew test

---

Mode 2: Headless (CI/CD)
├─ Browser: Chrome
├─ Window: 1920x1080
├─ Mode: Incognito + Headless
├─ UI: Hidden
└─ Use: Continuous Integration pipelines

Command: ./gradlew test -Dselenium.headless=true

---

Mode 3: Custom Configuration
├─ System property: selenium.headless
├─ Environment variable: SELENIUM_HEADLESS
├─ Default: false (visible)
└─ Override: Set to true for headless
```

---

## 15. Quality Attributes

### 15.1 Performance Metrics

```
Test Execution Performance:
├─ Average test duration: 4.9 seconds
├─ Fastest test: 2.1 seconds
├─ Longest test: 8.5 seconds
├─ Total suite duration: 19.6 seconds
└─ Success rate: 75% (3/4 passed)

Screenshot Generation:
├─ Total screenshots: 21
├─ Average size: 600KB+ per screenshot
├─ Capture time: <100ms per screenshot
└─ Format: PNG (lossless)

Report Generation:
├─ HTML report size: ~2MB
├─ Report generation time: <5 seconds
└─ Interactive dashboard: Real-time
```

### 15.2 Maintainability

```
Code Quality Metrics:
├─ Page Object Classes: 4
├─ Step Definition Classes: 1
├─ Utility Classes: 2
├─ Total test methods: 8
├─ Gherkin scenarios: 4
└─ Documentation pages: 6

Code Organization:
├─ Clear separation of concerns
├─ DRY principle followed
├─ Naming conventions consistent
├─ Documentation comprehensive
└─ Extensibility easy
```

---

## 16. Scalability Considerations

### 16.1 Framework Expansion

```
Adding New Test Cases:
├─ Create feature file step
├─ Implement step definition
├─ Use existing page objects
├─ Add new page objects if needed
├─ Run test suite
└─ Review Allure report

Adding New Page Objects:
├─ Create PageName.java
├─ Follow existing pattern
├─ Add WebDriver parameter
├─ Define locators (private)
├─ Implement action methods
└─ Add wait conditions

Supporting New Browsers:
├─ Modify DriverManager.createDriver()
├─ Add new browser option
├─ Configure capabilities
├─ Test execution
└─ Update documentation
```

### 16.2 Parallel Execution

```
ThreadLocal Support:
├─ DriverManager uses ThreadLocal
├─ Each thread gets own driver
├─ No cross-thread interference
├─ Scalable to N threads
└─ Easy configuration

Gradle Configuration:
├─ Add maxParallelForks = N
├─ Tests execute in parallel
├─ Results combined in report
└─ Each thread isolates
```

---

## 17. Security Considerations

### 17.1 Data Protection

```
Incognito Mode Benefits:
├─ No browsing history saved
├─ No cache stored
├─ No cookies persisted
├─ Privacy focus
└─ Test isolation

Screenshot Security:
├─ PNG format (no compression)
├─ Stored in build/ directory
├─ Gitignore applied
├─ No sensitive data logged
└─ Report not public by default
```

---

## 18. Integration Points

### 18.1 CI/CD Integration

```
GitHub Actions / Jenkins / GitLab CI:
├─ Checkout code
├─ Setup JDK 17
├─ Run: ./gradlew clean test -Dselenium.headless=true
├─ Generate: allure generate
├─ Deploy: Upload reports
└─ Notify: Send notifications

Artifact Storage:
├─ build/allure-results/ → Archive
├─ build/allure-report/ → Deploy
└─ build/test-results/ → Analysis
```

---

## 19. Documentation Structure

### 19.1 Available Documentation

```
Documentation Files:
├─ PROJECT_INDEX.md
│  └─ File navigation & structure
│
├─ ALLURE_SETUP_GUIDE.md
│  └─ Setup & usage instructions
│
├─ TEST_EXECUTION_SUMMARY.md
│  └─ Detailed results & metrics
│
├─ ALLURE_IMPLEMENTATION_SUMMARY.md
│  └─ Implementation details
│
├─ README_FINAL.md
│  └─ Project overview
│
└─ IMPLEMENTATION_CHECKLIST.md
   └─ Complete feature list
```

---

## 20. Best Practices Implemented

```
✅ Page Object Model
   - Clear separation of test logic from UI interaction

✅ Explicit Waits
   - Replaced implicit waits for reliability

✅ Centralized Logging
   - AllureLogger for consistency

✅ Automatic Screenshots
   - Captured at key steps & on failure

✅ ThreadLocal Management
   - Safe concurrent test execution

✅ Incognito Mode
   - Clean test environment each run

✅ Comprehensive Documentation
   - Easy onboarding & maintenance

✅ BDD Approach
   - Business-readable test scenarios

✅ DRY Principle
   - Code reuse through utilities

✅ Configuration Management
   - Environment-specific settings
```

---

## Conclusion

This framework provides a **production-ready**, **scalable**, and **maintainable** test automation solution with
professional reporting capabilities. The architecture supports continuous testing, team collaboration, and easy
extension for future requirements.

**Key Strengths**:

- Professional reporting with Allure
- Clear architecture and separation of concerns
- Comprehensive logging and evidence capture
- Scalable and maintainable design
- CI/CD ready
- Well-documented codebase

---

**Framework Version**: 2.0  
**Last Updated**: November 15, 2025  
**Status**: ✅ Production Ready

