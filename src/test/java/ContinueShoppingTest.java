import org.example.CheckoutPage;
import org.example.HomePage;
import org.example.LoginPage;
import org.example.YourCartPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import reuse.BaseTest;
import reuse.DriverSingleton;

public class ContinueShoppingTest extends BaseTest {

    @Test
    public void continueShoppingFlow() {

        LoginPage loginPage = new LoginPage(DriverSingleton.getDriver());
        loginPage.enterUserName((String) jsonFileManager.getValue("username"));
        loginPage.enterPassword((String) jsonFileManager.getValue("password"));

        HomePage homePage = loginPage.clickOnLoginButton();
        homePage.clickAddToCartButton();

        YourCartPage yourCartPage = homePage.clickCartIcon();

        HomePage continueShopping = yourCartPage.clickContinueShopping();
        homePage.clickAddToCartButtonTwo();
        homePage.clickCartIcon();

        CheckoutPage checkoutPage = yourCartPage.clickCheckout();
        checkoutPage.enterInformation((String) jsonFileManager.getValue("fName"), (String) jsonFileManager.getValue("lName"), (String) jsonFileManager.getValue("zip"));
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();


        Assert.assertTrue(checkoutPage.getSuccessMessage().contains("Thank you"), "Checkout failed!");
    }
}