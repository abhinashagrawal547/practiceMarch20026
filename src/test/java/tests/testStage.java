package tests;

import base.BaseTest;
import base.DriverManager;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class testStage extends BaseTest {
	LoginPage loginPage;
	HomePage homePage;
	static int value = 0;
	final String baseUrl = System.getProperty("baseUrl");

	@Test(groups = "smoke")
	public void loginTest() throws InterruptedException {
		DriverManager.getDriver().get(baseUrl);
		loginPage = new LoginPage();
		loginPage.enterUserName("practice");
		loginPage.enterPassword("SuperSecretPassword!");
		loginPage.clickOnLogin();

		homePage = new HomePage();
		homePage.verifySuccessfulLogin();
	}


	@Test(groups = "smoke")
	public void openGoogle() throws InterruptedException {
		DriverManager.getDriver().get("https://www.google.com");
	}

	@Test(groups = "smoke")
	public void openFlipkart() throws InterruptedException {
		DriverManager.getDriver().get("https://www.flipkart.com/");
	}

	@Test(groups = "smoke")
	public void openWalmart() throws InterruptedException {
		DriverManager.getDriver().get("https://www.walmart.com/");
	}

	@Test(groups = "smoke")
	public void openAmazon() throws InterruptedException {
		DriverManager.getDriver().get("https://www.amazon.com/");
	}
}