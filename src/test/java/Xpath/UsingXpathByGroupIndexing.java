package Xpath;

	   import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class UsingXpathByGroupIndexing {

		public static void main(String[] args) throws InterruptedException
		{
			//launching the browser
			WebDriver driver = new ChromeDriver();
			//maximizing the window
			driver.manage().window().maximize();
			//navigate to an application
			driver.get("https://www.facebook.com/");
			
			
			//identify UN TF using group indexing
	     driver.findElement(By.xpath("//input)[3]")).sendKeys("selenium");

			
			//identify pwsd Tf using group indexing
	     driver.findElement(By.xpath("(//input)[4]")).sendKeys("abc123");
			//identify login  btn and click on it
		 driver.findElement(By.xpath("//button")).click();
		Thread.sleep(3000);

		//close the browser
		  driver.quit();
		}
		}

