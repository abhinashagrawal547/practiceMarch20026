package listeners;

import Utility.ScreenshotUtil;
import org.testng.*;

public class TestListener implements ITestListener {
	@Override
	public void onTestFailure(ITestResult res){
		String testName = res.getName();
		ScreenshotUtil.capture(testName);
	}

	@Override
	public void onTestSuccess(ITestResult result){
		// Log the test retries
//		if(result.wasRetried()) {
//			System.out.println(" FLAKY test found. " + result.getName() + " passed after retry ");
//		}
	}
}