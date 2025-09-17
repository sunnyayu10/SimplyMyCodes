package com.bdd.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.*;
import com.bdd.config.ConfigManager;
import com.bdd.config.ConfigProperties;

public class WaitUtils {

	private final WebDriver driver;
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(ConfigManager.getInt(ConfigProperties.EXPLICIT_WAIT))
        );
    }

    public WebElement visible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void type(WebElement element, String text) {
        WebElement el = visible(element);
        el.clear();
        el.sendKeys(text);
    }

    public void waitForTitleContains(String value) {
        wait.until(ExpectedConditions.titleContains(value));
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver,
            Duration.ofSeconds(ConfigManager.getInt(ConfigProperties.PAGELOAD_TIMEOUT)))
        .until(d -> ((JavascriptExecutor) d)
            .executeScript("return document.readyState").equals("complete"));
    }
}
