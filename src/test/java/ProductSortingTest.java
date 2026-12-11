import com.stqa.base.BaseTest;
import com.stqa.pages.LoginPage;
import com.stqa.pages.ProductsPage;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductSortingTest extends BaseTest {

    @Test
    public void sortProductsByPriceLowToHighTest() {

        logger.info("Starting Product Sorting Test");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Create Products Page object
        ProductsPage productsPage = new ProductsPage(driver);

        // Sort products
        productsPage.sortPriceLowToHigh();

        // Get actual prices
        List<Double> actualPrices = productsPage.getProductPrices();

        // Create expected sorted prices
        List<Double> expectedPrices = new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        // Verify sorting
        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Products are not sorted by price!"
        );

        logger.info("Products successfully sorted by price");

        test.pass("Product Sorting Test Passed");

    }

}