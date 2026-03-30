package pages;

import Utility.OtherUtilities;
import Utility.WaitUtility;
import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage {
	By username = By.id("username");
	By password = By.id("password");
	By loginBtn = By.id("submit-login");

	public void enterUserName(String user){
		WaitUtility.waitForVisibility(username).sendKeys(user);
	}

	public void enterPassword(String pass){
		WaitUtility.waitForVisibility(password).sendKeys(pass);
	}

	public void clickOnLogin(){
		WebElement loginButton = DriverManager.getDriver().findElement(loginBtn);
		OtherUtilities.scrollToTheElement(loginButton);
		WaitUtility.waitForVisibility(loginBtn);
		OtherUtilities.clickWithRetry(loginButton, 3);
	}
}