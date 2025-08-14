package com.makemytrip.tests.stepdefinitions;

import com.makemytrip.pages.HomePage;
import com.makemytrip.pages.SearchResultsPage;
import com.makemytrip.utils.SeleniumUtils;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlightSearchSteps {
    WebDriver driver;
    HomePage homePage;
    SearchResultsPage resultsPage;

    @Given("I am on the MakeMyTrip homepage")
    public void i_am_on_the_makemytrip_homepage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.makemytrip.com/");
        homePage = new HomePage(driver);
        resultsPage = new SearchResultsPage(driver);
    }

    @When("I click on Flights tab")
    public void i_click_on_flights_tab() {
        SeleniumUtils.waitForElementVisible(driver, homePage.flightsTab, 10);
        SeleniumUtils.performActionClick(driver, homePage.flightsTab);
    }

    @When("I select Round Trip")
    public void i_select_round_trip() {
        SeleniumUtils.waitForElementVisible(driver, homePage.roundTripOption, 10);
        SeleniumUtils.performActionClick(driver, homePage.roundTripOption);
    }

    // ... Implement other steps as needed

    @Then("I print SpiceJet flight details")
    public void i_print_spicejet_flight_details() {
        System.out.println(resultsPage.getSpiceJetFlightDetails());
        SeleniumUtils.captureScreenshot(driver, "spicejet_bdd");
        driver.quit();
    }

    @Then("I print first available Indigo flight details")
    public void i_print_first_available_indigo_flight_details() {
        System.out.println(resultsPage.getIndigoNonStopFlightDetails());
        SeleniumUtils.captureScreenshot(driver, "indigo_bdd");
        driver.quit();
    }

    @Then("I print first available AkasaAir flight details")
    public void i_print_first_available_akasaair_flight_details() {
        System.out.println(resultsPage.getAkasaAirFlightDetails());
        SeleniumUtils.captureScreenshot(driver, "akasaair_bdd");
        driver.quit();
    }
}
