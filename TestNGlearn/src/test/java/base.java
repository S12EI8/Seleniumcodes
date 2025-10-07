import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class base {

	public static void main(String[] args) {
		System.setProperty("Webdriver.driver.chromedriver","\"C:\\\\Softwares\\\\chromedriver-win64\\\\chromedriver-win64\"");
		WebDriver driver=new ChromeDriver();
		
		

	}

}
