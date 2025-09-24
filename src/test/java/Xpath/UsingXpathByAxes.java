package Xpath;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes 
{

 
	public static void main(String[] args) throws InterruptedException 
	{
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the application
		driver.manage().window().maximize();
		// navigate to application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		//identify search tf and pass the text
		driver.findElement(By.name("q")).sendKeys("mobile" +Keys.ENTER);

		//identify dynamic element using ancestor and descendent axes
		WebElement price = driver.findElement(By.xpath("//div[text()='REDMI A3X (Olive Green, 128 GB)']/ancestor::div[@class='yKfJKb row']/descendant::div[@class=\"Nx9bqj_4b5DiR\"]"));
		
		System.out.println(price.getText());
		Thread.sleep(3000);
		driver.quit();
	}
}
