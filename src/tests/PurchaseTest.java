package tests;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.BaseTest;

public class PurchaseTest extends BaseTest {

    @Test
    public void completePurchaseFlowSuccessfully() {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(loginPage.isOnProductsPage(), "Products page was not displayed after login.");

        ProductsPage productsPage = new ProductsPage(driver, wait);
        List<String> addedProducts = productsPage.addFirstNProductsToCart(3);
        Assert.assertEquals(addedProducts.size(), 3, "Expected 3 products to be added.");
        Assert.assertEquals(productsPage.getCartBadgeCount(), addedProducts.size(), "Cart badge count mismatch.");

        productsPage.openCart();

        CartPage cartPage = new CartPage(driver, wait);
        for (String product : addedProducts) {
            Assert.assertTrue(cartPage.isProductInCart(product), "Product missing in cart: " + product);
        }

        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);
        checkoutPage.fillCheckoutInformation("Test", "User", "12345");
        checkoutPage.continueToOverview();
        checkoutPage.finishOrder();

        Assert.assertEquals(
                checkoutPage.getConfirmationMessage(),
                "Thank you for your order!",
                "Order confirmation message mismatch.");
    }
}
