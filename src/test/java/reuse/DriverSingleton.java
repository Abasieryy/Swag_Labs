package reuse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSingleton {
    private static DriverSingleton driverSingleton = null;
    private static WebDriver driver;

    private DriverSingleton() {
        setDriver();
    }

    public static DriverSingleton getDriverSingleton() {
        if (driverSingleton == null)
            driverSingleton = new DriverSingleton();
        return driverSingleton;

    }

    public static WebDriver getDriver() {
        return driver;
    }

    private void setDriver() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
    }
}
