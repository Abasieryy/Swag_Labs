import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.HomePage;
import org.example.LoginPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import reuse.BaseTest;
import reuse.DriverSingleton;

import java.util.ArrayList;

public class LoginTest extends BaseTest {
    private final Logger log = LogManager.getLogger(LoginTest.class);
    SoftAssert softAssert;

    @Severity(SeverityLevel.CRITICAL)
    @Description("Test case it to test login functionality using valid login data")
    @Test
    public void testSuccessfulLogin() {
        log.info("Starting the test case to verify login functionality");
        log.info("open site on url: {}", configManager.getValue("url"));


        LoginPage loginPage = new LoginPage(driver);
        log.debug("site opened");
        loginPage.enterUserName(excelManager.getColumnData().get("username").get(1));
        log.debug("Entered username: {}", excelManager.getColumnData().get("username").get(1));
        loginPage.enterPassword(excelManager.getColumnData().get("password").get(1));
        log.debug("Entered password: {}", excelManager.getColumnData().get("password").get(1));
        //loginPage.enterUserName((String) jsonFileManager.getValue("username"));
        //loginPage.enterPassword((String) jsonFileManager.getValue("password"));
        //loginPage.enterUserName(configManager.getValue("username"));
        //loginPage.enterPassword(configManager.getValue("password"));

        HomePage homePage = loginPage.clickOnLoginButton();


    }

    @Test(enabled = false)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(DriverSingleton.getDriver());
        ArrayList<String> userData = jsonFileManager.getArrayList("username");
        ArrayList<String> passData = jsonFileManager.getArrayList("password");
        for (int i = 0; i < Math.max(userData.size(), passData.size()); i++) {
            loginPage.enterUserName(userData.get(i));
            loginPage.enterPassword(passData.get(i));
            HomePage homePage = loginPage.clickOnLoginButton();

        }
    }
}