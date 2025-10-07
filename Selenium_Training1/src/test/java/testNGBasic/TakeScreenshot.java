package testNGBasic;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TakeScreenshot {
	 WebDriver driver;
	@BeforeMethod
	public void Setup() {
		    System.setProperty("Webdriver.chrome.driver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64\"");
		    driver=new ChromeDriver();
		   driver.manage().window().maximize();
			driver.get("https://www.lambdatest.com/selenium-playground/");
	}
	@Test
	public void test1() {
		 driver.findElement(By.linkText("Checkbox Demo")).click();
	}
	@AfterMethod
	public void teatdown() {
		driver.quit();
	}

}
