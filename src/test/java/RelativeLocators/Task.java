package RelativeLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task
{

	public static void main(String[] args) throws InterruptedException {
		//launching the browser
		WebDriver driver = new ChromeDriver();
		//maximizing the window
		driver.manage().window().maximize();
		
		//navigating to the browser
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(10000);
		// navigating to radio button
		driver.findElement(By.xpath("//section[text()='Radio Button']")).click();
		Thread.sleep(2000);
		//find and select on upi radio button
		driver.findElement(By.xpath("//input[@type=\"radio\"]")).click();
		Thread.sleep(2000);
		//find and select on office delivery
		driver.findElement(By.xpath("//input[@id=\"willing_a\"]")).click();
		Thread.sleep(2000);
		//click on continue button
		driver.findElement(By.xpath("//button[contains(@id,\"btn\")]")).click();
		Thread.sleep(2000);
		//Selecting whatsapp checkbox
		driver.findElement(By.xpath("//input[@id='domain_a']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='mode_b']" )).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='mode_f']")).click();
		Thread.sleep(2000);
		// click on continue button
		driver.findElement(By.xpath("//input[contains(@value,'C')]")).click();
		Thread.sleep(3000);
		//click on
		driver.findElement(By.xpath("//input[@id=\"tog\"]/..")).click();
		Thread.sleep(2000);
		//click on place order
		driver.findElement(By.xpath("//button[@id=\"togglers\"]")).click();
		Thread.sleep(2000);
		driver.quit();
		
		
	}


}
