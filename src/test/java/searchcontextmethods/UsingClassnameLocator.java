package searchcontextmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

    public class UsingClassnameLocator
    {
	 public static void main(String[]args) throws InterruptedException
	 {
		   //launch the browser
		   WebDriver driver = new ChromeDriver();
		   //maximizing the window
		   driver.manage().window().maximize();
		   //Navigate to an appln
		   driver.get("https://www.facebook.com/");
		   //Identify username TF and pass the text
		   driver.findElement(By.className("_55r1")).sendKeys("selenium");
		      Thread.sleep(3000);
		   //Identify email TF and pass the text
		   driver.findElement(By.className("_9npi")).sendKeys("abc2123");
	      Thread.sleep(3000);
		   //Identify the login button and click on it
		   driver.findElement(By.className("_6lth")).click();
		   Thread.sleep(3000);
		   //close the browser
		   driver.quit();

}
}
