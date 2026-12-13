package Utilities;

import Base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil extends BaseTest {

    public static void takeScreenshot(String testName) {

        if (driver == null) {
            return;
        }

        try {

            Path directory = Paths.get("screenshots");
            Files.createDirectories(directory);

            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path destination = directory.resolve(
                    testName + "_" + timestamp + ".png"
            );

            Files.copy(source.toPath(), destination);

            System.out.println(
                    "Screenshot saved: " + destination.toAbsolutePath()
            );

        } catch (IOException exception) {
            System.out.println(
                    "Could not save screenshot: " + exception.getMessage()
            );
        }
    }
}
