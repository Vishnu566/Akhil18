package NameUsingSelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingUsingDropDownFetch {
private static WebElement[] list;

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
	s.selectByVisibleText("Amazon devices");
	Thread.sleep(30000);
	//get selected  options
	List<WebElement> ele = s.getAllSelectedOptions();
	for(WebElement  ele : list) {
		System.out.println("Selected Options : "+ ele.getText());
	}
	//Fetch the first selected option
	System.out.println("First selected option:"+s.getFirstSelectedOPtion)
	   Thread.sleep(30000);
	}
	driver.quit();
	
	
	
	
}
}
