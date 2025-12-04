package stepDefinations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BaseTest;
import io.cucumber.java.en.When;
import utils.ElementHelper;

public class WhenSteps {

	private final BaseTest base;
    private ElementHelper elementHelper;

	public WhenSteps(BaseTest base) {
		this.base = base;
        this.elementHelper = new ElementHelper(base);   // Pass Base to PageFactory
	}

	@When("I enter {string} into the field {string}")
	public void iEnterIntoField(String value, String fieldName) {
		By locator = this.elementHelper.getElement(fieldName);
		WebElement field = this.base.wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		field.clear();
		field.sendKeys(value);
	}

	@When("I click on the element {string}")
	public void iClickOnElement(String elementName) {
		By locator = this.elementHelper.getElement(elementName);
		this.base.wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}
}
