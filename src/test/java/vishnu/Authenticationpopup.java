package vishnu;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Authenticationpopup {
	
	public static void main(String[] args) throws InterruptedException
	{
WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoapps.qspiders.com/ui/auth?sublist=0");
		
		
		Thread.sleep(3000);
		
		driver.quit();
	}
}

