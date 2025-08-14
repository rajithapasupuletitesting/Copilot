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
import java.io.FileInputStream;
import java.util.Properties;

public class FlightSearchKeywordDrivenTest {
    WebDriver driver;
    HomePage homePage;
    SearchResultsPage resultsPage;
    Properties keywords = new Properties();

    @BeforeMethod
    public void setUp() throws Exception {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.makemytrip.com/");
        homePage = new HomePage(driver);
        resultsPage = new SearchResultsPage(driver);
        keywords.load(new FileInputStream("src/test/resources/keywords/flight_keywords.properties"));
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

    @Test
    public void testKeywordDrivenFlightSearch() {
        if (keywords.getProperty("clickFlightsTab").equals("Y")) {
            SeleniumUtils.waitForElementVisible(driver, homePage.flightsTab, 10);
            SeleniumUtils.performActionClick(driver, homePage.flightsTab);
        }
        if (keywords.getProperty("selectRoundTrip").equals("Y")) {
            handleOverlaysAndPopups();
            SeleniumUtils.waitForElementVisible(driver, homePage.roundTripOption, 15);
            SeleniumUtils.performActionClick(driver, homePage.roundTripOption);
        }
        // ... Add more keyword checks and actions
        // ... Click Search
        // ... Print flight details as per keyword
        SeleniumUtils.captureScreenshot(driver, "keyword_flight_search");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
