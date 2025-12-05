
package utils;

import base.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    public static String capture(String testName) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) return null;

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = testName + "_" + timestamp + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File targetDir = new File("target/screenshots");
        if (!targetDir.exists()) targetDir.mkdirs();
        File dest = new File(targetDir, fileName);

        try {
            Files.copy(src.toPath(), dest.toPath());
            // Link in TestNG report
            Reporter.log("<br>Screenshot: <a href='" + dest.getPath() + "' target='_blank'>" + fileName + "</a>", true);
            Reporter.log("<img src='" + dest.getPath() + "' height='300'/>", true);
            return dest.getPath();
        } catch (IOException e) {
            Reporter.log("Failed to save screenshot: " + e.getMessage(), true);
            return null;
        }
    }
}
