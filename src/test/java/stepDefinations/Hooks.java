package stepDefinations;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import base.BaseTest;
import factory.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	private final BaseTest base;

	public Hooks(BaseTest base) {
		this.base = base;
	}

	/**
	 * Before each scenario: create a new browser instance
	 */
	@Before
	public void setUp() {
		// You can pass browser via system property (e.g., mvn test -Dbrowser=firefox)
		String browser = System.getProperty("browser", "chrome");
		WebDriver driver = WebDriverFactory.createDriver(browser);
		base.driver = driver; // store driver in Base for all step files
		base.initWait(); // initialize WebDriverWait
	}
	
	@AfterStep
	public void afterStep(Scenario scenario) {
//	    if (scenario.isFailed()) {
	        WebDriver driver = WebDriverFactory.getDriver();
	        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

	        // Attach to scenario — Extent adapter will handle saving automatically
	        scenario.attach(screenshot, "image/png", scenario.getName());
//	    }
	}


	/**
	 * After each scenario: quit the browser
	 * 
	 * @throws IOException
	 */
	@After
	public void tearDown(Scenario scenario) throws IOException {
		WebDriverFactory.quitDriver(); // closes driver and removes ThreadLocal reference
	}

}
