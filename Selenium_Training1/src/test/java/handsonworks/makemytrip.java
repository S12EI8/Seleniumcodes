package handsonworks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class makemytrip {

	public static void main(String[] args) {
		System.setProperty("Webdriver.driver.Chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/");
		WebElement login=driver.findElement(By.id("email"));
		login.sendKeys("vhsriman002@gmail.com");
		driver.quit();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

	}

}
