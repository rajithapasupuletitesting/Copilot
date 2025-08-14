package com.makemytrip.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    WebDriver driver;

    @FindBy(xpath = "//li[@data-cy='menu_Flights']")
    public WebElement flightsTab;

    @FindBy(xpath = "//li[@data-cy='roundTrip']")
    public WebElement roundTripOption;

    // ... Add more elements for From, To, Dates, Traveller, etc.

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickFlightsTab() {
        flightsTab.click();
    }

    public void selectRoundTrip() {
        roundTripOption.click();
    }

    // ... Add methods for other actions
}
