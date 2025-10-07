package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Keyboard {

	public static void main(String[] args) throws InterruptedException {
	           System.setProperty("Webdriver.driver.Chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
	           WebDriver driver=new ChromeDriver();
	           driver.get("https://www.dream11.com/");
	           driver.manage().window().maximize();
	           Thread.sleep(2000);
	           driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("8956237841");
	           driver.findElement(By.id("regUser")).click();
	           driver.quit();

	}

}