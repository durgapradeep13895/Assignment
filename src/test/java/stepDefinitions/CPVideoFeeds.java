package stepDefinitions;

import businesslayer.CPVideoFeedsBL;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CPVideoFeeds {

    private CPVideoFeedsBL cpVideoFeedsBL;

    public CPVideoFeeds() {
        cpVideoFeedsBL = new CPVideoFeedsBL();
    }

    @When("User hovers on menu item")
    public void user_hovers_on_menu_item() {

        cpVideoFeedsBL.hoverOnMenuItem();
    }

    @When("User clicks on New and Features")
    public void user_clicks_on_new_and_features() {

        cpVideoFeedsBL.clickOnNewAndFeatures();
    }

    @Then("Total number of video feeds should be captured")
    public void total_number_of_video_feeds_should_be_captured() {

        cpVideoFeedsBL.captureTotalVideoFeeds();
    }

    @Then("Number of video feeds older than or equal to three days should be captured")
    public void number_of_video_feeds_older_than_or_equal_to_three_days_should_be_captured() {

        cpVideoFeedsBL.captureVideoFeedsOlderThanThreeDays();
    }

}

