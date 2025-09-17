package com.bdd.steps;

import org.testng.Assert;

//import org.openqa.selenium.WebDriver;

import com.bdd.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	
	private final LoginPage loginPage = new LoginPage();

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage.open();
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        loginPage.enterLoginDetails(username,password);
        loginPage.login();
    }
    
    @Given("I am on the home page")
    public void i_am_on_the_home_page() {
        Assert.assertTrue(loginPage.dashboardIsDiplayed(), "the dashboard is still not displaying");
    }

    @When("I scroll the page")
    public void i_scroll_the_page() {
        loginPage.pageScrolling();
    }

    @Then("the text should be visible")
    public void the_text_should_be_visible() {
        loginPage.textVisible();
    }
}
