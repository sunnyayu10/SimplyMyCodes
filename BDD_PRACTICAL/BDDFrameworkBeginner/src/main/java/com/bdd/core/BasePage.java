package com.bdd.core;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.bdd.utility.LoggerUtil;
import com.bdd.utility.WaitUtils;

public class BasePage {

	protected WebDriver driver;
    protected WaitUtils wait;
    protected Logger log;

    public BasePage() {
        driver = DriverManager.getDriver();
        if (driver == null) {
            throw new IllegalStateException("Driver is not initialized! Call DriverManager.initDriver() first.");
        }
        this.wait = new WaitUtils(driver);
        this.log = LoggerUtil.getLogger(this.getClass());
        PageFactory.initElements(driver, this);
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
