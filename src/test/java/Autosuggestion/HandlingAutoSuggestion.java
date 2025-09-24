package Autosuggestion;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingAutoSuggestion
{


	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait stmt
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to application
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("sel");
		
		Thread.sleep(3000);

	List<WebElement> sugg = (List<WebElement>) driver.findElement(By.xpath("//span[contains(text(),'sel')]"));
		for (WebElement ele : sugg)
		{
			System.out.println(ele.getText());
		}
		
			Thread.sleep(3000);
			
		
		driver.quit();
	}
}