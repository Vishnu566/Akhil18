package searchcontextmethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

    public class UsingLinkTextLocator
    {
	 public static void main(String[]args) throws InterruptedException
	 {
		   
		   WebDriver driver = new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.get("https://facebook.com/");
		   driver.findElement(By.LinkText("Forgotten Password")).click();
		   
		   }
		   driver.quit();

}
}
