package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	private By username = By.cssSelector("#username");
	private By password = By.cssSelector("#password");
	private By loginBtn = By.cssSelector("button[type='submit']");

	public LoginPage enterUsername(String uName) {
		waitAndType(username, uName);
		return this;
	}

	public LoginPage enterPassword(String pwd) {
		waitAndType(password, pwd);
		return this;
	}

	public SecurePage clickLoginBtn() {
		waitAndClick(loginBtn);
		return new SecurePage(driver);
	}

}
