package hooks;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import businesslayer.DP1SlidesBL;
import config.ConfigManager;
import driver.DriverFactory;
import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utilities.LoggerManager;

public class CucumberHooks {
	private static final Logger LOGGER =LoggerManager.getLogger(DP1SlidesBL.class);

    @Before
    public void setUp(Scenario scenario) {


    	LOGGER.info("Starting Scenario : {}",scenario.getName());
        String browser = System.getProperty("browser", ConfigManager.get("browser"));
        WebDriver driver = new DriverFactory().createDriver(browser);
        DriverManager.setDriver(driver);
        System.out.println("Driver Created Successfully");
        System.out.println("Started scenario: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {

    	LOGGER.info("Completed Scenario : {}",scenario.getName());

    	WebDriver driver = DriverManager.getDriver();

        if (scenario.isFailed() && driver != null) {
            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }

        if (driver != null) {
            driver.quit();
            DriverManager.unload();
        }
        System.out.println("Completed scenario: " + scenario.getName());
    }
}
