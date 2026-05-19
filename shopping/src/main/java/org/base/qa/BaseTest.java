package org.base.qa;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

	public static WebDriver driver;
	public static Properties prop;
	
	public BaseTest()throws IOException{
		FileInputStream Fs = new FileInputStream("D:\\Testing\\shopping\\application.properties");
		prop = new Properties();
		prop.load(Fs);
		
	}
	public void start() {
		String bws = prop.getProperty("browser");
		
		if(bws.equals("chrome"));{
			
			driver = new ChromeDriver();
		
			driver.get(prop.getProperty("url"));
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	}
		
		
	}
}
