Feature: MakeMyTrip Flight Search

  Scenario: Print a SpiceJet flight details
    Given I am on the MakeMyTrip homepage
    When I click on Flights tab
    And I select Round Trip
    And I select From and To
    And I select Departure and Return date
    And I select Traveller class
    And I click Search button
    Then I print SpiceJet flight details

  Scenario: Print a Indigo Non Stop flight details
    Given I am on the MakeMyTrip homepage
    When I click on Flights tab
    And I select Round Trip
    And I select From and To
    And I select Departure and Return date
    And I select Traveller class
    And I click Search button
    And I select Onward Journey as "Non Stop"
    And I select Return Journey as "Non Stop"
    Then I print first available Indigo flight details

  Scenario: Print a AkasaAir flight details for fare type Senior Citizen
    Given I am on the MakeMyTrip homepage
    When I click on Flights tab
    And I select Round Trip
    And I select From and To
    And I select Departure and Return date
    And I select Traveller class
    And I click Search button
    And I select Fare Type as "Senior Citizen"
    And I click Search button
    Then I print first available AkasaAir flight details
