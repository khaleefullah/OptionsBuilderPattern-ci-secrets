package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.Config;
import core.DriverFactory;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void setup() {
		DriverFactory.initDriver();
		driver = DriverFactory.getDriver();
		driver.get(Config.getBaseUrl());
	}

	@AfterMethod
	public void teardown() {
		DriverFactory.quitDriver();
	}
}
