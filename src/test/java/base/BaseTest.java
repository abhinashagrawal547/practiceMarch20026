package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class BaseTest {
	String projectRoot = System.getProperty("user.dir");

	@BeforeMethod
	public void setUp() {
		WebDriver driver = DriverFactory.createDriver();
		DriverManager.setDriver(driver);
	}

	@AfterMethod
	public void tearDown(){
		// Step 4: Quit and remove from ThreadLocal
		DriverManager.removeDriver();
	}

	@BeforeSuite
	public void setupAllure() throws IOException {
		//create allure result if it does not exist
		Files.createDirectories(Paths.get(projectRoot + "/target/allure-results"));
		// Copy categories.json
		Files.copy(
				Paths.get(projectRoot + "/target/test-classes/categories.json"),
				Paths.get(projectRoot + "/target/allure-results/categories.json"),
				StandardCopyOption.REPLACE_EXISTING
		);
	}
}