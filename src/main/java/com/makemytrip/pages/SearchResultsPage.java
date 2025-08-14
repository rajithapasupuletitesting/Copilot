package com.makemytrip.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultsPage {
    WebDriver driver;

    @FindBy(xpath = "//div[contains(text(),'SpiceJet')]")
    public WebElement spiceJetFlight;

    @FindBy(xpath = "//div[contains(text(),'IndiGo') and contains(text(),'Non Stop')]")
    public WebElement indigoNonStopFlight;

    @FindBy(xpath = "//div[contains(text(),'Akasa Air')]")
    public WebElement akasaAirFlight;

    // ...existing code...

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getSpiceJetFlightDetails() {
        return spiceJetFlight.getText();
    }

    public String getIndigoNonStopFlightDetails() {
        return indigoNonStopFlight.getText();
    }

    public String getAkasaAirFlightDetails() {
        return akasaAirFlight.getText();
    }
}
