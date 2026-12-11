package com.stqa.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String testName
    ) {

        try {

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path destination = Paths.get(
                    "screenshots",
                    testName + ".png"
            );

            Files.createDirectories(destination.getParent());

            Files.copy(
                    source.toPath(),
                    destination,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

            return destination.toAbsolutePath().toString();

        } catch (IOException e) {

            throw new RuntimeException(
                    "Screenshot capture failed", e
            );

        }
    }
}