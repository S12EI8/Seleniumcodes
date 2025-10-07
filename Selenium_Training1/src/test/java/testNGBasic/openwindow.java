package testNGBasic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class openwindow {
	@Test
	public void train() throws InterruptedException {
	System.setProperty("Webdriver.driver.Chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");
	Thread.sleep(2000);
	Actions a=new Actions(driver);
	a.scrollByAmount(400, 0).perform();//downwards
	Thread.sleep(2000);
	a.scrollByAmount(-400,0).perform();//upwards
	Thread.sleep(2000);
	driver.close();	
}
}
