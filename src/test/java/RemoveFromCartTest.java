import com.stqa.base.BaseTest;
import com.stqa.pages.LoginPage;
import com.stqa.pages.ProductsPage;
import com.stqa.pages.CartPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveFromCartTest extends BaseTest {

    @Test
    public void removeProductFromCartTest() {

        logger.info("Starting Remove From Cart Test");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Create Products Page object
        ProductsPage productsPage = new ProductsPage(driver);

        // Add product to cart
        productsPage.addProductToCart();

        // Open shopping cart
        productsPage.openShoppingCart();

        // Create Cart Page object
        CartPage cartPage = new CartPage(driver);

        // Verify cart contains product
        Assert.assertEquals(
                driver.findElements(
                        org.openqa.selenium.By.className("cart_item")
                ).size(),
                1,
                "Product was not added to cart!"
        );

        // Remove product
        driver.findElement(
                org.openqa.selenium.By.id("remove-sauce-labs-backpack")
        ).click();

        // Verify cart is empty
        Assert.assertEquals(
                driver.findElements(
                        org.openqa.selenium.By.className("cart_item")
                ).size(),
                0,
                "Product was not removed!"
        );

        logger.info("Product successfully removed from cart");

        test.pass("Remove From Cart Test Passed");

    }

}