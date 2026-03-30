package logger;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Properties;

public class logToReport implements ISuiteListener {
	@Override
	public void onStart(ISuite suite) {
		// @BeforeSuite equivalent for listeners
		try {
			Properties props = new Properties();
			props.setProperty("Base.URL", System.getProperty("baseUrl", "not-set"));
			props.setProperty("Browser",  System.getProperty("browser", "not-set"));
			props.setProperty("Profile",  System.getProperty("profile", "unknown"));

			File file = new File("target/allure-results/environment.properties");
			file.getParentFile().mkdirs();
			props.store(new FileOutputStream(file), "Test Environment");

			System.out.println(">>>>>> File written to: " + file.getAbsolutePath());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onFinish(ISuite suite) {}
}