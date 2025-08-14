package com.makemytrip.tests;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/FlightSearch.feature",
        glue = "com.makemytrip.tests.stepdefinitions",
        plugin = {"pretty", "html:target/cucumber-reports.html"}
)
public class FlightSearchBDDTest extends AbstractTestNGCucumberTests {
}
