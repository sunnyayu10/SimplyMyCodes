package com.bdd.runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/features",
	    glue = {"com.bdd.steps", "com.bdd.hooks"},
	    plugin = {
	      "pretty",
	      "html:target/cucumber-report.html",
	      "json:target/cucumber.json"
	    },
	    monochrome = true
	    // Use -Dcucumber.filter.tags="@Smoke" to select tags
	)
	public class TestRunner extends AbstractTestNGCucumberTests {

	    @Override
	    @DataProvider(parallel = false) // set true for scenario-level parallel
	    public Object[][] scenarios() {
	        return super.scenarios();
	    }
}



