package handsonworks;

import org.openqa.selenium.By;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.shoppersstack.com/products_page");
		driver.findElement(By.id("Compare")).click();
		Set<String> all_id=driver.getWindowHandles();
		System.out.println("the total nnumber of handles is="+ all_id);
		driver.quit();
	}

}
