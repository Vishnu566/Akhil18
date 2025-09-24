package ListenersUtility;

import org.testng.IRetryAnalyzer;
import org.testng.annotations;

public class RetryAnalyser implements IRetryAnalyzer {
	
	int max =5;
	int count = 0;
	
	@override
	public boolean retry(ITestResult result)
	{
		if (count < max)
		{
			count++;
			return true;
			
		}
		
		return false;
	}

}
