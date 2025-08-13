package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilityclasses.WaitUtil;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "usernameField")
	private WebElement userName;

	@FindBy(id = "passwordField")
	private WebElement password;

	@FindBy(xpath = "//button[text()='Login']")
	private WebElement clickOnButton;

	public void enterCredential(String username, String pass) {
		WaitUtil.waitForElementVisibility(driver, userName, 2);
		userName.sendKeys(username);
		password.sendKeys(pass);
	}

	public void clickLoginBtn() {

		clickOnButton.click();
	}

}
