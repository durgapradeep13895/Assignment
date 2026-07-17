package stepDefinitions;

import businesslayer.DP2FooterLinksBL;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;


public class DP2FooterLinks {

    private DP2FooterLinksBL dp2FooterLinksBL;
  
    

    public DP2FooterLinks() {
        dp2FooterLinksBL = new DP2FooterLinksBL();

    }

    @Given("User launches DP2 application")
    public void user_launches_dp2_application() {
    	dp2FooterLinksBL.launchApplication();
    }
    
    @When("All footer hyperlinks should be collected")
    public void all_footer_hyperlinks_should_be_collected() {

        dp2FooterLinksBL.collectFooterLinks();
    }

    @When("Footer hyperlinks should be exported to CSV file")
    public void footer_hyperlinks_should_be_exported_to_csv_file() {

        dp2FooterLinksBL.exportLinksToCSV();
    }

    @When("Duplicate hyperlinks should be identified")
    public void duplicate_hyperlinks_should_be_identified() {

        dp2FooterLinksBL.identifyDuplicateLinks();
    }
}

