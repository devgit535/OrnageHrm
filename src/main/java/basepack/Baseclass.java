package basepack;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public class Baseclass {
	
 public static  WebDriver driver;
 public static Properties pro;
 
	@BeforeClass
	public void beforeClass() throws IOException   {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\dell\\eclipse-workspace\\OrangeHrm_EUD\\MyBrowser\\chromedriver.exe");
		  driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 FileInputStream flat=new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\OrangeHrm_EUD\\src\\data\\java\\datapack\\Flatfile");
		  pro = new Properties();
		  pro.load(flat);
		
		 
	}
	
	@AfterMethod
	public void afterMethod() {
		
		driver.close();	
		}



}
