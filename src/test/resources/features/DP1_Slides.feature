@DP1_Slides @DP1_TC3
Feature: Validate Ticket Slides

@DP1_Slide_TC3 @AssesmentRegression
Scenario: Validate slide count title and duration
Given User launches DP1 application
Then Total number of slides should be captured
And Title of each slide should match expected test data
And Duration of each slide should match expected duration


