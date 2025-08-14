package com.makemytrip.tests;

import com.makemytrip.pages.HomePage;
import com.makemytrip.pages.SearchResultsPage;
import com.makemytrip.utils.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FlightSearchHybridTest {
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
            // Wait for and close login popup if present
            WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
            WebElement closeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".loginModal.displayBlock .modalClose")));
            if (closeBtn.isDisplayed()) {
                closeBtn.click();
            }
        } catch (Exception ignored) {}
        try {
            // Click somewhere to remove overlays (e.g., body)
            WebElement body = driver.findElement(By.tagName("body"));
            body.click();
        } catch (Exception ignored) {}
    }

    @Test
    public void testHybridFlightSearch() {
        // Data-driven + keyword-driven logic can be combined here
        // Wait for Flights tab to be visible and click using Actions
        SeleniumUtils.waitForElementVisible(driver, homePage.flightsTab, 10);
        SeleniumUtils.performActionClick(driver, homePage.flightsTab);
        handleOverlaysAndPopups();
        SeleniumUtils.waitForElementVisible(driver, homePage.roundTripOption, 15);
        SeleniumUtils.performActionClick(driver, homePage.roundTripOption);
        // ... Data-driven: read from Excel/CSV
        // ... Keyword-driven: check keywords
        // ... Click Search (simulate multi-window if needed)
        // SeleniumUtils.switchToNewWindow(driver); // Example usage
        // ... Print flight details
        // Capture screenshot after search
        SeleniumUtils.captureScreenshot(driver, "hybrid_flight_search");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
