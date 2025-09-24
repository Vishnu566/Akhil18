package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFile {
	
	public static void main(String[] args) throws IOException
	
	{
		
		FileInputStream fis = new FileInputStream("./src/test/resources/data.properties");
		
		Properties prop = new Properties();
		
		prop.load(fis);
		
		
		String data = prop.getProperty("url");
		String username = prop.getProperty("username");
		String pswd = prop.getProperty("pswd");
		String timeout = prop.getProperty("timeout");

		
		
		
		System.out.println(data);
		System.out.println(username);
		System.out.println(pswd);
		System.out.println(timeout);
		
		
		
		
	}
	
	

}
