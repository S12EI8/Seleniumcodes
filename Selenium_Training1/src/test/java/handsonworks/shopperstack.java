package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class shopperstack {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.driver.Chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.shoppersstack.com/");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[contains(@class,\"menu_catMenu__KGwfB\")]//a[text()=\"Men\"]")).click();
        Thread.sleep(6000);
//        driver.findElement(By.xpath("//a[text()=\"T-shirts\"]")).click();
//        Thread.sleep(6000);
        driver.close();
//}
	}}
