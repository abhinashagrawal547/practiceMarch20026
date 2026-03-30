package Utility;

import base.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {
	public static void capture(String testName){
		WebDriver driver = DriverManager.getDriver();

		try {
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			LocalDateTime currentDateTime = LocalDateTime.now();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("ddMMYYYYHHmmss");
			String cdt = currentDateTime.format(dtf);
			String fileName = "ScreenshotsDir\\Screenshots "+    testName + cdt +".png";
			FileUtils.copyFile(src, new File(fileName));
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}
