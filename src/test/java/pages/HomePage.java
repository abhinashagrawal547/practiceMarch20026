package pages;

import base.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class HomePage {
	By loginSuccessful = By.id("flash");

	public void verifySuccessfulLogin(){
		// Wait for the success message to appear
		WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(loginSuccessful));

		String actualMessage = DriverManager.getDriver().findElement(loginSuccessful).getText();
		Assert.assertEquals(actualMessage, "You logged into a secure area!", "Login message is incorrect");
	}
}
