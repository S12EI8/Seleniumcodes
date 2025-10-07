package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task5 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\\\Softwares\\\\chromedriver-win64\\\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapp.skillrary.com/");
		driver.manage().window().maximize();
		WebElement img=driver.findElement(By.xpath("//b[text()='SkillRary']"));
		System.out.println("is Displayed"+img.isDisplayed());
		
		WebElement text=driver.findElement(By.xpath("//a[text()='SQL']"));
		System.out.println("is enabled"+text.isEnabled());
		Thread.sleep(5000);
		driver.quit();
		
		
				
		
		
		
	}

}
