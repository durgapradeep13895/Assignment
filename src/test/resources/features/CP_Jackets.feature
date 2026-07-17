#Author: Durga Pradeep Nasaka

@CP_Jackets
Feature: Capture Mens Jackets Details

  @CP_Jackets_tc1 @AssesmentRegression
  Scenario: Extract Jacket details from Mens category and save it in text file
  	Given User launches CP application
  	When User Close the popup
    And User navigates to Shop men
    And User selects Mens category
    When user selects jackets radio button
    And User retrieves all Jackets titles and prices from all paginated pages
    And Jacket information should be written into a text file
    And Generated text file should be attached to execution report


