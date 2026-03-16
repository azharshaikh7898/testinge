package pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By inventoryContainer = By.id("inventory_container");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By addToCartButtons = By.xpath("//button[normalize-space()='Add to cart']");
    private final By itemName = By.className("inventory_item_name");

    public ProductsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public List<String> addFirstNProductsToCart(int count) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
        List<String> addedProductNames = new ArrayList<>();

        int productsToAdd = Math.min(count, 3);
        for (int i = 0; i < productsToAdd; i++) {
            List<WebElement> buttons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(addToCartButtons));
            WebElement button = buttons.get(0);
            WebElement productCard = button.findElement(By.xpath("./ancestor::div[contains(@class,'inventory_item')]"));
            String productName = productCard.findElement(itemName).getText();

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
            addedProductNames.add(productName);
        }

        wait.until(d -> getCartBadgeCount() == productsToAdd);
        return addedProductNames;
    }

    public int getCartBadgeCount() {
        if (driver.findElements(cartBadge).isEmpty()) {
            return 0;
        }
        String badgeText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
        return Integer.parseInt(badgeText.trim());
    }

    public void openCart() {
        WebElement cart = wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cart);
        wait.until(ExpectedConditions.urlContains("cart"));
    }
}
