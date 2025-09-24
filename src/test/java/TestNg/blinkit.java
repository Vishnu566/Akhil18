package TestNg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class blinkit {
	@Parameters("browser")
	@Test(groups = "smoke")
	public void flipkarttest(String BROWSER) throws InterruptedException
	{
		WebDriver driver =null;
		if(BROWSER.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		else
		{
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.blinkit.com/");
		//.System.out.println("flipkart");
		Reporter.log("blinkit", true);
		Thread.sleep(3000);
		driver.quit();
	}
}