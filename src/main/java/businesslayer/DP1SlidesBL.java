package businesslayer;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import pages.DP1HomePage;
import utilities.GetJsonTestData;

import org.apache.logging.log4j.Logger;
import utilities.LoggerManager;


public class DP1SlidesBL {

	private static final Logger LOGGER =LoggerManager.getLogger(DP1SlidesBL.class);
    private final DP1HomePage dp1HomePage;
    private List<String> actualTitles;
    private Map<String, Integer> actualDurations;
    public DP1SlidesBL() {
        dp1HomePage = new DP1HomePage();
    }
    
    public void launchApplication() {
    	LOGGER.info("Launching Application with DP1 url");
    	dp1HomePage.launchApplication();
	}

    public void captureSlideCount() {

    	LOGGER.info("Capturing slide count");
        int count = dp1HomePage.getSlidesCount();
        LOGGER.info("Total Slides : {}",count);

    }

    public void validateSlideTitles() {
    	LOGGER.info("getting Slide titles from UI");
        actualTitles = dp1HomePage.getSlideTitles();
        LOGGER.info("getting Expected Titles from JsonData");
        Map<String,Integer> expectedTitlesAndDurations = GetJsonTestData.getExpectedSlideData();
        for(int i = 0 ; i < expectedTitlesAndDurations.size() ;i++) {
        	LOGGER.info("validating Expected vs Actual Slide titles");
        	 Assert.assertTrue(expectedTitlesAndDurations.containsKey(actualTitles.get(i)));
        }
    }

    public void validateSlideDuration() {
    	LOGGER.info("getting Slide Durations from UI");
        actualDurations = dp1HomePage.getSlideTitleAndDuration();
        LOGGER.info("getting Expected duration from JsonData");
        Map<String,Integer> expectedTitlesAndDurations = GetJsonTestData.getExpectedSlideData();
        LOGGER.info("Parsing Map object to validate or to use assertions");
        for (Map.Entry<String, Integer> expectedEntry : expectedTitlesAndDurations.entrySet()) {
            String slideTitle = expectedEntry.getKey();
            int expectedDuration = expectedEntry.getValue();
            int actualDuration = actualDurations.get(slideTitle);
            LOGGER.info("Asserting Duration");
            Assert.assertTrue(actualDuration <= expectedDuration);
        }
    }
}