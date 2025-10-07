package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class sammpletestcase {
	
	@Test
	public void sample1() {
		System.setProperty("Webdriver.driver.Chromedriver","\"C:\\\\Softwares\\\\chromedriver-win64\\\\chromedriver-win64\"" );
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.quit();
		System.out.println("launched");
	}
	
	@Test(priority=1)
	public void affect() {
	   System.out.println("Google is launched1");
		}
	@Test(priority=3)
	public void affect2() {
		   System.out.println("Google is launched2");
		}
	@Test(priority=4)
	public void affect3() {
		   System.out.println("Google is launched3");
		}
	@Test(priority=-1)
	public void affect4() {
		   System.out.println("Google is launched4");
		}
}
