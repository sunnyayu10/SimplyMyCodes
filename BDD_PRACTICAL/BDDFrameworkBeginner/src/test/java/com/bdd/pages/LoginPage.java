package com.bdd.pages;

import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.testng.Assert;

import com.bdd.config.ConfigManager;
import com.bdd.config.ConfigProperties;
import com.bdd.core.BasePage;

public class LoginPage extends BasePage {

	@FindBy(xpath="//input[@name='username']") private WebElement usernameField;
	
	@FindBy(xpath="//input[@name='password']") private WebElement passwordField;
	
	@FindBy(xpath="//button[@type='submit']") private WebElement submitButton;
	
	@FindBy(xpath="//a//span[contains(.,'Dashboard')]") private WebElement DashboardText;
	
	@FindBy(xpath="//p[contains(.,'No Employees are on Leave Today')]") private WebElement text;
	
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	
	public void open() {
		String url = ConfigManager.get(ConfigProperties.BASE_URL);
	    driver.get(url);
	    wait.waitForPageLoad();
	    wait.visible(usernameField); // Ensure username field is visible
	    log.info("Opened: {}", url);
    }
	
	public void enterLoginDetails(String username, String password) {
		wait.visible(usernameField);
		usernameField.sendKeys(username);
		passwordField.sendKeys(password);
		
	}
	
	public void login() {
		submitButton.click();
	}
	
	public boolean dashboardIsDiplayed() {
	 wait.visible(DashboardText);
	 return DashboardText.isDisplayed();
	
	}
	
	public void pageScrolling() {
		js.executeScript("arguments[0].scrollIntoView(true);",text);
	}
	
	public boolean textVisible() {
		
		return text.isDisplayed();
		
	}
	
	
}
