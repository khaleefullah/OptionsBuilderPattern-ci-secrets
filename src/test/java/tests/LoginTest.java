package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import config.Config;
import pages.LoginPage;
import pages.SecurePage;

public class LoginTest extends BaseTest {

	@Test
	public void loginTest() {

		LoginPage loginPage = new LoginPage(driver);
		SecurePage securePage = loginPage.enterUsername(Config.getUsername()).enterPassword(Config.getPassword())
				.clickLoginBtn();
		String message = securePage.getSuccessMessage();
		Assert.assertTrue(message.contains("You logged into a secure area!"));
	}
}
