package test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Demo
{


	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait stmt
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//navigate to application
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		//identify the dropdown
		WebElement d = driver.findElement(By.id("select-multiple-native"));
		//create object for select class
		Select s=new Select(d);
		//select by index
		s.selectByIndex(7);
		Thread.sleep(3000);
	
		//select by value
		s.selectByValue("White Gold Plated Princess");
		Thread.sleep(3000);
		//select by visible text
		s.selectByVisibleText("SanDisk SSD PLUS 1TB...");
		Thread.sleep(3000);
		//get all options
		List<WebElement> ele = s.getOptions();
		for(WebElement ss:ele) {
		System.out.println(ss.getText());
		Thread.sleep(3000);
		}
		//selected options only
		List<WebElement> el = s.getAllSelectedOptions();
		for(WebElement t:el) {
			System.out.println("options:"+t.getText());
			Thread.sleep(3000);
			
		}
		//fecth first selected options
		System.out.println("first selected option:"+s.getFirstSelectedOption());
		//fetch it is mutiple dd or not
		System.out.println("is multiple: "+ s.isMultiple());
		
		driver.quit();
	}
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
