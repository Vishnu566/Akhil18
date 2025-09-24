package task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class trail {


	public static void main(String[] args) throws InterruptedException 
	
	{

	//launch the browser	
		WebDriver driver=new ChromeDriver();
	//maximize the browser	
		driver.manage().window().maximize();
	//implicit wait	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//navigate to application
		driver.get("https://demo.guru99.com/test/drag_drop.html");
	//creating obj for actions	
		Actions act =new Actions(driver);
	
		WebElement bk = driver.findElement(By.id("credit2"));
		WebElement bk1 = driver.findElement(By.id("bank"));
		WebElement dd = driver.findElement(By.id("fourth"));
		WebElement dd1 = driver.findElement(By.id("amt7"));
	    WebElement c = driver.findElement(By.id("credit1"));
	     WebElement c1 = driver.findElement(By.id("loan")); 
	         WebElement a = driver.findElement(By.id("amt8"));
		      act.dragAndDrop(bk, bk1).perform();
		      act.dragAndDrop(dd, dd1).perform();
		      act.dragAndDrop(c,c1 ).perform();
		      act.dragAndDrop(dd, a).perform();
		      driver.findElement(By.id("equal")).click();
		      Thread.sleep(3000);
		     System.out.println(bk.getText());
		    
		     System.out.println(dd.getText());
		  
		     System.out.println(c.getText());
		
		     System.out.println(a.getText());
		     System.out.println( driver.findElement(By.id("equal")).getText());
	//close the browser 
		     driver.quit();
	}
}