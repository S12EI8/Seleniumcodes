package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task4 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\\\Softwares\\\\chromedriver-win64\\\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		//driver.get("https://demowebshop.tricentis.com/electronics");
		//driver.findElement(By.xpath("//span[text()='Wishlist']")).click();
		//driver.findElement(By.xpath("//h1[text()='Welcome, Please Sign In!']")).click();
		//driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("pothys");
		//driver.findElement(By.xpath("(//input[@id='small-searchterms'])[1]")).clear();
		//driver.findElement(By.xpath("//input[@id='small-searchterms'[1] and @value='login']")).click();
		//driver.findElement(By.xpath("//img[@alt='Picture for category Camera, photo']")).click();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[text()='Build your own cheap computer']/../..//input[@value='Add to cart']")).click();
	    Thread.sleep(5000);
		//driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/../..//input[@value=\"Add to cart\"]")).click();
	}
}