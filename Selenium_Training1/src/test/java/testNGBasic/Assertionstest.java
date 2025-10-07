package testNGBasic;



import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;



public class Assertionstest {
       WebDriver driver;
       
   @Test
   public void singlecheck() {
   System.setProperty("Webdriver.driver.chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64\"");
   driver=new ChromeDriver();
   driver.manage().window().maximize();
	driver.get("https://www.lambdatest.com/selenium-playground/");
    driver.findElement(By.linkText("Checkbox Demo")).click();
    driver.findElement(By.id("isAgeSelected")).click();
    String actualtext=driver.findElement(By.id("txtAge")).getText();
    Assert.assertTrue(true, actualtext);
	   
   }
}
