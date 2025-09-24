package searchcontextmethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

    public class UsingTagnameLocator
    {
	 public static void main(String[]args) throws InterruptedException
	 {
		   //launch the browser
		   WebDriver driver = new ChromeDriver();
		   //maximizing the window
		   driver.manage().window().maximize();
		   //Navigate to an appln
		   driver.get("https://demowebshop.tricentis.com/");
		   Thread.sleep(2000);
		   List<WebElement> links =  driver.findElements(By.tagName("a"));
		   for(WebElement ele:links)
		   {
			   System.out.println(ele.getText());
		   }
		   driver.quit();

}
}
