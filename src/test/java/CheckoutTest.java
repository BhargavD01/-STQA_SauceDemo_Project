import com.stqa.base.BaseTest;
import com.stqa.pages.LoginPage;
import com.stqa.pages.ProductsPage;
import com.stqa.pages.CartPage;
import com.stqa.pages.CheckoutPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() {

        logger.info("Starting Checkout Test");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Add product to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCart();

        // Step 3: Open shopping cart
        productsPage.openShoppingCart();

        // Step 4: Verify cart page
        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(
                cartPage.getCartTitle(),
                "Your Cart",
                "Cart page not opened!"
        );

        // Step 5: Proceed to checkout
        cartPage.clickCheckout();

        // Step 6: Enter customer details
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCustomerDetails(
                "Bhargav",
                "Dhole",
                "410210"
        );

        // Step 7: Continue checkout
        checkoutPage.clickContinue();

        // Step 8: Finish order
        checkoutPage.clickFinish();

        // Step 9: Verify successful order
        Assert.assertEquals(
                checkoutPage.getSuccessMessage(),
                "Thank you for your order!",
                "Checkout failed!"
        );

        logger.info("Checkout completed successfully");

        test.pass("Complete Checkout Test Passed");
    }
}