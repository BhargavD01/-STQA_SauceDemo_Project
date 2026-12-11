import com.stqa.base.BaseTest;
import com.stqa.pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLoginTest() {

        logger.info("Starting Invalid Login Test");

        // Create Login Page object
        LoginPage loginPage = new LoginPage(driver);

        // Enter incorrect credentials
        loginPage.login("standard_user", "wrong_password");

        // Get error message
        String errorMessage = loginPage.getErrorMessage();

        // Verify error message
        Assert.assertTrue(
                errorMessage.contains("Username and password do not match"),
                "Expected login error message was not displayed!"
        );

        logger.info("Invalid login correctly rejected");

        test.pass("Invalid Login Test Passed");

    }

}