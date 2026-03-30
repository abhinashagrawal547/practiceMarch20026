package Utility;

import base.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtility {
	public static WebElement waitForVisibility(By locator){
		WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
		return wait.ignoring(StaleElementReferenceException.class).
			until(ExpectedConditions.elementToBeClickable(locator));
	}
}