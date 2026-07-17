package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CPVideoFeedsPage extends BasePage {
	
	
	@FindBy(xpath = "//div[@data-testid='post-duration']//preceding-sibling::time//span")
	List<WebElement> total_number_of_videoFeeds;
	
	public int  printTheCountofVideos() {
		return getElementCount(total_number_of_videoFeeds);
	}
	
	public List<String> storeThePostDurationInList(){
		List<String> result = new ArrayList<String>();
		for(WebElement duration : total_number_of_videoFeeds) {
			result.add(getText(duration));
		}
		return result;
	}
	
	public List<String> getFeedsOlderThanThreeDays() {
		List<String> feedAges = storeThePostDurationInList();
		List<String> threedaysoldfeed = new ArrayList<String>();
		for (String age : feedAges) {
		    if (age.endsWith("d")) {
		        int days = Integer.parseInt(
		                age.replace("d", ""));
		        if (days >= 3) {
		        	threedaysoldfeed.add(age);
		        }
		    }
		}
		return threedaysoldfeed;
	}
	
}
