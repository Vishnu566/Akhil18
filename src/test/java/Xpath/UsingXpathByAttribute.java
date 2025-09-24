package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAttribute {
public static void main(String[] args) throws InterruptedException
{
	//launching the browser
	WebDriver driver = new ChromeDriver();
	//maximizing the window
	driver.manage().window().maximize();
	//navigate to an application
	driver.get("https://www.facebook.com/");
	Thread.sleep(3000);
	
	//identify un tf and pass the text
	driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]")).click();
	
	//identify pswd tf and pass the text
	driver.findElement(By.xpath("//input[@type='']")).click();

}
}
