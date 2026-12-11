import com.stqa.base.BaseTest;
import com.stqa.pages.LoginPage;
import com.stqa.pages.ProductsPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCartTest() {

        logger.info("Starting Add To Cart Test");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Create Products Page object
        ProductsPage productsPage = new ProductsPage(driver);

        // Add product to cart
        productsPage.addProductToCart();

        // Verify product is added
        Assert.assertTrue(
                productsPage.isProductAddedToCart(),
                "Product was not added to cart!"
        );

        logger.info("Product successfully added to cart");

        test.pass("Add to Cart Test Passed");

    }

}