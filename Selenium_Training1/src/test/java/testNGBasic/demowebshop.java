package testNGBasic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class demowebshop {
	@Test
	public void meesho() throws InterruptedException{
	System.setProperty("Webdriver.driver.Chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.meesho.com/auth?redirect=https%3A%2F%2Fwww.meesho.com%2F&source=profile&entry=header&screen=HP");
	WebElement r =driver.findElement(By.xpath("//input[@type='tel']"));
	r.sendKeys("2356897412");
	WebElement ref=driver.findElement(By.xpath("//button[@type='submit']"));
	Actions ref1=new Actions(driver);
	ref1.click(ref);
	Thread.sleep(3000);
	driver.quit();

}
}
