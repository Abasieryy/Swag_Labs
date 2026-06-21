import org.example.HomePage;
import org.example.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import reuse.BaseTest;
import reuse.DriverSingleton;

public class HomeTest extends BaseTest {

    @Test
    public void testHomePageElements() {
        LoginPage loginPage = new LoginPage(DriverSingleton.getDriver());
        loginPage.enterUserName((String) jsonFileManager.getValue("username"));
        loginPage.enterPassword((String) jsonFileManager.getValue("password"));
        HomePage homePage = loginPage.clickOnLoginButton();


        //HomePage homePage = new HomePage(DriverSingleton.getDriver());
        Assert.assertTrue(homePage.isCartIconDisplayed(), "Cart icon is missing!");
        Assert.assertEquals(homePage.getInventoryItemCount(), 6, "Inventory count is incorrect.");
    }
}
