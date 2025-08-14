package com.makemytrip.tests;

import com.makemytrip.pages.HomePage;
import com.makemytrip.pages.SearchResultsPage;
import com.makemytrip.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FlightSearchModularTest {
    WebDriver driver;
    HomePage homePage;
    SearchResultsPage resultsPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.makemytrip.com/");
        homePage = new HomePage(driver);
        resultsPage = new SearchResultsPage(driver);
    }

    @Test
    public void testModularFlightSearch() {
        // Modular: break steps into reusable methods
        SeleniumUtils.waitForElementVisible(driver, homePage.flightsTab, 10);
        SeleniumUtils.performActionClick(driver, homePage.flightsTab);
        SeleniumUtils.waitForElementVisible(driver, homePage.roundTripOption, 10);
        SeleniumUtils.performActionClick(driver, homePage.roundTripOption);
        // ... Call modular methods for each step
        // ... Click Search
        // ... Print flight details
        SeleniumUtils.captureScreenshot(driver, "modular_flight_search");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
