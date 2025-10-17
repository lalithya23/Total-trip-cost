

    
 Feature: Calculate Trip Cost and Cruise Details

 Scenario: Extract hotel and cruise info for Nairobi trip
    Given I navigate to the Nairobi vacation rentals page
    When I search for 4-person homes in Nairobi from tomorrow for 5 nights
    When I apply filter for elevator or lift access
    When I sort the listings by highest traveler rating
  	 
    Then I extract top 3 holiday homes with total and per-night charges
    And I continue to Cruises and select Royal Caribbean
    Then I search for cruises and switch to the results tab
    Then I extract languages offered on the cruise
    And I display passengers, crew and launch year

