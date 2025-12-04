package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseTest;

public class LoginPage {

    private WebDriver driver;

    // Constructor receives driver from Base
    public LoginPage(BaseTest base) {
        this.driver = base.driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "username")
    public WebElement usernameField;

    @FindBy(id = "password")
    public WebElement passwordField;

    @FindBy(xpath = "//button[@id='login']")
    public WebElement loginButton;

    @FindBy(css = "input[type='checkbox']")
    public WebElement rememberMeCheckbox;
}
