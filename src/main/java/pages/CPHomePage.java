package pages;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import config.ConfigManager;

public class CPHomePage extends BasePage {

	@FindBy(xpath = "//span[text()='Shop']")
	WebElement shopMenu;

	@FindBy(xpath = "//div[contains(@class,'hover:cursor-pointer')]")
	WebElement popUpClose;

	@FindBy(xpath = "//a[text()='Men']")
	WebElement mens;

	@FindBy(xpath = "//span[text()='Jackets']//..//preceding-sibling::div")
	WebElement select_jackets_radiobutton;

	@FindBy(xpath = "//div[@class='product-card-title']//a")
	List<WebElement> Product_names;
	
	@FindBy(xpath = "(//button[@class='aspire-button pagination-item unstyled' and @aria-label = 'next page'])[1]")
	WebElement pagination_nextpage;
	
	@FindBy(xpath = "//button[@aria-label='Nav Item Button']")
	WebElement threedots_menu_item;
	
	@FindBy(xpath = "(//a[@title='News & Features'])[1]")
	WebElement news_features_menu;


	public void launchApplication() {
		driver.get(ConfigManager.get("core_product_base_url"));
	}
	
	public void closeThePopUp() {
		click(popUpClose);
	}

	public void clickonShopMenu() {
		click(shopMenu);
		switchToNewTab();
	}

	public void selectMensMenu() {
		click(mens);
	}

	public void selectJacketsRadioButton() {
		click(select_jackets_radiobutton);
	}

	public List<String> getPrices(int i) {
		List<String> prices = new ArrayList<String>();
		//Commented because Testcase1 is not working
		/*try {
			String salePrice = driver.findElement(By.xpath(
					".//span[contains(@class,'price primary')]//span[contains(@class,'money-value')][" + i + "]"))
					.getText();
			prices.add(salePrice);
		} catch (Exception e) {
			String regularPrice = driver.findElement(By.xpath(".//span[contains(@class,'money-value')][" + i + "]"))
					.getText();
			prices.add(regularPrice);
		}
		String Strikedoutprice = driver
				.findElement(By.xpath("(//span[@class='suffix prediscountprice']//preceding-sibling::span)[" + i + "]"))
				.getText();
		prices.remove(Strikedoutprice);*/
		return prices;
	}

	public String getJacketNames(WebElement productNames) {
		String name = getText(productNames);
		return name;
	}

	public void storeJacketNamesandPricesInMap() {
		int counter=1;
		Map<String, String> name_prices = new LinkedHashMap<String, String>();
		while(pagination_nextpage.isDisplayed()) {
				for(WebElement names : Product_names) {
					name_prices.put(getText(names),getPrices(counter).get(0));
				}
				counter++;
			}
	}

	
	public void hoverOnThreeDotsMenuItem() {
		hover(threedots_menu_item);
	}
	
	public void clickOnNewsAndFeaturesMenu() {
		click(news_features_menu);
	}

}
