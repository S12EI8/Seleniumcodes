package testNGBasic;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Dynamicwaits {
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		 System.setProperty("Webdriver.chrome.driver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64\"");
		    driver=new ChromeDriver();
		   driver.manage().window().maximize();
			driver.get("https://www.lambdatest.com/selenium-playground/");
		
	}
    @AfterMethod
    public void teardown() {
    	driver.quit();
    }
    
    @Test
    public void Explicitwait() {
    	driver.findElement(By.linkText("Dynamic Data Loading")).click();
    	driver.findElement(By.id("save")).click();
    	WebElement element=driver.findElement(By.xpath("//div[@id='loading']//img"));
    	boolean img=element.isDisplayed();
    	Assert.assertTrue(img);
    }
}
