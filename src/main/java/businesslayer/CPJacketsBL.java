package businesslayer;

import org.apache.logging.log4j.Logger;

import pages.CPHomePage;
import utilities.LoggerManager;

public class CPJacketsBL {
	private static final Logger LOGGER =LoggerManager.getLogger(DP1SlidesBL.class);
	private final CPHomePage homePage;

	public CPJacketsBL() {
		homePage = new CPHomePage();
	}

	public void launchApplication() {
		LOGGER.info("Launching Application with CP url");
		homePage.launchApplication();
	}
	
	public void clickonShopMenu() {
		LOGGER.info("Clicking on ShopMenu");
		homePage.clickonShopMenu();
	}
	
	public void closeThePopUp() {
		LOGGER.info("closing the popup");
		homePage.closeThePopUp();
	}
	
	public void selectMensMenu() {
		LOGGER.info("Selecting mens menu");
		homePage.selectMensMenu();
	}
	public void selectJacketsRadioButton() {
		LOGGER.info("Selecting the jacket checkbox");
		homePage.selectJacketsRadioButton();
	}
	
	public void storeNamesandJacketPrices() {
		LOGGER.info("Storing Jacket Names and Prices in HashMap");
		homePage.storeJacketNamesandPricesInMap();
	}

}
