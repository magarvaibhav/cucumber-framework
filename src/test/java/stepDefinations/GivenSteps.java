package stepDefinations;

import base.BaseTest;
import io.cucumber.java.en.Given;
import pages.LoginPage;

public class GivenSteps {

	private final BaseTest base;
    private LoginPage loginPage;

	public GivenSteps(BaseTest base) {
		this.base = base;
        this.loginPage = new LoginPage(base);   // Pass Base to PageFactory
	}

	@Given("I navigate to {string}")
	public void iNavigateTo(String url) {
		base.driver.get(url);
	}
}
