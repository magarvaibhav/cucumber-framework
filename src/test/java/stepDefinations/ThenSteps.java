package stepDefinations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.en.Then;
import utils.ElementHelper;

public class ThenSteps {

	private final BaseTest base;
    private ElementHelper elementHelper;

	public ThenSteps(BaseTest base) {
		this.base = base;
        this.elementHelper = new ElementHelper(base);   // Pass Base to PageFactory
	}

	@Then("I expect that element {string} is displayed")
	public void iExpectElementIsDisplayed(String elementKey) {
		 By locator = elementHelper.getElement(elementKey);
		 WebElement webElement = base.wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		 Assert.assertTrue(webElement.isDisplayed(), "Expected element '" + elementKey + "' to be displayed");
	}
}
