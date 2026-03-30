package Utility;

import base.DriverManager;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class OtherUtilities {
	public static void scrollToTheElement(WebElement elem){
		JavascriptExecutor jse = (JavascriptExecutor) DriverManager.getDriver();
		jse.executeScript("arguments[0].scrollIntoView(true);", elem);
	}

	// Scroll to element center with additional buffer to avoid overlays
	public static void scrollToElementCenter(WebElement elem){
		JavascriptExecutor jse = (JavascriptExecutor) DriverManager.getDriver();
		jse.executeScript("arguments[0].scrollIntoView(true); window.scrollBy(0, -100);", elem);
	}

	// Click element using JavaScript (bypasses visibility checks for overlays)
	public static void clickUsingJavaScript(WebElement elem){
		JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
		js.executeScript("arguments[0].click();", elem);
	}

	// Click with retry logic to handle ad overlays and other interceptors
	public static void clickWithRetry(WebElement elem, int maxRetries){
		int retryCount = 0;

		while(retryCount < maxRetries){
			try {
				elem.click();
				return; // Success
			} catch(ElementClickInterceptedException e){
				// If regular click fails due to overlay, use JavaScript click
				System.out.println("Regular click blocked, using JavaScript click...");
				clickUsingJavaScript(elem);
				return; // JavaScript click succeeded
			} catch(Exception e){
				retryCount++;
				if(retryCount < maxRetries){
					System.out.println("Click intercepted (attempt " + retryCount + "/" + maxRetries + "). Retrying...");
				} else {
					System.out.println("Failed to click element after " + maxRetries + " attempts");
					throw new RuntimeException(e);
				}
			}
		}
	}
}