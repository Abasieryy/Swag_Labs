package reuse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FireFoxDriverClass extends WebDriverFactory {
    private static WebDriver driver = null;

    public static WebDriver getFireFoxDriver() {
        if (driver == null) {
            FirefoxOptions firefoxOptions = new FirefoxOptions();
            firefoxOptions.addArguments("--private");
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        }
        return driver;
    }
}
