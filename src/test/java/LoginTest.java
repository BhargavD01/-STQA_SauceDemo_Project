import com.stqa.base.BaseTest;
import com.stqa.pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        logger.info("Executing valid login test");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login failed!"
        );

        logger.info("Login successful");

        test.pass("Valid login test executed successfully");

    }

}