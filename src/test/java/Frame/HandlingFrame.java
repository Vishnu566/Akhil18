package Frame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class HandlingFrame {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 
	 driver.get("https://www.zomato.com/india");
	 
	 driver.findElement(By.linkText("Log in")).click();
	 
	 driver.switchTo().frame("auth-login-ui");
	 Thread.sleep(3000);

	 
	 driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("7995185566");
	 Thread.sleep(3000);
	 
	 driver.findElement(By.xpath("//h2[text()='Login']/following-sibling::i")).click();
	 Thread.sleep(3000);
	 
	 
	  WebElement reviews = driver.findElement(By.xpath("//h1"));
		 Thread.sleep(3000);

	  
	  
	  System.out.println(reviews.getText());
	  
	  
	  driver.quit();
	 
	 
	 }

}
