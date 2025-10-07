package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task3 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\\\Softwares\\\\chromedriver-win64\\\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.findElement(By.id("Email")).sendKeys("sriman123@gmail.com");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("sriman");
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		Thread.sleep(5000);

	}

}
