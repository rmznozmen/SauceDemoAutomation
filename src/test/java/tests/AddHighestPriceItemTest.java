package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class AddHighestPriceItemTest extends BaseTest {

    @Test
    public void addHighestPriceItemToCartTest() {
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addHighestPriceItemToCart();

        int cartCount = productsPage.getCartItemCount();
        Assert.assertEquals(cartCount, 1, "Cart should contain exactly 1 item");
        logger.info("Cart should contain exactly 1 item ✅");
    }
}
