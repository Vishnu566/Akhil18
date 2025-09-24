package ListenerUtilization;

import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;


public class RetryAnalyserTest {
@Test(retryAnalyzer = RetryAnalyser)
   
   
   public void retry()
   {
	 System.out.println("Test");
	 Assert.fail();
   }
}
