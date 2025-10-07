package SeleniumTraining1.Selenium_Training1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class google {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.driver.ChromeDriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.google.com/");
//		driver.findElement(By.id("APjFqb")).sendKeys("Infosys");
//		List<WebElement> elements=driver.findElements(By.xpath("//ul[@jsname=\"bw4e9b\"]"));;
//        for(WebElement element:elements) {
//        	System.out.println(element.getText());
//        }
//      
//	}
//}
try {
    // Navigate to Google
    driver.get("https://www.google.com");

    // Locate the search box and type "Infosys"
    WebElement searchBox = driver.findElement(By.id("APjFqb"));
    searchBox.sendKeys("Infosys");

    // Wait for the results page to load (you can use explicit waits for better reliability)
    Thread.sleep(3000); // Replace with WebDriverWait for better practice

    // Locate the related search results section
    List<WebElement> relatedSearches = driver.findElements(By.xpath("By.xpath(\"//ul[@jsname=\\\"bw4e9b\\\"]"));

    // Print the related search results

    for (WebElement search : relatedSearches) {
        System.out.println(search.getText());
    }

} catch (InvalidSelectorException e) {
    e.printStackTrace();
} finally {
    // Close the browser
    driver.quit();
}
}
}