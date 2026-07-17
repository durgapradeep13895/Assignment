package pages;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import config.ConfigManager;

public class DP1HomePage extends BasePage {


    @FindBy(xpath = "//button[@data-testid='content-hero-navigation-button']")
    private List<WebElement> slides;

    @FindBy(xpath = "//button[@data-testid='content-hero-navigation-button']//div[contains(@class,'TileHeroStories_tileHeroStoriesButtonTitle__')]")
    private List<WebElement> slideTitles;
    
    @FindBy(xpath = "//button[@aria-selected='true']//div[contains(@class,'TileHeroStories_tileHeroStoriesButtonTitle__')]")
    private WebElement aria_selected_title;
    
    @FindBy(xpath = "//button[@aria-selected='true']")
    private WebElement aria_selected;

    public void launchApplication() {
		driver.get(ConfigManager.get("devrived_product_1"));
	}

    public int getSlidesCount() {
        return getElementCount(slides);
    }

    public List<String> getSlideTitles() {
        List<String> titles =new ArrayList<>();
        for(WebElement slideTitle : slideTitles) {
            titles.add(getText(slideTitle));
        }
        return titles;
    }
    

	public int captureCurrentSlideDuration() {
	    String activeTitle = getText(aria_selected_title);
	    long startTime = System.currentTimeMillis();
	    while (true) {
	        String currentActiveTitle = getText(aria_selected_title);
	        if (!currentActiveTitle.equals(activeTitle)) {
	            break;
	        }
	    }
	    long endTime = System.currentTimeMillis();
	    return (int)((endTime - startTime)/1000);
	}
	
	public Map<String, Integer> getSlideTitleAndDuration() {
	    Map<String, Integer> slideData = new LinkedHashMap<>();
	    for (int i = 0; i < getSlidesCount(); i++) {
	        String activeTitle = getText(aria_selected_title);      
	        int duration = captureCurrentSlideDuration();

	        slideData.put(activeTitle,duration);
	    }
	    return slideData;
	}
}