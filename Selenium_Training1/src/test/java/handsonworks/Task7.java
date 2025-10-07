package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task7 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		driver.get("https://demowebshop.tricentis.com/Register");
		WebElement select=driver.findElement(By.id("gender-male"));
	    select.click();
	    if(select.isSelected()) 
	    {
	    	System.out.println("Check box is selected");
	    }
	    else
	    {
	    	System.out.println("Check box is not selected");
	    	select.click();
	    }
	    Thread.sleep(4000);
	    }
	     

}
