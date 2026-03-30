package tests;

import base.BaseTest;
import base.DriverManager;
import listeners.RetryAnalyzer;
import listeners.RetryListener;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class test extends BaseTest {
	LoginPage loginPage;
	HomePage homePage;
	final String baseUrl = System.getProperty("baseUrl");

	@Test(groups = "smoke", retryAnalyzer = RetryAnalyzer.class)
	public void loginTest(){
		DriverManager.getDriver().get(baseUrl);
		loginPage = new LoginPage();
		loginPage.enterUserName("practice");
		loginPage.enterPassword("SuperSecretPassword!");
		loginPage.clickOnLogin();

		homePage = new HomePage();
		homePage.verifySuccessfulLogin();
	}
}