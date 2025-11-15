package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * ProductPage Object Model for shopping functionality
 */
public class ProductPage {
    private final WebDriver driver;
    private final By boltTShirtAddBtn = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By checkoutBtn = By.id("checkout");
    private final By cartLink = By.className("shopping_cart_link");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Add Sauce Labs Bolt T-Shirt to cart
     */
    public void addBoltTShirtToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(boltTShirtAddBtn));
        addBtn.click();
    }

    /**
     * Check if item is added to cart
     */
    public boolean isItemAddedToCart() {
        return driver.findElements(cartBadge).size() > 0 &&
                Integer.parseInt(driver.findElement(cartBadge).getText()) > 0;
    }

    /**
     * Open shopping cart
     */
    public void openCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(cartLink));
        cart.click();
    }

    /**
     * Get cart item count
     */
    public int getCartItemCount() {
        try {
            return Integer.parseInt(driver.findElement(cartBadge).getText());
        } catch (Exception e) {
            return 0;
        }
    }
}

