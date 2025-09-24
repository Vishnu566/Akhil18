package searchcontextmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorLocator 
 {
public static void main(String[] args) throws InterruptedException
{
//launching the browser
	WebDriver driver = new ChromeDriver();
	//maximizing the window
	driver.manage().window().maximize();
	//navigate to an application
	driver.get("https://demowebshop.tricentis.com/");
	//Identify the search text field and pass the text
	driver.findElement(By.cssSelector("input[name=\"q\"]")).sendKeys("mobile");
	Thread.sleep(3000);
	
	//Identify search btn and click it
	driver.findElement(By.cssSelector("input[type='submit']")).click();
	
	Thread.sleep(3000);
	
	//close the browser
	driver.quit();	

}
}