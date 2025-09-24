package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativePath {
  public static void main(String[] args) throws InterruptedException {
	  //launch the browser
	  WebDriver driver = new ChromeDriver();
	  //Navigate to the url
	  driver.get("file:///C:/Users/sarik/OneDrive/Desktop/sample%20login%20web%20page.html");
	  Thread.sleep(3000);
	  //Identify username TextField
	  driver.findElement(By.xpath("//input[1]")).sendKeys("selenium");
	  Thread.sleep(3000);
	  
	  //Identify password textfield
        driver.findElement(By.xpath("//input[2]")).sendKeys("abc123");
	  Thread.sleep(3000);
	  
	  //Identify forgotten password link
	  driver.findElement(By.xpath("//a")).click();
	  Thread.sleep(3000);
	  
	  //Close the browser
	  driver.quit();
	  
	  
  }
}
