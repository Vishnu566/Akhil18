package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePath {
  public static void main(String[] args) throws InterruptedException {
	  //launch the browser
	  WebDriver driver = new ChromeDriver();
	  //Navigate to the url
	  driver.get("file:///C:/Users/sarik/OneDrive/Desktop/sample%20login%20web%20page.html");
	  Thread.sleep(3000);
	  //Identify username TextField
	  WebElement un = driver.findElement(By.xpath("./html/body/input[1]"));
	  un.sendKeys("selenium");
	  Thread.sleep(3000);
	  
	  //Identify password textfield
	  WebElement pswd = driver.findElement(By.xpath("./html/body/input[2]"));
	  pswd.sendKeys("abc123");
	  Thread.sleep(3000);
	  
	  //Identify forgotten password link
	  driver.findElement(By.xpath("./html/body/a")).click();
	  Thread.sleep(3000);
	  driver.quit();
	  
	  
  }
}
