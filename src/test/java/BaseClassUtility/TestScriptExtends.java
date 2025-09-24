package BaseClassUtility;
import org.testng.annotations.Test;

import baseclassutilization.BaseClass;

public class TestScriptExtends extends BaseClass {
	@Test
	public void create()
	{
		System.out.println("Create Test");
	}
	@Test
	public void modify()
	{
		System.out.println("Modify Test");
	}

}