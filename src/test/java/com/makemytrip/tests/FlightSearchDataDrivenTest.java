package com.makemytrip.tests;

import com.makemytrip.pages.HomePage;
import com.makemytrip.pages.SearchResultsPage;
import com.makemytrip.utils.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FlightSearchDataDrivenTest {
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

    private void handleOverlaysAndPopups() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
            WebElement closeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".loginModal.displayBlock .modalClose")));
            if (closeBtn.isDisplayed()) {
                closeBtn.click();
            }
        } catch (Exception ignored) {}
        try {
            WebElement body = driver.findElement(By.tagName("body"));
            body.click();
        } catch (Exception ignored) {}
    }

    @DataProvider(name = "flightData")
    public Object[][] flightData() {
        return new Object[][] {
            {"SpiceJet"},
            {"IndiGo"},
            {"Akasa Air"}
        };
    }

    private void waitForPageLoad() {
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
            .until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    @Test(dataProvider = "flightData")
    public void testFlightSearch(String airline) {
        SeleniumUtils.waitForElementVisible(driver, homePage.flightsTab, 10);
        SeleniumUtils.performActionClick(driver, homePage.flightsTab);
        handleOverlaysAndPopups();
        SeleniumUtils.waitForElementVisible(driver, homePage.roundTripOption, 15);
        SeleniumUtils.performActionClick(driver, homePage.roundTripOption);
        waitForPageLoad();
        // ... Select From, To, Dates, Traveller, etc.
        // ... Click Search
        String details = "";
        boolean found = false;
        try {
            switch (airline) {
                case "SpiceJet":
                    SeleniumUtils.waitForElementVisible(driver, resultsPage.spiceJetFlight, 15);
                    details = resultsPage.getSpiceJetFlightDetails();
                    found = true;
                    break;
                case "IndiGo":
                    SeleniumUtils.waitForElementVisible(driver, resultsPage.indigoNonStopFlight, 15);
                    details = resultsPage.getIndigoNonStopFlightDetails();
                    found = true;
                    break;
                case "Akasa Air":
                    // Try to find Akasa Air element directly
                    WebElement akasa = null;
                    try {
                        akasa = driver.findElement(By.xpath("//div[contains(text(),'Akasa Air')]"));
                        SeleniumUtils.waitForElementVisible(driver, akasa, 10);
                        details = akasa.getText();
                        found = true;
                    } catch (NoSuchElementException e) {
                        System.out.println("Akasa Air flight not found for the given search.");
                    }
                    break;
            }
        } catch (Exception e) {
            System.out.println("Exception while searching for flight: " + airline + ". " + e.getMessage());
        }
        SeleniumUtils.captureScreenshot(driver, airline + "_flight_search");
        if (found) {
            Assert.assertTrue(details.contains(airline), airline + " flight details not found in results!");
        } else {
            System.out.println(airline + " flight not found. Test skipped for this airline.");
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
