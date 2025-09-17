package com.bdd.utility;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.*;

import com.bdd.config.ConfigManager;
import com.bdd.config.ConfigProperties;

public class ScreenshotUtils {

	private ScreenshotUtils(){}

    public static byte[] takeScreenshotToBytes(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static Path saveScreenshot(WebDriver driver, String name) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String ts = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
        Path dir = Paths.get(ConfigManager.get(ConfigProperties.SCREENSHOT_PATH));
        try {
            Files.createDirectories(dir);
            Path dest = dir.resolve(name.replaceAll("\\s+","_") + "_" + ts + ".png");
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            return dest;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot", e);
        }
    }
}
