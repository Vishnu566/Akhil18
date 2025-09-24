package vishnu;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AnkaRao {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		
		Thread.sleep(3000);
		
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		
		driver.findElement(By.id("username")).sendKeys("Vishnu@gmail.com");
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("password")).sendKeys("Vishnu123");
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("submitButton")).click();
		
		Thread.sleep(3000);
		
		driver.switchTo().defaultContent();
		
		WebElement cb=driver.findElement(By.xpath("//span[text()='Write a script to handle frames in web page?']"));
		
		System.out.println(cb.getText());
		
		Thread.sleep(3000);
		
		driver.quit();
		
		

	}

}