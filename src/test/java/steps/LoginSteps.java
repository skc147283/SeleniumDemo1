// src/test/java/steps/LoginSteps.java
package steps;

import io.cucumber.java.en.*;
import io.qameta.allure.Step;

import static org.junit.jupiter.api.Assertions.assertTrue;

import pages.HomePage;
import pages.LoginPage;
import pages.CheckoutPage;
import pages.ProductPage;
import driver.DriverManager;
import utils.AllureLogger;
import utils.AllureScreenshot;

public class LoginSteps {
    // Page objects obtained lazily after DriverManager has created the driver in Hooks
    private LoginPage loginPage;
    private HomePage homePage;
    private ProductPage productPage;
    private CheckoutPage checkoutPage;

    @Given("user is on login page")
    @Step("User navigates to login page")
    public void user_is_on_login_page() {
        AllureLogger.info("Navigating to login page");
        loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
        AllureLogger.info("Login page URL loaded: https://www.saucedemo.com/");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "LoginPage_Loaded");
        assertTrue(loginPage.isAtLoginPage(), "Not at login page");
        AllureLogger.success("User successfully navigated to login page");
    }

    @When("user logs in with valid credentials")
    @Step("User enters username: {0} and password and clicks login button")
    public void user_logs_in_with_valid_credentials() {
        AllureLogger.step("Login", "Entering credentials");
        // ensure page objects are initialized
        if (loginPage == null) {
            loginPage = new LoginPage(DriverManager.getDriver());
        }
        AllureLogger.info("Entering username: standard_user");
        loginPage.enterUsername("standard_user");
        AllureLogger.info("Entering password: secret_sauce");
        loginPage.enterPassword("secret_sauce");
        AllureLogger.info("Clicking login button");
        loginPage.clickLogin();
        AllureLogger.success("Login credentials submitted");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "AfterLogin_Attempt");
    }

    @Then("user should be logged in")
    @Step("Verify user is logged in - inventory page visible")
    public void user_should_be_logged_in() {
        AllureLogger.step("Verification", "Checking if user is logged in");
        homePage = new HomePage(DriverManager.getDriver());
        AllureLogger.info("Checking for inventory container on home page");
        assertTrue(homePage.isLoggedIn(), "Login failed");
        AllureLogger.success("✅ User successfully logged in - Inventory page visible");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "HomePage_Verified");
    }

    @When("user logs out")
    @Step("User clicks logout button from menu")
    public void user_logs_out() {
        AllureLogger.step("Logout", "Opening menu and clicking logout");
        if (homePage == null) {
            homePage = new HomePage(DriverManager.getDriver());
        }
        AllureLogger.info("Clicking logout button");
        homePage.logout();
        AllureLogger.info("Logout action completed");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "AfterLogout");
    }

    @Then("user should be redirected to login page")
    @Step("Verify user is back on login page")
    public void user_should_be_redirected_to_login_page() {
        AllureLogger.step("Verification", "Confirming redirect to login page");
        loginPage = new LoginPage(DriverManager.getDriver());
        AllureLogger.info("Checking if login button is visible after logout");
        assertTrue(loginPage.isAtLoginPage(), "Logout failed");
        AllureLogger.success("✅ User successfully redirected to login page after logout");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "LoginPage_AfterLogout");
    }

    @When("user adds a Sauce Labs Bolt T-Shirt to cart")
    @Step("User adds Bolt T-Shirt to shopping cart")
    public void user_adds_shirt_to_cart() {
        AllureLogger.step("Shopping", "Adding shirt to cart");
        productPage = new ProductPage(DriverManager.getDriver());
        AllureLogger.info("Clicking add to cart button for Bolt T-Shirt");
        productPage.addBoltTShirtToCart();
        AllureLogger.info("Verifying item added to cart");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "ShirtAddedToCart");
        assertTrue(productPage.isItemAddedToCart(), "Failed to add shirt to cart");
        AllureLogger.success("✅ Bolt T-Shirt successfully added to cart");
    }

    @And("user proceeds to checkout")
    @Step("User proceeds with checkout process")
    public void user_proceeds_to_checkout() {
        AllureLogger.step("Checkout", "Opening cart and proceeding to checkout");
        productPage = new ProductPage(DriverManager.getDriver());
        AllureLogger.info("Opening shopping cart");
        productPage.openCart();
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "CartPage");

        checkoutPage = new CheckoutPage(DriverManager.getDriver());
        AllureLogger.info("Clicking checkout button");
        checkoutPage.clickCheckout();

        AllureLogger.info("Filling customer information");
        checkoutPage.fillCustomerInfo("John", "Doe", "12345");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "CheckoutInfo");

        AllureLogger.info("Clicking continue button");
        checkoutPage.clickContinue();
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "OrderReview");

        AllureLogger.info("Clicking finish button to complete order");
        checkoutPage.clickFinish();
        AllureLogger.success("✅ Checkout process completed");
    }

    @Then("order should be placed successfully")
    @Step("Verify order confirmation")
    public void order_should_be_placed_successfully() {
        AllureLogger.step("Verification", "Confirming order placement");
        checkoutPage = new CheckoutPage(DriverManager.getDriver());
        AllureLogger.info("Checking for order confirmation message");
        AllureScreenshot.takeScreenshot(DriverManager.getDriver(), "OrderConfirmation");
        assertTrue(checkoutPage.isOrderConfirmed(), "Order confirmation not found");
        String confirmationMsg = checkoutPage.getOrderConfirmationMessage();
        AllureLogger.success("✅ Order placed successfully: " + confirmationMsg);
    }

    @And("deliberately fail the test to capture failure screenshot")
    @Step("Intentional test failure for Allure demonstration")
    public void deliberately_fail_test() {
        AllureLogger.error("⚠️ Deliberately failing test to demonstrate failure screenshot in Allure");
        AllureScreenshot.takeFailureScreenshot(DriverManager.getDriver());
        AllureLogger.info("Taking screenshot before assertion failure");
        // This will fail intentionally
        assertTrue(false, "🔴 INTENTIONAL FAILURE - This test is designed to fail to show Allure failure reporting");
    }
}