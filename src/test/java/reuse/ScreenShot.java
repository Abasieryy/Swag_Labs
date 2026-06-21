package reuse;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class ScreenShot {
    public static File takeScreenShot(WebDriver driver, String path) throws IOException {
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File srcShot = takesScreenshot.getScreenshotAs(OutputType.FILE);
        File dest = new File(path);
        FileHandler.copy(srcShot, dest);
        return dest;
    }
}
