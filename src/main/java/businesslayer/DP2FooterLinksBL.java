package businesslayer;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.Logger;

import pages.DP2HomePage;
import utilities.CSVUtils;
import utilities.LoggerManager;

public class DP2FooterLinksBL {
	
	private static final Logger LOGGER =LoggerManager.getLogger(DP1SlidesBL.class);
    private DP2HomePage dp2HomePage;
    private List<String> footerLinks;
    public DP2FooterLinksBL() {
        dp2HomePage = new DP2HomePage();
    }

    public void launchApplication() {
    	LOGGER.info("Launching Application with DP2 url");
    	dp2HomePage.launchApplication();
	}

    public void collectFooterLinks() {
    	LOGGER.info("getting the footer links from UI");
        footerLinks = dp2HomePage.getFooterLinks();
        LOGGER.info("Total Footer Links : {}",footerLinks.size());
        System.out.println("Total Footer Links : "+ footerLinks.size());
    }

    public void exportLinksToCSV() {
    	LOGGER.info("Copying all the footerlinks to Excel file");
        CSVUtils.writeFooterLinks(footerLinks,"target/FooterLinks.csv");
    }

    public void identifyDuplicateLinks() {
    	LOGGER.info("Finding Duplicates using HashSet");
        Set<String> uniqueLinks =new HashSet<>(footerLinks);
        int duplicateCount =footerLinks.size()- uniqueLinks.size();
        System.out.println("Duplicate Links : "+ duplicateCount);
        LOGGER.info("Total Duplicate Links : {}",duplicateCount);
    }
}
