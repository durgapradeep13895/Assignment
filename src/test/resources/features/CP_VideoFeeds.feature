#Author: Durga Pradeep Nasaka

@CP_VideoFeeds @CP_TC2
Feature: Validate Video Feeds under New & Features

  @CP_validate_video_tc2 @AssesmentRegression
  Scenario: Verify the count of video feeds under news & features and also verify Number of video feeds olderthan or equal to three days
  	Given User launches CP application
  	When User Close the popup
		When User hovers on menu item
    And User clicks on New and Features
    Then Total number of video feeds should be captured
    And Number of video feeds older than or equal to three days should be captured
