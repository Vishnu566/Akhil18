package BaseClassUtility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	@BeforeSuite
	public void bs()
	{
		System.out.println("Bs-connect with the database");
	}
	@AfterSuite
	public void as() {
		System.out.println("As-Dssconnect with the database");
	}
	@BeforeTest
	public void bt()
	{
		System.out.println("Bt-Configuring parallel exe");
	}
	@AfterTest
	public void at()
	{
		System.out.println("At-close parallel exe");
	}
	@BeforeClass
	public void bc()
	{
		System.out.println("Bc-Launch the browser");
	}
	@AfterClass
	public void ac()
	{
		System.out.println("Ac-Quit the browser");
	}
	@BeforeMethod
	public void bm() {
		System.out.println("Bm-Login");
	}
	@AfterMethod
	public void am()
	{
		System.out.println("Am-logout");
	}
}
