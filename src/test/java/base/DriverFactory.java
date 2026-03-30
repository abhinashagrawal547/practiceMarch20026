package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {

		public static WebDriver createDriver() {
			WebDriver driver = null;
			String browser = System.getProperty("browser", "chrome");
			boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

			try {
				switch (browser.toLowerCase()) {
					case "chrome":
						ChromeOptions co = new ChromeOptions();
						if (headless) {
							co.addArguments("--headless");
							co.addArguments("--no-sandbox");
							co.addArguments("--disable-dev-shm-usage");
						}
						co.addArguments("--window-size=1920,1080");
						driver = new ChromeDriver(co);
						break;


					case "firefox":
						FirefoxOptions fo = new FirefoxOptions();
						if (headless) fo.addArguments("--headless");
						driver = new FirefoxDriver(fo);
						break;

					case "edge":
						EdgeOptions eo = new EdgeOptions();
						if (headless) eo.addArguments("--headless");
						driver = new EdgeDriver(eo);
						break;

					case "grid-chrome":
						ChromeOptions opt = new ChromeOptions();
						driver = new RemoteWebDriver(new URL("http://localhost:4444"), opt);
						break;

					case "grid-firefox":
							FirefoxOptions ffOpt = new FirefoxOptions();
							driver = new RemoteWebDriver(new URL("http://localhost:44444"), ffOpt);

					break;

				default:
					throw new RuntimeException("browser not supported " + browser);
			}
		}catch (MalformedURLException e) {
			throw new RuntimeException(e);
		}

		return driver;
	}
}
