package com.PlaywrightGmailImportantMailNotifier.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/com/PlaywrightGmailImportantMailNotifier/features",
	    glue = {
	        "com.PlaywrightGmailImportantMailNotifier.stepdefinitions",
	        "com.PlaywrightGmailImportantMailNotifier.hooks"
	    },
	    plugin = {
	        "pretty",
	        "html:target/cucumber-report.html"
	    }
	)
public class TestRunner extends AbstractTestNGCucumberTests {

}
