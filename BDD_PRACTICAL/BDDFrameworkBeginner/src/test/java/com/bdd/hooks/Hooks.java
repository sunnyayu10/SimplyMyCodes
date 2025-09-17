package com.bdd.hooks;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import com.bdd.core.DriverManager;
import com.bdd.utility.LoggerUtil;
import com.bdd.utility.ScreenshotUtils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	
	//hooks generally contains initializig wedriver, tear down for quit driver and attach screenshot on fail, deleting previous files before test start in static block

	private static final Logger log = LoggerUtil.getLogger(Hooks.class);

	@Before
	public void setUp(Scenario scenario) {
	    log.info("=== Starting Scenario: {} ===", scenario.getName());
	    DriverManager.initDriver(); // Initialize before LoginPage constructor
	}

	@After
	public void tearDown(Scenario scenario) {
	    WebDriver driver = DriverManager.getDriver();
	    if (driver != null) {
	        if (scenario.isFailed()) {
	            byte[] screenshot = ScreenshotUtils.takeScreenshotToBytes(driver);
	            scenario.attach(screenshot, "image/png", "Failure Screenshot");
	            ScreenshotUtils.saveScreenshot(driver, scenario.getName());
	            log.error("Scenario FAILED: {}", scenario.getName());
	        } else {
	            log.info("Scenario PASSED: {}", scenario.getName());
	        }
	       // DriverManager.quitDriver();  // Enable cleanup
	    } else {
	        log.warn("Driver was null during teardown!");
	    }
	    log.info("=== Finished Scenario: {} ===", scenario.getName());
	}
}
