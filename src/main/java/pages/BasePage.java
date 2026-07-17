package pages;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import config.ConfigManager;
import driver.DriverManager;

public abstract class BasePage {

	protected WebDriver driver;

	protected BasePage() {
		this.driver = DriverManager.getDriver();
		System.out.println("BasePage Driver = " + driver);
		PageFactory.initElements(driver, this);
	}

	protected void waitForElementVisible(WebElement element) {
		new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(ConfigManager.get("explicitWait"))))
				.until(ExpectedConditions.visibilityOf(element));
	}

	protected void click(WebElement element) {
		waitForElementVisible(element);
		element.click();
	}

	protected void enterText(WebElement element, String value) {
		waitForElementVisible(element);
		element.clear();
		element.sendKeys(value);
	}

	protected void hover(WebElement element) {
		waitForElementVisible(element);
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}

	protected void switchToNewTab() {
		String currentWindow = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		for (String window : windows) {
			if (!window.equals(currentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}

	protected String getText(WebElement element) {
		waitForElementVisible(element);
		String text = element.getText();
		if (text == null || text.isEmpty()) {
			text = element.getAttribute("textContent");
		}
		return text.trim();
	}

	protected int getElementCount(List<WebElement> elements) {
		return elements.size();
	}
	
	protected boolean isDisplayed(WebElement element) {
		return element.isDisplayed();
	}
	
	protected String getAttribute(WebElement element, String attributeName) {
	    waitForElementVisible(element);
	    return element.getAttribute(attributeName);
	}

}
