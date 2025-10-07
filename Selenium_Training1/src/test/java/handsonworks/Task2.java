package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\\\Softwares\\\\chromedriver-win64\\\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/register");
		driver.findElement(By.name("FirstName")).sendKeys("Sri");
		driver.findElement(By.id("gender-male")).click();
		Thread.sleep(5000);
		driver.quit();
	}

}
