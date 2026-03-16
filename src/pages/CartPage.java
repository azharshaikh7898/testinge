package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartItemNames = By.className("inventory_item_name");
    private final By cartList = By.className("cart_list");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isProductInCart(String productName) {
        wait.until(ExpectedConditions.urlContains("cart"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartList));
        List<WebElement> productElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItemNames));
        return productElements.stream().anyMatch(item -> item.getText().equalsIgnoreCase(productName));
    }

    public void clickCheckout() {
        WebElement checkout = wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", checkout);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkout);
    }
}
