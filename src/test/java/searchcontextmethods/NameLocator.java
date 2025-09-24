package searchcontextmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLocator {
	 public static void main(String[]args) throws InterruptedException
	   {
		   //launch the browser
		   WebDriver driver = new ChromeDriver();
		   //maximizing the window
		   driver.manage().window().maximize();
		   //Navigate to an appln
		   driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		   Thread.sleep(10000);
		   //Identify username TF and pass the text
		   driver.findElement(By.name("name")).sendKeys("selenium");
		      Thread.sleep(3000);
		   //Identify email TF and pass the text
		   driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
	      Thread.sleep(3000);
		   //Identify the password tf and pass the text
		   driver.findElement(By.name("password")).sendKeys("Abc123");
		   Thread.sleep(3000);
		   //close the browser
		   driver.quit();

}
}
private static WebDriver driver