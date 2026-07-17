#Author: Durga Pradeep Nasaka
@DP2_FooterLinks @DP2_TC4
Feature: Validate Footer Hyperlinks

@DP2_Footerlinks_tc4 @AssesmentRegression
Scenario: Validate slide count title and duration
Given User launches DP1 application
When All footer hyperlinks should be collected
And Footer hyperlinks should be exported to CSV file
And Duplicate hyperlinks should be identified

