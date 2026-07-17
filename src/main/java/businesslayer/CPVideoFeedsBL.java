package businesslayer;

import java.util.List;

import org.apache.logging.log4j.Logger;

import pages.CPHomePage;
import pages.CPVideoFeedsPage;
import utilities.LoggerManager;

public class CPVideoFeedsBL {

	private static final Logger LOGGER =LoggerManager.getLogger(DP1SlidesBL.class);
    private CPHomePage homePage;
    private CPVideoFeedsPage videoFeedsPage;

    public CPVideoFeedsBL() {

    	homePage = new CPHomePage();
        videoFeedsPage = new CPVideoFeedsPage();
    }

    public void hoverOnMenuItem() {
    	LOGGER.info("Launching Application with CP url");
    	homePage.hoverOnThreeDotsMenuItem();
    }

    public void clickOnNewAndFeatures() {
    	LOGGER.info("Clicking on NewsAndFeaturesMenu");
    	homePage.clickOnNewsAndFeaturesMenu();
    }

    public void captureTotalVideoFeeds() {
    	LOGGER.info("Clicking on NewsAndFeaturesMenu");
        int totalFeeds = videoFeedsPage.printTheCountofVideos();
        System.out.println("Total Video Feeds : "+ totalFeeds);
        LOGGER.info("Total Video Feeds : {}",totalFeeds);
    }

    public void captureVideoFeedsOlderThanThreeDays() {
    	LOGGER.info("Storing all the Feeds which are older than or equal to 3 days");
        List<String> FeedsOlderThanThreeDayscount = videoFeedsPage.getFeedsOlderThanThreeDays();
        System.out.println("Feeds >= 3 Days : "+ FeedsOlderThanThreeDayscount.size());
        LOGGER.info("Feeds >= 3 Days : {}",FeedsOlderThanThreeDayscount.size());
    }
}
