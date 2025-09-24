package Actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOveringAndScrollBar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an appln
		driver.get("https://www.amazon.in/");

		WebElement prime = driver.findElement(By.id("nav-link-amazonprime"));
    //create object for action
	Actions act=new Actions(driver);	
     act.moveToElement(prime).perform();
     driver.findElement(By.id("pin-flyout-cta-button")).click();
       Thread.sleep(3000);
       
       act.scrollByAmount(0, 3000).perform();
       act.scrollToElement(driver.findElement(By.xpath("//span[text()='India']"))).perform();
       
       driver.quit();
       
       
       
	}

}
https://demo.guru99.com/test/drag_drop.html
