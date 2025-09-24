package Xpath;

   import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class UsingXpathByContains 
	{
	public static void main(String[] args) throws InterruptedException
	{
		//launching the browser
		WebDriver driver = new ChromeDriver();
		//maximizing the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		
		//identify forgotten password link click on it
		//Using xpath by contains -->Using attribute
     driver.findElement(By.xpath("//a[contains(text(),'Fo')]")).click();

		
		//identify Tf and pass the phno
		//Using xpath by contains -->Using attribute
     driver.findElement(By.xpath("//input[contains(@placeholder,'Email a')]")).sendKeys("7995185566");
		//identify search btn and click on it
	 driver.findElement(By.xpath("//button[contains(@id,'id')]")).click();
	Thread.sleep(3000);

	//close the browser
	  driver.quit();
	}
	}
