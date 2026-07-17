package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import config.ConfigManager;

public class DP2HomePage extends BasePage{
	
	
	@FindBy(xpath = "//li[@data-testid='footer-list-item']//a")
	private List<WebElement> footerLinks;
	
	public void launchApplication() {
		driver.get(ConfigManager.get("devrived_product_2"));
	}
	
	public List<String> getFooterLinks(){
		List<String> result = new ArrayList<String>();
		for(WebElement hrefattributte : footerLinks) {
			result.add(getAttribute(hrefattributte,"href"));
		}
		return result;
		
	}
	
}
