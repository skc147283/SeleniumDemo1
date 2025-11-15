package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * CheckoutPage Object Model for checkout flow
 */
public class CheckoutPage {
    private final WebDriver driver;
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By finishBtn = By.id("finish");
    private final By checkoutBtn = By.id("checkout");
    private final By orderConfirmationMsg = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Click checkout button from cart
     */
    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
        checkout.click();
    }

    /**
     * Fill customer information
     */
    public void fillCustomerInfo(String firstName, String lastName, String postalCode) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement firstNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);

        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);

        driver.findElement(postalCodeField).clear();
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    /**
     * Click continue button
     */
    public void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        continueButton.click();
    }

    /**
     * Click finish button to complete order
     */
    public void clickFinish() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement finishButton = wait.until(ExpectedConditions.elementToBeClickable(finishBtn));
        finishButton.click();
    }

    /**
     * Check if order is confirmed
     */
    public boolean isOrderConfirmed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationMsg));
            return confirmation.isDisplayed() && confirmation.getText().contains("Thank you");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get order confirmation message
     */
    public String getOrderConfirmationMessage() {
        try {
            return driver.findElement(orderConfirmationMsg).getText();
        } catch (Exception e) {
            return "No confirmation found";
        }
    }
}

