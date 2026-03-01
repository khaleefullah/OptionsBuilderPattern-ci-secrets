	package core;
	
	import org.openqa.selenium.Capabilities;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.*;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.edge.EdgeOptions;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.firefox.FirefoxOptions;
	import org.openqa.selenium.remote.RemoteWebDriver;
	import java.net.URL;
	
	import config.Config;
	import io.github.bonigarcia.wdm.WebDriverManager;
	
	public class DriverManager {
	
		public static ChromeOptions buildChromeOptions(boolean headless) {
	
			ChromeOptions chromeOptions = new ChromeOptions();
	
			if (headless) {
				chromeOptions.addArguments("--headless=new");
			}
			return chromeOptions;
		}
	
		public static FirefoxOptions buildFirefoxOptions(boolean headless) {
	
			FirefoxOptions firefoxOptions = new FirefoxOptions();
	
			if (headless) {
				firefoxOptions.addArguments("--headless=new");
			}
			return firefoxOptions;
		}
	
		public static EdgeOptions buildEdgeOptions(boolean headless) {
	
			EdgeOptions edgeOptions = new EdgeOptions();
	
			if (headless) {
				edgeOptions.addArguments("--headless=new");
			}
	
			return edgeOptions;
		}
	
		public static WebDriver createRemoteWebDriver(Capabilities options) {
	
			try {
				return new RemoteWebDriver(new URL(Config.getGridUrl()), options);
			} catch (Exception e) {
				throw new IllegalArgumentException("Remote driver not created");
			}
		}
	
		public static WebDriver createDriver() {
	
			String browser = Config.getBrowser();
			boolean headless = Config.isHeadless();
			String executionMode = Config.getExecutionMode();
	
			switch (browser) {
			case "chrome":
	
				if ("remote".equalsIgnoreCase(executionMode)) {
					return createRemoteWebDriver(buildChromeOptions(headless));
				}
	
				WebDriverManager.chromedriver().setup();
				return new ChromeDriver(buildChromeOptions(headless));
	
			case "firefox":
	
				if ("remote".equalsIgnoreCase(executionMode)) {
					return createRemoteWebDriver(buildFirefoxOptions(headless));
				}
	
				WebDriverManager.firefoxdriver().setup();
				return new FirefoxDriver(buildFirefoxOptions(headless));
	
			case "edge":
	
				if ("remote".equalsIgnoreCase(executionMode)) {
					return createRemoteWebDriver(buildEdgeOptions(headless));
				}
	
				WebDriverManager.edgedriver().setup();
				return new EdgeDriver(buildEdgeOptions(headless));
	
			default:
				throw new IllegalArgumentException("Invalid browser passed");
			}
		}
	}
