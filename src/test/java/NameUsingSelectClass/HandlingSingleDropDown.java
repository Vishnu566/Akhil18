package NameUsingSelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingSingleDropDown {
public static void main(String[] args) throws InterruptedException
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	
	//identify dropdown
	WebElement dd = driver.findElement(By.id("searchDropdownBox"));
	
	//Create an obj of select class
	Select s=new Select(dd);
	
	//Select the option with index
	s.selectByIndex(7);
	
	Thread.sleep(3000);
	
	//Select option by value
	s.selectByValue("search-alias=dvd");
	
	Thread.sleep(3000);
	
	
	//Select option by using Visible text
	s.selectByVisibleText("Video Games");
	Thread.sleep(30000);
	driver.quit();
	
	
	
	
}
}
