import org.example.HomePage;
import org.example.LoginPage;
import org.example.YourCartPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import reuse.BaseTest;
import reuse.DriverSingleton;

public class YourCartTest extends BaseTest {

    @Test
    public void testCartWorkflow() {

        LoginPage loginPage = new LoginPage(DriverSingleton.getDriver());
        loginPage.enterUserName((String) jsonFileManager.getValue("username"));
        loginPage.enterPassword((String) jsonFileManager.getValue("password"));
        HomePage homePage = loginPage.clickOnLoginButton();
        homePage.clickAddToCartButton();
        YourCartPage yourCartPage = homePage.clickCartIcon();
        Assert.assertEquals(yourCartPage.getCartItemCount(), 1, "Item was not added to cart!");
    }
}