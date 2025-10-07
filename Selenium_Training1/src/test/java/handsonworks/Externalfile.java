package handsonworks;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Externalfile {
  
	

	public static void main(String[] args) throws IOException {
		System.setProperty("Webdriver.chrome.driver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		
		FileInputStream fis=new FileInputStream("/Selenium_Training1/src/test/java/handsonworks/DDT/properties_example.properties");
		Properties n=new Properties();
		n.load(fis);
		//String main_page_url = p.getProperty("main_page_url");

		//System.out.println(main_page_url);
		//System.out.println(p.getProperty("main_page_url"));
		ChromeDriver driver=new ChromeDriver();
//		driver.get("https://www.google.com");
		//driver.get(main_page_url);	
     
	
	}

}
