package stepDefinitions;

import businesslayer.DP1SlidesBL;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class DP1Slides {

    private final DP1SlidesBL dp1SlidesBL;

    public DP1Slides() {

        dp1SlidesBL = new DP1SlidesBL();
    }
    
    @Given("User launches DP1 application")
    public void user_launches_dp1_application() {

        dp1SlidesBL.launchApplication();
    }

    @Then("Total number of slides should be captured")
    public void total_number_of_slides_should_be_captured() {

        dp1SlidesBL.captureSlideCount();
    }

    @Then("Title of each slide should match expected test data")
    public void title_of_each_slide_should_match_expected_test_data() {

        dp1SlidesBL.validateSlideTitles();
    }

    @Then("Duration of each slide should match expected duration")
    public void duration_of_each_slide_should_match_expected_duration() {

        dp1SlidesBL.validateSlideDuration();
    }
}