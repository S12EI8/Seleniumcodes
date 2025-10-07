package testNGBasic;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class First_Automated_Test {
    WebDriver driver;
    
    @BeforeMethod
    public void Setupnew() throws InterruptedException
    {
//     	System.setProperty("Webdriver.driver.chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64\"");
//        driver=new ChromeDriver();
//      	driver.manage().window().maximize();
// 	    Thread.sleep(3000);
//   	    driver.get("https://www.lambdatest.com/selenium-playground/");
    			
    }
    @AfterMethod
    public void close() {
    	driver.quit();
    }
    @Test
    public void sorttableandsearch() throws InterruptedException {
    	System.setProperty("Webdriver.driver.chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64\"");
        driver=new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://www.lambdatest.com/selenium-playground/");
    	driver.findElement(By.linkText("Table Sort & Search")).click();
    	Thread.sleep(3000);
    	driver.findElement(By.xpath("//div[@id='example_filter']//input[@type='search']")).sendKeys("Bennett");
    }
    @Test
    public void testbootstrapdatepicker() {
    	System.setProperty("Webdriver.driver.chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64\"");
        driver=new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://www.lambdatest.com/selenium-playground/");
    	driver.findElement(By.linkText("Bootstrap Date Picker")).click();
    	driver.findElement(By.id("birthday")).sendKeys("22/10/24");
    }
}
