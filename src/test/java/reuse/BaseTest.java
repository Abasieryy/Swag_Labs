package reuse;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;


public class BaseTest {
    public WebDriverWait wait;
    public ConfigManager configManager;
    public JsonFileManager jsonFileManager;
    public ExcelManager excelManager;
    public WebDriver driver;
    private Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeTest
    public void setUp() {
        excelManager = new ExcelManager("src/main/resources/Excel.xlsx", "Sheet1");
        jsonFileManager = new JsonFileManager("src/main/resources/data.json");
        configManager = new ConfigManager("src/main/resources/config.properties");
        driver = WebDriverFactory.getDriver((String) jsonFileManager.getValue("browser"));
        driver.get(configManager.getValue("url"));
        //DriverSingleton.getDriverSingleton();
        //DriverSingleton.getDriver().get(configManager.getValue("url"));
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
        try {
            Allure.addAttachment("Log File", new FileInputStream("logs/application.log"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void checkFail(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            File srcShoot = ScreenShot.takeScreenShot(DriverSingleton.getDriver(), "screenshots/" + result.getName() + ".png");
            Allure.addAttachment("ScreenShot", new FileInputStream(srcShoot));
        }
    }
}
