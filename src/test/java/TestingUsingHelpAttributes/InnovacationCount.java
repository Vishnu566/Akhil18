package TestingUsingHelpAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;
public class InnovacationCount {


	@Test(priority = 2, invocationCount = 3)
	
	public void login()
	{
		System.out.println("login");
		
		
		
		}
	
	
	  @Test(priority = 1, invocationCount = 5)
		public void register()
		{
			System.out.println("register");
			
			
}
	  @Test(priority = 0 ,invocationCount = 6)
		public void create()
		{
			System.out.println("create");
			
	  
}
}

	  
