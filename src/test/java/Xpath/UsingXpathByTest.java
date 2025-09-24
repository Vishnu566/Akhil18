package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByTest 
{
public static void main(String[] args) throws InterruptedException
{
	//launching the browser
	WebDriver driver = new ChromeDriver();
	//maximizing the window
	driver.manage().window().maximize();
	//navigate to an application
	driver.get("https://www.facebook.com/");
	Thread.sleep(3000);
	
	//identify header and print the text
	WebElement header = driver.findElement(By.xpath("//h2"));
	System.out.println(header.getText());
	
	
	//identify un TF using xpath by attribute and pass the text
 driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]")).sendKeys("selenium");
//identify pswd TF using xpath by attribute and pass the text
driver.findElement(By.xpath("//input[@type-testid='password']")).sendKeys("abc123");
//identify login button  using xpath by text and click on it
driver.findElement(By.xpath("//button[.='Log in']")).click();

Thread.sleep(3000);

//close the browser
  driver.quit();
}
}
