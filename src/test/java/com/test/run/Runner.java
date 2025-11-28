package com.test.run;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "./src/main/resources/Login.feature", // Path to your feature files
glue = "com.cucumber.bdd.login", // Path to your step definition package
plugin = { "json:target/cucumber.json" }, // Reporting plugins
monochrome = true // Readable console output
)
public class Runner extends AbstractTestNGCucumberTests {

@Override
@DataProvider(parallel = true) // Optional: For parallel execution of scenarios
public Object[][] scenarios() {
return super.scenarios();
}
}






