package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class task{
	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fis=new FileInputStream("/src/test/resources/test.properties");
		//create property file
		Properties prop=new Properties();
		//load the java object into prop
		prop.load(fis);
		//store them in a object
		String Data = prop.getProperty("url");
		String un = prop.getProperty("username");
		String pwd = prop.getProperty("pwd");
		String timeouts = prop.getProperty("timeouts");
		int num=Integer.parseInt(timeouts);
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
		//navigate to application
		driver.get(Data);
		Thread.sleep(3000);

		//find out username felid
		driver.findElement(By.id("email")).sendKeys(un);
		Thread.sleep(3000);

		//find the pwd and enter
		driver.findElement(By.id("pass")).sendKeys(pwd);
		Thread.sleep(3000);

		//find out login button and cick on it
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}