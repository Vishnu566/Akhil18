package TestingUsingHelpAttributes;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class DisableTheListScripts {



	@Test(enabled = true)
	
	public void login()
	{
		System.out.println("login");
		
		
		
		}
	
	
	  @Test(enabled = true)
		public void register()
		{
			System.out.println("register");
			
			
}
	  @Test(enabled = false)
		public void create()
		{
			System.out.println("create");
			
	  
}
}

	  
