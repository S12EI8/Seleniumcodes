package handsonworks;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement element=driver.findElement(By.xpath("//input[@value='Add to cart']"));
		element.click();
		File source=element.getScreenshotAs(OutputType.FILE);
		File destiny=new File("./Sriman/Screenshot1");
		FileHandler.copy(source, destiny);
		Thread.sleep(5000);
		driver.quit();
		
		
		

		;

	}

}
