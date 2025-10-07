package SeleniumTraining1.Selenium_Training1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Maintwiz {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://salesdemo.maintwiz.in/");
		driver.manage().window().maximize();
		//login page
		driver.findElement(By.id("login-username")).sendKeys("Subburaj");
		driver.findElement(By.id("login-password")).sendKeys("Maintwiz@24");
		driver.findElement(By.xpath("//span[text()='Login']")).click();
		Thread.sleep(4000);
		//before click assets
		driver.findElement(By.xpath("//span[text()='Assets']")).click();
		//after click assets and click equipment add button
		Thread.sleep(4000);
		driver.findElement(By.xpath(("//li[@id='asset-m2']//*[@class='tooltipsm']"))).click();
		//After equipment add button sending the keys to desired functionality
		driver.findElement(By.id("eqpm_name")).sendKeys("tyre");
		driver.findElement(By.id("eqpm_code")).sendKeys("vechicle");
		//driver.findElement(By.id("eqpm_asserttype_code"))
		
		
		//river.findElement(By.)
	
		
	}
}
