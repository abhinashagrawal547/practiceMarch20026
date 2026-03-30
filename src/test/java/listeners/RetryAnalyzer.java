package listeners;

import io.qameta.allure.Allure;
import io.qameta.allure.model.StatusDetails;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
	int count = 0 ;
	int maxRetry = 2;

	@Override
	public boolean retry(ITestResult result){
		if(count < maxRetry) {
			count++;
			// Log every failure with attempt number
			Allure.getLifecycle().updateTestCase(testResult -> testResult.setStatusDetails(
				new StatusDetails().setFlaky(true)
				.setMessage("Failed in previous time = "+ (count-1) + " retry attempt "+ count
						+ " out of total," + maxRetry)
			));
			return true;
		}
		return false;
	}
}